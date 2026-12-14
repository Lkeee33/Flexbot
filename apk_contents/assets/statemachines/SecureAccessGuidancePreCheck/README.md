# SecureAccessGuidancePreCheck State Machine

## Overview

The SecureAccessGuidancePreCheck state machine determines whether guidance documents are available and pending for secure access operations. It fetches guidance documents from RISe (Rabbit Instruction Service) and checks their processing status to determine if guidance should be shown to the user.

## Purpose

This state machine is designed to:
- Fetch carousel guidance documents from RISe for a specific guidance ID
- Check if the guidance has already been processed or is still pending
- Determine whether guidance should be displayed to the user
- Support secure access workflow decision-making

## State Machine Flow

```
Input (guidanceId) → FetchRiseGuidanceDocuments → RetrievePendingGuidances → DetermineGuidanceAvailability → Output (guidanceAvailable)
```

## Input

### Expected Input Format
```json
{
  "guidanceId": "guidance_document_id"
}
```

### Input Parameters
- **guidanceId** (String): Identifier for the guidance document to check

## Output

### Output Format
```json
{
  "guidanceAvailable": boolean
}
```

### Sample Outputs

**When guidance is available:**
```json
{
  "guidanceAvailable": true
}
```

**When guidance is not available:**
```json
{
  "guidanceAvailable": false
}
```

## Error Handling

The state machine handles errors through:
- **Missing documents allowed**: RISe query won't fail if guidance document doesn't exist
- **Task failures**: Will propagate errors from RISe or guidance service failures
- **Choice state**: Defaults to "not available" if evaluation fails

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked to pre-check guidance availability before displaying secure access workflows, ensuring users only see relevant and unprocessed guidance content.