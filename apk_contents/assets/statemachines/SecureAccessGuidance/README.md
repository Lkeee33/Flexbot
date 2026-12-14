# SecureAccessGuidance State Machine

## Overview

The SecureAccessGuidance state machine manages the complete lifecycle of displaying secure access guidance to drivers. It fetches guidance documents, shows them to users, handles user interactions, records metrics, and updates guidance status to prevent re-showing processed guidance.

## Purpose

This state machine is designed to:
- Fetch and display carousel guidance documents for secure access operations
- Handle user interactions (completion, dismissal, CTA taps)
- Record comprehensive metrics for guidance display and user engagement
- Update guidance status to prevent duplicate presentations
- Navigate to access information screens when requested
- Send RISe events for guidance status updates

## Input

### Expected Input Format
```json
{
  "guidanceId": "guidance_document_id",
  "transportRequestId": "transport_request_id",
  "accessPointId": "access_point_id",
  "stopId": "stop_id",
  "addressId": "address_id",
  "substopKey": "substop_key",
  "substopKeysList": ["substop_key_1", "substop_key_2"],
  "driverLanguage": "en-US",
  "isTrainingEnabled": true
}
```

### Input Parameters
- **guidanceId** (String): Identifier for the guidance document
- **transportRequestId** (String): Transport request identifier for metrics
- **accessPointId** (String): Access point identifier for metrics
- **stopId** (String): Stop identifier for metrics and navigation
- **addressId** (String): Address identifier for metrics
- **substopKey** (String): Substop key for metrics
- **substopKeysList** (Array): List of substop keys for access information
- **driverLanguage** (String): Driver's preferred language for RISe events
- **isTrainingEnabled** (Boolean): Training mode flag for RISe events

## Output

### Output Format
The state machine completes successfully without specific output, but produces side effects:
- Guidance displayed to user
- Metrics recorded
- Guidance status updated
- RISe events sent

### User Actions Handled
- **"Completed"**: User acknowledged the guidance
- **"Dismissed"**: User dismissed the guidance
- **"VIEW_ACCESS_INFORMATION"**: User tapped CTA to view access information

## Error Handling

The state machine handles errors through:
- **Missing documents allowed**: RISe query won't fail if guidance document doesn't exist
- **Default error state**: Unrecognized user actions result in failure
- **Task failures**: Will propagate errors from guidance, metrics, or RISe services

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked to show secure access guidance to drivers during delivery workflows, ensuring proper user education and metric collection for guidance effectiveness analysis.