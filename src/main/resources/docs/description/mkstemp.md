# mkstemp

**Level:** Info
**Category:** Security
**Subcategory:** InsecureStorage
**CWE:** [CWE-377](https://cwe.mitre.org/data/definitions/377.html)
**Enabled by default:** No

## Description

Potential for temporary file vulnerability in some circumstances. Some older Unix-like systems create temp files with permission to write by all by default, so be sure to set the umask to override this. Also, some older Unix systems might fail to use O_EXCL when opening the file, so make sure that O_EXCL is used by the library (CWE-377)

## Affected Items

- `mkstemp`
