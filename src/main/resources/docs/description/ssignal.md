# ssignal

**Level:** Info
**Category:** Security
**Subcategory:** InsecureModulesLibraries
**CWE:** [CWE-676](https://cwe.mitre.org/data/definitions/676.html)
**Enabled by default:** No

## Description

These functions are considered obsolete on most systems, and very non-portable (Linux-based systems handle them radically different, basically if gsignal/ssignal were the same as raise/signal respectively, while System V considers them a separate set and obsolete) (CWE-676)

## Affected Items

- `ssignal`
