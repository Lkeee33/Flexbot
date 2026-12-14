# SecureAccessLockboxSelectExceptionOptionStateMachine

## Overview

The SecureAccessLockboxSelectExceptionOptionStateMachine is a wrapper state machine that manages exception option selection for secure access lockbox deliveries. It delegates the main workflow to an internal state machine while providing error handling and metrics recording.

## Purpose

This state machine is designed to:
- Launch the internal exception option selection workflow
- Handle errors from child state machine execution
- Record failure metrics for monitoring and debugging
- Provide a clean interface for exception handling operations

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "helpIngressPoint": "help_entry_point",
  "unlockIngressPoint": "unlock_entry_point"
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Complete delivery bundle with lockbox information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **helpIngressPoint**: Entry point identifier for help menu context
- **unlockIngressPoint**: Entry point identifier for unlock operations

## Output

The state machine passes through the output from the internal state machine, which includes exception selection results and restart type information.

## Error Handling

The state machine handles errors through:
- **Child state machine failures**: Catches errors from internal state machine execution
- **Metrics recording**: Records failure information for monitoring
- **Fail state**: Terminates abnormally on unrecoverable errors
- **Error propagation**: Maintains error context for debugging

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked when users encounter problems during lockbox operations and need to select from available exception handling options, typically accessed through help menus.