# curl_getenv

**Level:** Warning
**Category:** Security
**Subcategory:** UnexpectedBehaviour
**CWE:** [CWE-807](https://cwe.mitre.org/data/definitions/807.html)
**Enabled by default:** No

## Description

Environment variables are untrustable input if they can be set by an attacker. They can have any content and length, and the same variable can be set more than once (CWE-807, CWE-20)

## Affected Items

- `curl_getenv`
