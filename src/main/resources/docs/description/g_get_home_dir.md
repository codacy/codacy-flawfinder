# g_get_home_dir

**Level:** Warning
**Category:** Security
**Subcategory:** UnexpectedBehaviour
**CWE:** [CWE-807](https://cwe.mitre.org/data/definitions/807.html)
**Enabled by default:** No

## Description

This function is synonymous with 'getenv("HOME")';it returns untrustable input if the environment can beset by an attacker. It can have any content and length, and the same variable can be set more than once (CWE-807, CWE-20)

## Affected Items

- `g_get_home_dir`
