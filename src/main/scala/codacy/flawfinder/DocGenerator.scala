package codacy.flawfinder

import play.api.libs.json.{JsArray, Json}
import better.files._
import better.files
import com.codacy.plugins.api.results.{Pattern, Result, Tool}

object DocGenerator {

  case class Ruleset(patternId: String, level: String, title: String, description: String)

  def main(args: Array[String]): Unit = {

    val version: String = getVersion
    val fileName = args(0)
    val rules = getRules(fileName)
    createPatternsAndDescriptionFile(version, rules)
  }

  private def getSubCategory(ruleset: Ruleset) = {
    // if we have more than one sub-category, only consider first
    val cwePatternRegex = """.*\(CWE-([0-9]+).*""".r

    // https://manpages.debian.org/jessie/flawfinder/flawfinder.1.en.html#COMMON_WEAKNESS_ENUMERATION_(CWE)
    ruleset.description match {
      case cwePatternRegex("20") => Some(Pattern.Subcategory.InputValidation)
      case cwePatternRegex("22") => Some(Pattern.Subcategory.FileAccess)
      case cwePatternRegex("78") => Some(Pattern.Subcategory.CommandInjection)
      case cwePatternRegex("119") => Some(Pattern.Subcategory.CommandInjection)
      case cwePatternRegex("120") => Some(Pattern.Subcategory.CommandInjection)
      case cwePatternRegex("126") => Some(Pattern.Subcategory.InputValidation)
      case cwePatternRegex("134") => Some(Pattern.Subcategory.CommandInjection)
      case cwePatternRegex("190") => Some(Pattern.Subcategory.UnexpectedBehaviour)
      case cwePatternRegex("250") => Some(Pattern.Subcategory.CommandInjection)
      case cwePatternRegex("327") => Some(Pattern.Subcategory.Cryptography)
      case cwePatternRegex("362") => Some(Pattern.Subcategory.DoS)
      case cwePatternRegex("377") => Some(Pattern.Subcategory.InsecureStorage)
      case cwePatternRegex("676") => Some(Pattern.Subcategory.InsecureModulesLibraries)
      case cwePatternRegex("732") => Some(Pattern.Subcategory.Visibility)
      case cwePatternRegex("785") => Some(Pattern.Subcategory.InputValidation)
      case cwePatternRegex("807") => Some(Pattern.Subcategory.UnexpectedBehaviour)
      case cwePatternRegex("829") => Some(Pattern.Subcategory.MaliciousCode)
      case _ => None
    }
  }

  private def generateDescriptions(rules: Seq[Ruleset]): JsArray = {
    val codacyPatternsDescs = rules.map { rule =>
      Json.obj(
        "patternId" -> rule.patternId,
        "title" -> Json.toJsFieldJsValueWrapper(s"Finds potential security problems in ${rule.patternId} calls"),
        "description" -> Json.toJsFieldJsValueWrapper(truncateText(rule.description, 495)),
        "timeToFix" -> 5
      )
    }

    Json.parse(Json.toJson(codacyPatternsDescs).toString).as[JsArray]
  }

  private def getVersion: String = {
    val repoRoot: files.File = File(".flawfinder-version")
    repoRoot.lines.mkString("")
  }

  private def getRules(fileName: String): Seq[Ruleset] = {
    File(fileName).lines
      .map(_.split('\t'))
      .map { line =>
        Ruleset(line(0), line(1), line(2), line(2))
      }
      .toSeq
  }

  private def createPatternsAndDescriptionFile(version: String, rules: Seq[DocGenerator.Ruleset]): Unit = {
    val repoRoot: files.File = File(".")
    val docsRoot: files.File = File(repoRoot, "src/main/resources/docs")
    val patternsFile: files.File = File(docsRoot, "patterns.json")
    val descriptionsRoot: files.File = File(docsRoot, "description")
    val descriptionsFile: files.File =
      File(descriptionsRoot, "description.json")

    val patterns: String = getPatterns(version, rules)
    val descriptions: String = getDescriptions(rules)

    patternsFile.write(patterns)
    descriptionsFile.write(descriptions)
    rules.foreach { rule =>
      File(descriptionsRoot, s"${rule.patternId}.md").write(getMarkdown(rule))
    }
  }

  private val cweRegex = """CWE-(\d+)""".r

  private def getMarkdown(rule: Ruleset): String = {
    val level = getLevel(rule.level) match {
      case Result.Level.Err  => "Error"
      case Result.Level.Warn => "Warning"
      case _                 => "Info"
    }
    val subcategory = getSubCategory(rule).fold("")(sub => s"\n**Subcategory:** $sub")
    val cwe = cweRegex
      .findFirstMatchIn(rule.description)
      .fold("") { m =>
        s"\n**CWE:** [CWE-${m.group(1)}](https://cwe.mitre.org/data/definitions/${m.group(1)}.html)"
      }
    val enabled = if (DefaultPatterns.list.contains(rule.patternId)) "Yes" else "No"

    s"""# ${rule.patternId}
       |
       |**Level:** $level
       |**Category:** Security$subcategory$cwe
       |**Enabled by default:** $enabled
       |
       |## Description
       |
       |${rule.description}
       |
       |## Affected Items
       |
       |- `${rule.patternId}`
       |""".stripMargin
  }

  private def getLevel(level: String) = level match {
    case "3" => Result.Level.Warn
    case "4" | "5" => Result.Level.Err
    case _ => Result.Level.Info
  }

  private def getPatterns(version: String, rules: Seq[DocGenerator.Ruleset]): String = {
    val specifications =
      rules.map { rule =>
        Pattern.Specification(
          Pattern.Id(rule.patternId),
          getLevel(rule.level),
          Pattern.Category.Security,
          getSubCategory(rule),
          Set.empty,
          Set.empty,
          enabled = DefaultPatterns.list.contains(rule.patternId)
        )
      }.toSet

    val spec = Tool.Specification(Tool.Name("flawfinder"), Some(Tool.Version(version)), specifications)
    Json.prettyPrint(Json.toJson(spec))
  }

  private def getDescriptions(rules: Seq[DocGenerator.Ruleset]): String = {
    Json.prettyPrint(
      Json
        .parse(Json.toJson(generateDescriptions(rules)).toString)
        .as[JsArray]
    )
  }

  private def truncateText(description: String, maxCharacters: Int): String = {
    if (description.length > maxCharacters) {
      description
        .take(maxCharacters)
        .split("\\.")
        .dropRight(1)
        .mkString(".") + "."
    } else {
      description
    }
  }
}
