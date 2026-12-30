# usleep

**Level:** Info
**Category:** Security
**Subcategory:** InsecureModulesLibraries
**CWE:** [CWE-676](https://cwe.mitre.org/data/definitions/676.html)
**Enabled by default:** Yes

## Description

This C routine is considered obsolete (as opposed to the shell command by the same name). The interaction of this function with SIGALRM and other timer functions such as sleep(), alarm(), setitimer(), and nanosleep() is unspecified (CWE-676)

## Affected Items

- `usleep`
