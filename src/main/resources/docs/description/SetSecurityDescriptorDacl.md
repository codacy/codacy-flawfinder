# SetSecurityDescriptorDacl

**Level:** Error
**Category:** Security
**Subcategory:** Visibility
**CWE:** [CWE-732](https://cwe.mitre.org/data/definitions/732.html)
**Enabled by default:** No

## Description

Never create NULL ACLs; an attacker can set it to Everyone (Deny All Access), which would even forbid administrator access (CWE-732)

## Affected Items

- `SetSecurityDescriptorDacl`
