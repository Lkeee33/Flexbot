# SecureAccessLockboxKeyReturnStateMachine

## Overview

The SecureAccessLockboxKeyReturnStateMachine manages the process of returning keys to secure access lockboxes after delivery completion. It handles the complete workflow from key return instructions through photo capture and lockbox closure confirmation.

## Purpose

This state machine is designed to:
- Guide users through the key return process for lockbox deliveries
- Handle lockbox unlock operations when needed during key return
- Capture photographic evidence of returned keys
- Manage help menu restart scenarios and error recovery
- Provide multiple exit paths based on delivery outcomes

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "ingressPoint": "entry_point_identifier",
  "unlockIngressPoint": "unlock_entry_point",
  "scannableIds": ["scannable_id_list"],
  "Lifecycle": "lifecycle_state",
  "PreviousState": "previous_state_name",
  "helpMenu": {
    "restartType": "restart_type"
  }
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Delivery bundle data containing lockbox-specific information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **ingressPoint**: Entry point identifier for the key return process
- **unlockIngressPoint**: Entry point for unlock operations
- **scannableIds**: List of scannable identifiers for photo capture
- **Lifecycle**: Lifecycle state for restart handling
- **PreviousState**: Previous state for navigation recovery
- **helpMenu**: Help menu restart configuration

## Output

### Output Format
```json
{
  "action": "action_type",
  "failureReason": { /* optional failure details */ },
  "reason":  { /* optional completion reason */ }
}
```

### Possible Actions
- **CONTINUE**: Normal completion of key return process
- **FAIL_DELIVERY**: Delivery failed during key return
- **FINISH_DELIVERY**: Delivery completed with specific reason

## Error Handling

The state machine handles errors through:
- **Help menu restart**: Supports restart from help menu interactions
- **State recovery**: Can resume from previous states after interruption
- **Unlock failures**: Catches and handles lockbox unlock errors with metrics
- **Default paths**: Provides fallback navigation for unexpected states

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked after successful package delivery to lockboxes, ensuring proper key return procedures are followed and documented through photo capture and confirmation steps.