# SecureAccessLockboxPhotoCaptureStateMachine

## Overview

The SecureAccessLockboxPhotoCaptureStateMachine manages the photo capture process for lockbox key documentation. It handles the complete workflow from photo capture initialization through upload and metrics recording for secure access lockbox operations.

## Purpose

This state machine is designed to:
- Capture photographic evidence of lockbox keys during delivery operations
- Upload captured photos to the appropriate storage systems
- Handle photo capture retry scenarios (cancelled, back pressed)
- Record comprehensive metrics for photo capture events
- Support localized UI strings for photo capture screens

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {
    "stopId": "stop_identifier",
    "addressBundle": {
      "address": {
        "id": "address_id",
        "unitPlaceId": "place_id"
      }
    },
    "transportRequestIds": ["transport_request_ids"],
    "substopKey": "substop_key"
  },
  "scannableIds": ["scannable_id_list"]
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Complete delivery bundle containing stop, address, and transport information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **scannableIds**: List of scannable identifiers associated with the delivery

## Output

### Output Format
```json
{
  "photoStatus": "status_type",
  "photoId": "photo_identifier",
  "photoMetadataId": "metadata_identifier"
}
```

### Photo Status Values
- **SUCCESS**: Photo captured and uploaded successfully
- **SKIPPED**: Photo capture was skipped by user
- **CANCELLED**: Photo capture was cancelled (triggers retry)
- **BACK_PRESSED**: User pressed back button (triggers retry)

## Error Handling

The state machine handles errors through:
- **Retry logic**: Cancelled and back-pressed scenarios restart photo capture
- **Status validation**: Handles missing or unexpected photo status values
- **Metrics recording**: Records different event types for monitoring and analysis
- **Upload failures**: Continues execution even if photo upload encounters issues

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked during lockbox delivery operations when photographic documentation of keys is required, typically during key return processes or delivery confirmation workflows.