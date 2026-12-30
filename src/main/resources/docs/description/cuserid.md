# cuserid

**Level:** Error
**Category:** Security
**Subcategory:** CommandInjection
**CWE:** [CWE-120](https://cwe.mitre.org/data/definitions/120.html)
**Enabled by default:** No

## Description

Exactly what cuserid() does is poorly defined (e.g., some systems use the effective uid, like Linux, while others like System V use the real uid). Thus, you can't trust what it does. It's certainly not portable (The cuserid function was included in the 1988 version of POSIX, but removed from the 1990 version). Also, if passed a non-null parameter, there's a risk of a buffer overflow if the passed-in buffer is not at least L_cuserid characters long (CWE-120)

## Affected Items

- `cuserid`
