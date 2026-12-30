# realpath

**Level:** Warning
**Category:** Security
**Subcategory:** CommandInjection
**CWE:** [CWE-120](https://cwe.mitre.org/data/definitions/120.html)
**Enabled by default:** No

## Description

This function does not protect against buffer overflows, and some implementations can overflow internally (CWE-120/CWE-785!)

## Affected Items

- `realpath`
