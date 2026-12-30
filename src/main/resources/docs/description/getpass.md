# getpass

**Level:** Error
**Category:** Security
**Subcategory:** InsecureModulesLibraries
**CWE:** [CWE-676](https://cwe.mitre.org/data/definitions/676.html)
**Enabled by default:** No

## Description

This function is obsolete and not portable. It was in SUSv2 but removed by POSIX.2. What it does exactly varies considerably between systems, particularly in where its prompt is displayed and where it gets its data (e.g., /dev/tty, stdin, stderr, etc.). In addition, some implementations overflow buffers. (CWE-676, CWE-120, CWE-20)

## Affected Items

- `getpass`
