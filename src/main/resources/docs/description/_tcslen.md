# _tcslen

**Level:** Info
**Category:** Security
**Subcategory:** InputValidation
**CWE:** [CWE-126](https://cwe.mitre.org/data/definitions/126.html)
**Enabled by default:** Yes

## Description

Does not handle strings that are not \0-terminated; if given one it may perform an over-read (it could cause a crash if unprotected) (CWE-126)

## Affected Items

- `_tcslen`
