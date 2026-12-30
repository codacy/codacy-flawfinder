# readlink

**Level:** Error
**Category:** Security
**Subcategory:** DoS
**CWE:** [CWE-362](https://cwe.mitre.org/data/definitions/362.html)
**Enabled by default:** No

## Description

This accepts filename arguments; if an attacker can move those files or change the link content, a race condition results. Also, it does not terminate with ASCII NUL. (CWE-362, CWE-20)

## Affected Items

- `readlink`
