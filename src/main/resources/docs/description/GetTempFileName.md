# GetTempFileName

**Level:** Warning
**Category:** Security
**Subcategory:** InsecureStorage
**CWE:** [CWE-377](https://cwe.mitre.org/data/definitions/377.html)
**Enabled by default:** No

## Description

Temporary file race condition in certain cases (e.g., if run as SYSTEM in many versions of Windows) (CWE-377)

## Affected Items

- `GetTempFileName`
