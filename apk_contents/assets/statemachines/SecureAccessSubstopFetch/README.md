# SecureAccessSubstopFetch State Machine

## Overview

The SecureAccessSubstopFetch state machine retrieves and formats substop delivery information for secure access operations. It fetches fulfillment records from the data store and converts them into SubstopBundle objects that can be consumed by the Rabbit Android application.

## Purpose

This state machine is designed to:
- Fetch fulfillment data for multiple substop IDs
- Retrieve associated packages, containers, addresses, and workflow constructs
- Format the data into standardized SubstopBundle objects
- Support secure access delivery workflows

## State Machine Flow

```
Input (substopIds) → GetSubstops → ConvertRecordsToSubstopBundles → Output (substopBundles)
```

### States

1. **GetSubstops** (Pass State)
   - Reads fulfillment records from the data store using the `ReadAllFulfillmentSubstops` query
   - Formats records using `secureaccess:common:SubstopRecordSetFormatter` task
   - Outputs: `formattedRecords`

2. **ConvertRecordsToSubstopBundles** (Pass State)
   - Converts formatted records into SubstopBundle objects
   - Uses `rabbit:onroad:SubstopBundleCreator` task
   - Outputs: `substopBundles` (final result)

## Input

### Expected Input Format
```json
{
  "substopIds": ["substop_id_1", "substop_id_2", "substop_id_3"],
  "substopIdsCommaSeparated": "substop_id_1,substop_id_2,substop_id_3"
}
```

### Input Parameters
- **substopIds** (Array): List of substop identifiers to fetch data for
- **substopIdsCommaSeparated** (String): Comma-separated string of substop IDs (used in SQL queries)

## Output

### Output Format
```json
[
  {
    "substop": {...},
    "addressBundle": {...},
    "workflowConstructs": [...],
    "fulfillmentBundles": [...]
  }
]
```

## Error Handling

The state machine uses Pass states which will propagate any errors from:
- Data store query failures
- Task execution failures
- Data formatting issues

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked by `com.amazon.rabbit.android.accessinformation.repository.FulfillmentSubstopRepositoryImpl`.

