# crypt_r

**Level:** Error
**Category:** Security
**Subcategory:** Cryptography
**CWE:** [CWE-327](https://cwe.mitre.org/data/definitions/327.html)
**Enabled by default:** No

## Description

The crypt functions use a poor one-way hashing algorithm; since they only accept passwords of 8 characters or fewer and only a two-byte salt, they are excessively vulnerable to dictionary attacks given today's faster computing equipment (CWE-327)

## Affected Items

- `crypt_r`
