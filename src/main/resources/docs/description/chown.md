# chown

**Level:** Error
**Category:** Security
**Subcategory:** DoS
**CWE:** [CWE-362](https://cwe.mitre.org/data/definitions/362.html)
**Enabled by default:** No

## Description

This accepts filename arguments; if an attacker can move those files, a race condition results. (CWE-362)

## Affected Items

- `chown`
