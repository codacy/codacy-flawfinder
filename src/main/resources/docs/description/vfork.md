# vfork

**Level:** Info
**Category:** Security
**Subcategory:** DoS
**CWE:** [CWE-362](https://cwe.mitre.org/data/definitions/362.html)
**Enabled by default:** No

## Description

On some old systems, vfork() permits race conditions, and it's very difficult to use correctly (CWE-362)

## Affected Items

- `vfork`
