# access

**Level:** Error
**Category:** Security
**Subcategory:** DoS
**CWE:** [CWE-362](https://cwe.mitre.org/data/definitions/362.html)
**Enabled by default:** No

## Description

This usually indicates a security flaw. If an attacker can change anything along the path between the call to access() and the file's actual use (e.g., by moving files), the attacker can exploit the race condition (CWE-362/CWE-367!)

## Affected Items

- `access`
