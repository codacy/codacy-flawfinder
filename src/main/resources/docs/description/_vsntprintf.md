# _vsntprintf

**Level:** Error
**Category:** Security
**Subcategory:** CommandInjection
**CWE:** [CWE-134](https://cwe.mitre.org/data/definitions/134.html)
**Enabled by default:** No

## Description

If format strings can be influenced by an attacker, they can be exploited, and note that sprintf variations do not always \0-terminate (CWE-134)

## Affected Items

- `_vsntprintf`
