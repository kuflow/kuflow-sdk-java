# KuFlow Rest API client

> see https://aka.ms/autorest

This is the AutoRest configuration file for KuFlow.

---

## Getting Started

To build the SDK for KuFlow, simply do the following in this folder:

```bash
$> pnpm install
$> pnpm run generate
```

---

## Configuration

### Basic Information

```yaml
v4: true
java: true
title: KuFlow
override-client-name: KuFlowClient

input-file: https://raw.githubusercontent.com/kuflow/kuflow-openapi/83fcaa539f9a0b18523073627bb43b987880b30a/specs/api.kuflow.com/v2024-06-14/openapi.yaml
output-folder: ../target/openapi-generated

openapi-type: data-plane
add-credential: true  
namespace: com.kuflow.rest
artifact-id: kuflow-rest-client

generate-client-as-impl: true
optional-constant-as-enum: true
enable-sync-stack: true
required-parameter-client-methods: true
pass-discriminator-to-child-deserialization: false
models-subpackage: model

use-extension:
  "@autorest/java": "4.1.63"

modelerfour:
  seal-single-value-enum-by-default: false
  # Without it, a short word is kept as an acronym and glued to the next one (GREATER_THAN_OREQUAL_TO)
  naming:
    override:
      or: Or
```

### Group operations using tag
```yaml
directive:
  - from: openapi-document
    where: $.paths[*][*]
    transform: |
      if ($.operationId.indexOf($.tags[1] + 'Operations_') === -1) {
        $.operationId = $.tags[1] + 'Operations_' + $.operationId;
      }
```

