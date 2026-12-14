# SecureAccessLockboxForcedGuidanceStateMachine

## Overview

The SecureAccessLockboxForcedGuidanceStateMachine is a simple state machine that forcibly presents lockbox guidance to users. This state machine bypasses any pre-checks or conditions and directly displays guidance content for secure access lockbox operations.

## Purpose

This state machine is designed to:
- Force display of lockbox guidance regardless of user preferences or previous interactions
- Present guidance with lockbox delivery bundle context
- Support mandatory guidance scenarios where user education is required

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "ingressPoint": "entry_point_identifier"
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Delivery bundle data containing lockbox-specific information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **ingressPoint**: Identifier for the entry point or context from which guidance is being forced

## Output

### Output Format
The state machine completes without specific output data, as its primary purpose is to present guidance UI.

## Error Handling

The state machine handles errors through:
- **Task failures**: Will propagate errors from the PresentLockboxForcedGuidanceTask
- **Simple flow**: Minimal error paths due to straightforward execution

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked when lockbox guidance must be shown to users regardless of their previous interactions or preferences, typically for compliance or safety requirements.