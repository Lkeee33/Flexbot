# SecureAccessLockboxGuidance State Machine

## Overview

The SecureAccessLockboxGuidance state machine manages lockbox-specific guidance presentation for secure access operations. It supports both RISe-based dynamic guidance and local predefined guidance for manual launches, handling the complete lifecycle from display to user interaction tracking.

## Purpose

This state machine is designed to:
- Determine guidance source (RISe service vs local predefined content)
- Display lockbox-specific carousel guidance with step-by-step instructions
- Handle user interactions (completion and dismissal)
- Record specialized lockbox guidance metrics
- Update guidance status to prevent duplicate presentations
- Send RISe events for guidance effectiveness tracking

## Input

### Expected Input Format
```json
{
  "isManualLaunch": false,
  "ingressPoint": "unlock_information",
  "stopId": "stop_id",
  "transportRequestIds": ["tr_id_1", "tr_id_2"],
  "addressId": "address_id",
  "substopKey": "substop_key",
  "accessPointId": "access_point_id",
  "unitPlaceId": "unit_place_id",
  "buildingPlaceIds": ["building_id_1"],
  "driverLanguage": "en-US"
}
```

### Input Parameters
- **isManualLaunch** (Boolean): Determines guidance source (local vs RISe)
- **ingressPoint** (String): Entry point for metrics tracking
- **stopId** (String): Stop identifier for metrics
- **transportRequestIds** (Array): Transport request identifiers for metrics
- **addressId** (String): Address identifier for metrics
- **substopKey** (String): Substop key for metrics
- **accessPointId** (String): Access point identifier for metrics
- **unitPlaceId** (String): Unit place identifier for metrics
- **buildingPlaceIds** (Array): Building place identifiers for metrics
- **driverLanguage** (String): Driver's preferred language for RISe events

## Output

### Output Format
The state machine completes successfully without specific output, but produces side effects:
- Lockbox guidance displayed to user
- Specialized lockbox metrics recorded
- Guidance status updated (for RISe guidance)
- RISe events sent (for RISe guidance)

### Predefined Guidance Content
For manual launches, displays 3-page carousel with:
1. **How To** - Locate lockbox, hold phone, remove key
2. **Package Delivery** - Unlock entrance, place packages
3. **Complete Delivery** - Close entrance, return key, close lockbox

### User Actions Handled
- **"Completed"/"COMPLETE"**: User acknowledged the guidance
- **"Dismissed"/"DISMISS"**: User dismissed the guidance

## Error Handling

The state machine handles errors through:
- **Missing documents allowed**: RISe query won't fail if guidance document doesn't exist
- **Cross-platform compatibility**: Handles iOS/Android action naming differences
- **Default error state**: Unrecognized user actions result in failure
- **Task failures**: Will propagate errors from guidance, metrics, or RISe services

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked to show lockbox-specific guidance to drivers during secure access delivery workflows, providing detailed step-by-step instructions for lockbox operations and comprehensive metrics collection for guidance effectiveness analysis.