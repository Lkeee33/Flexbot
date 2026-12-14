# SecureAccessLockboxUnlockStateMachine

## Overview

The SecureAccessLockboxUnlockStateMachine manages the lockbox unlock process for secure access deliveries. It handles the complete workflow from unlock attempt through success/failure handling, customer contact options, and help menu restart scenarios.

## Purpose

This state machine is designed to:
- Present lockbox unlock prompts to delivery personnel
- Handle both successful and failed unlock attempts
- Provide customer contact options (text/call) when unlock fails
- Launch guidance workflows for unlock instruction viewing
- Support help menu restart scenarios with appropriate recovery paths
- Manage state recovery and navigation after interruptions

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "ingressPoint": "entry_point_identifier",
  "Lifecycle": "lifecycle_state",
  "PreviousState": "previous_state_name",
  "helpMenu": {
    "restartType": "restart_type"
  }
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Complete delivery bundle with lockbox information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **ingressPoint**: Entry point identifier for the unlock process
- **Lifecycle**: Lifecycle state for restart handling
- **PreviousState**: Previous state for navigation recovery
- **helpMenu**: Help menu restart configuration

## Output

### Output Format
```json
{
  "action": "action_type",
  "reason": { /* optional failure details */ }
}
```

### Possible Actions
- **CONTINUE**: Successful unlock, proceed with delivery
- **TRY_AGAIN**: Unlock failed, retry the unlock process
- **RETURN_KEY**: Key return workflow should be initiated
- **FINISH_DELIVERY**: Complete delivery with specific reason
- **FAIL_DELIVERY**: Mark delivery as failed

## Error Handling

The state machine handles errors through:
- **Help menu restart**: Supports restart from help menu interactions with different restart types
- **State recovery**: Can resume from previous states after interruption
- **Unlock failure handling**: Provides customer contact and guidance options
- **Retry mechanisms**: Allows users to retry unlock attempts
- **Multiple exit paths**: Supports different resolution outcomes

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked when delivery personnel need to unlock secure access lockboxes, providing a comprehensive workflow for handling both successful unlocks and various failure scenarios with appropriate recovery options.