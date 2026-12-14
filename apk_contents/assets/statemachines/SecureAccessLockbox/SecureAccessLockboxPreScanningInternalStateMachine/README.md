# SecureAccessLockboxPreScanningInternalStateMachine

## Overview

The SecureAccessLockboxPreScanningInternalStateMachine manages the internal workflow for pre-scanning operations in secure access lockbox deliveries. It handles store availability checks, lockbox discovery, unlock procedures, and help menu restart scenarios.

## Purpose

This state machine is designed to:
- Check store availability and guide users to lockbox access when stores are closed
- Fetch and validate lockbox availability at delivery addresses
- Present storefront photos and unlock information to delivery personnel
- Manage lockbox unlock workflows with retry and failure handling
- Handle help menu restart scenarios with appropriate recovery paths
- Support key return workflows for failed delivery scenarios

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "models": {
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
- **lockboxDeliveryBundle**: Complete delivery bundle with address and stop information
- **models.scannableIds**: List of scannable identifiers for the delivery
- **Lifecycle**: Lifecycle state for restart handling
- **PreviousState**: Previous state for navigation recovery
- **helpMenu**: Help menu restart configuration

## Output

### Output Format
```json
{
  "action": "action_type",
  "lockbox": {/* optional lockbox_data */},
  "lockboxUnlocked": true|false,
  "failureReason":  { /* optional failure details */ }
}
```

### Possible Actions
- **SCAN_PACKAGES**: Proceed to package scanning (normal flow)
- **FAIL_DELIVERY**: Delivery failed during pre-scanning operations

## Error Handling

The state machine handles errors through:
- **Help menu restart**: Supports restart from help menu interactions
- **State recovery**: Can resume from previous states after interruption
- **Lockbox availability check**: Validates lockbox presence before proceeding
- **Unlock failure handling**: Manages retry scenarios and failure paths
- **Key return on failure**: Launches key return workflows when needed

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is the core internal workflow for pre-scanning operations, invoked by the wrapper SecureAccessLockboxPreScanningStateMachine to handle detailed store availability checks, lockbox discovery, and unlock procedures.