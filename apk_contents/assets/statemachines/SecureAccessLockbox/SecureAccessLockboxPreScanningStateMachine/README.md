# SecureAccessLockboxPreScanningStateMachine

## Overview

The SecureAccessLockboxPreScanningStateMachine is a wrapper state machine that manages pre-scanning operations for secure access lockbox deliveries. It prepares delivery bundle data and delegates the main workflow to an internal state machine while providing error handling and metrics recording.

## Purpose

This state machine is designed to:
- Prepare lockbox delivery bundle from scanning models
- Launch the internal pre-scanning workflow
- Handle errors from child state machine execution
- Record failure metrics for monitoring and debugging
- Provide a clean interface for pre-scanning operations

## Input

### Expected Input Format
```json
{
  "models": {
    "addressBundle": {...},
    "stopId": "stop_identifier",
    "substopKey": "substop_key",
    "contractIds": ["contract_id_list"]
  }
}
```

### Input Parameters
- **models.addressBundle**: Address information for the delivery location
- **models.stopId**: Unique identifier for the delivery stop
- **models.substopKey**: Key for the specific substop
- **models.contractIds**: List of transport request/contract identifiers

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
- **SCAN_PACKAGES**: Proceed to package scanning workflow
- **FAIL_DELIVERY**: Delivery failed during pre-scanning operations

## Error Handling

The state machine handles errors through:
- **Child state machine failures**: Catches errors from internal state machine execution
- **Metrics recording**: Records failure information for monitoring
- **Graceful degradation**: Continues with SCAN_PACKAGES action even after failures
- **Default lockbox state**: Sets lockboxUnlocked to false on abnormal exit

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked before scanning operations for lockbox deliveries, managing store availability checks, lockbox discovery, and unlock procedures to prepare for package scanning.