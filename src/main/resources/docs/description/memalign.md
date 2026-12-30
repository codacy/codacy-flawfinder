# memalign

**Level:** Info
**Category:** Security
**Subcategory:** InsecureModulesLibraries
**CWE:** [CWE-676](https://cwe.mitre.org/data/definitions/676.html)
**Enabled by default:** Yes

## Description

On some systems (though not Linux-based systems) an attempt to free() results from memalign() may fail. This may, on a few systems, be exploitable. Also note that memalign() may not check that the boundary parameter is correct (CWE-676)

## Affected Items

- `memalign`
