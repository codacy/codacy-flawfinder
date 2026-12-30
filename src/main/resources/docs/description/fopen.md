# fopen

**Level:** Info
**Category:** Security
**Subcategory:** DoS
**CWE:** [CWE-362](https://cwe.mitre.org/data/definitions/362.html)
**Enabled by default:** No

## Description

Check when opening files - can an attacker redirect it (via symlinks), force the opening of special file type (e.g., device files), move things around to create a race condition, control its ancestors, or change its contents? (CWE-362)

## Affected Items

- `fopen`
