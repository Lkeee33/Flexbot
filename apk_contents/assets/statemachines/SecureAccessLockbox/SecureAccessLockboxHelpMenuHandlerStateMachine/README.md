# SecureAccessLockboxHelpMenuHandlerStateMachine

## Overview

The SecureAccessLockboxHelpMenuHandlerStateMachine manages help menu interactions for secure access lockbox operations. It records metrics for user interactions and routes users to appropriate help actions based on their selection.

## Purpose

This state machine is designed to:
- Track metrics for help menu option selections
- Route users to appropriate help actions (text, call, delivery problems, instructions)
- Launch sub-state machines for specific help scenarios
- Provide comprehensive support options for lockbox operations

## Input

### Expected Input Format
```json
{
  "lockboxDeliveryBundle": {...},
  "helpIngressPoint": "help_entry_point",
  "action": "help_action_type",
  "unlockIngressPoint": "unlock_entry_point"
}
```

### Input Parameters
- **lockboxDeliveryBundle**: Delivery bundle data containing lockbox-specific information. See `com.amazon.rabbit.android.accessinformation.lockbox.common.LockboxDeliveryBundle`.
- **helpIngressPoint**: Identifier for the help menu entry point
- **action**: The help action selected by the user
- **unlockIngressPoint**: Entry point for unlock operations (used in exception handling)

### Supported Actions
- **TEXT_HUB_OWNER**: Launch text customer functionality
- **CALL_HUB_OWNER**: Launch call customer functionality  
- **PROBLEM_WITH_DELIVERY**: Show unable to deliver options
- **HUB_DELIVERY_INSTRUCTION**: Show lockbox instructions

## Output

### Output Format
```json
{
  "results": { /* sub_state_machine_results */}
}
```

The output contains results from any launched sub-state machines, particularly from exception handling workflows.

## Error Handling

The state machine handles errors through:
- **Default choice**: Unknown actions default to exit without error
- **Sub-state machine failures**: Will propagate errors from launched state machines
- **Metrics failures**: Continues execution even if metrics recording fails

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is invoked when users access the help menu during lockbox operations, providing a centralized routing mechanism for various support options while ensuring proper metrics tracking.