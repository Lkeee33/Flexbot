# SecureAccessLockboxPostScanningStateMachine

## Overview

The SecureAccessLockboxPostScanningStateMachine is a wrapper state machine that manages post-scanning operations for secure access lockbox deliveries. It prepares delivery bundle data and delegates the main workflow to an internal state machine while providing error handling and metrics recording.

## Purpose

This state machine is designed to:
- Prepare lockbox delivery bundle from scanning models
- Launch the internal post-scanning workflow
- Handle errors from child state machine execution
- Record failure metrics for monitoring and debugging
- Provide a clean interface for post-scanning operations

## Input

### Expected Input Format
```json
{
  "models": {
    "addressBundle": {...},
    "stopId": "stop_identifier",
    "substopKey": "substop_key",
    "contractIds": ["contract_id_list"],
    "lockbox": {/* lockbox_data */},
    "lockboxUnlocked": true,
    "scannableIds": ["scannable_id_list"]
  }
}
```

### Input Parameters
- **models.addressBundle**: Address information for the delivery location
- **models.stopId**: Unique identifier for the delivery stop
- **models.substopKey**: Key for the specific substop
- **models.contractIds**: List of transport request/contract identifiers
- **models.lockbox**: Lockbox-specific data and configuration
- **models.lockboxUnlocked**: Boolean indicating if lockbox was successfully unlocked
- **models.scannableIds**: List of scannable identifiers for the delivery

## Output

### Output Format
```json
{
  "action": "action_type",
  "failureReason": { /* optional failure details */ }
}
```

### Possible Actions
- **CONTINUE**: Normal completion of post-scanning workflow
- **FAIL_DELIVERY**: Delivery failed during post-scanning operations

## Error Handling

The state machine handles errors through:
- **Child state machine failures**: Catches errors from internal state machine execution
- **Metrics recording**: Records failure information for monitoring
- **Graceful degradation**: Continues with CONTINUE action even after failures
- **Error propagation**: Maintains error context for debugging

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked after successful scanning operations for lockbox deliveries, managing the transition from scanning to package placement and key return workflows.