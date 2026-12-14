# SecureAccessLockboxPostScanningInternalStateMachine

## Overview

The SecureAccessLockboxPostScanningInternalStateMachine manages the internal workflow for post-scanning operations in secure access lockbox deliveries. It handles package placement instructions, key return processes, and help menu restart scenarios.

## Purpose

This state machine is designed to:
- Check lockbox availability and unlock status before proceeding
- Present package placement instructions to delivery personnel
- Manage key return workflows for both successful and failed deliveries
- Handle help menu restart scenarios with appropriate recovery paths
- Support state recovery and navigation after interruptions

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle":  {...},
  "models": {
    "lockboxUnlocked": true,
    "scannableIds": ["scannable_id_list"]
  },
  "Lifecycle": "lifecycle_state",
  "PreviousState": "previous_state_name",
  "helpMenu": {
    "restartType": "restart_type"
  }
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Complete delivery bundle with lockbox information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **models.lockboxUnlocked**: Boolean indicating successful lockbox unlock
- **models.scannableIds**: List of scannable identifiers for the delivery
- **Lifecycle**: Lifecycle state for restart handling
- **PreviousState**: Previous state for navigation recovery
- **helpMenu**: Help menu restart configuration

## Output

### Output Format
```json
{
  "action": "action_type",
  "failureReason":  { /* optional failure details */ }
}
```

### Possible Actions
- **CONTINUE**: Normal completion of post-scanning operations
- **FAIL_DELIVERY**: Delivery failed during post-scanning workflow

## Error Handling

The state machine handles errors through:
- **Help menu restart**: Supports restart from help menu interactions with different restart types
- **State recovery**: Can resume from previous states after interruption
- **Lockbox availability check**: Validates lockbox status before proceeding
- **Key return failure handling**: Manages failures during key return processes

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is the core internal workflow for post-scanning operations, invoked by the wrapper SecureAccessLockboxPostScanningStateMachine to handle the detailed package placement and key return processes.