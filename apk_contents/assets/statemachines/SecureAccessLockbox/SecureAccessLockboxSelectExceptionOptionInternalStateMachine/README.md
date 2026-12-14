# SecureAccessLockboxSelectExceptionOptionInternalStateMachine

## Overview

The SecureAccessLockboxSelectExceptionOptionInternalStateMachine manages the internal workflow for exception option selection in secure access lockbox deliveries. It presents context-appropriate exception options and handles various failure scenarios with customer contact and key return workflows.

## Purpose

This state machine is designed to:
- Present context-appropriate exception options based on ingress point
- Handle various lockbox delivery failure scenarios
- Provide customer contact options (text/call) for resolution
- Manage key return workflows for different failure types
- Record metrics for exception handling and delivery failures
- Support multiple dialog types for different problem scenarios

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
- **helpIngressPoint**: Entry point identifier determining available options
- **unlockIngressPoint**: Entry point identifier for unlock-related contexts

### Supported Ingress Points
- **LOCKBOX_STORE_AVAILABILITY**: Store availability check context
- **LOCKBOX_STOREFRONT_PHOTOS**: Storefront photo viewing context
- **LOCKBOX_UNLOCK_INFORMATION**: Unlock information context
- **LOCKBOX_UNLOCK**: Unlock prompt context
- **LOCKBOX_UNLOCK_SUCCESS**: Successful unlock context
- **LOCKBOX_UNLOCK_ERROR**: Unlock error context
- **LOCKBOX_PACKAGE_PLACEMENT**: Package placement context
- **LOCKBOX_KEY_RETURN**: Key return context

## Output

### Output Format
```json
{
  "selection": "selected_option",
  "reason": { /* failure_reason */ },
  "reasonTitle": "display_text",
  "restartType": "restart_type"
}
```

### Restart Types
- **FAIL_DELIVERY**: Delivery should be marked as failed
- **RETURN_KEY**: Key return workflow should be initiated
- **KEY_RETURN_FAILURE**: Key return failed, finish delivery

## Error Handling

The state machine handles errors through:
- **Context-aware options**: Presents relevant options based on ingress point
- **Dialog retry**: Returns to option selection if dialogs are cancelled
- **Customer contact**: Provides text/call options for problem resolution
- **Metrics recording**: Tracks exception selections and delivery failures
- **Multiple exit paths**: Supports different resolution outcomes

Errors should be handled by the calling workflow or application layer.

## Usage Context

This state machine is the core internal workflow for exception handling, invoked by the wrapper SecureAccessLockboxSelectExceptionOptionStateMachine to handle detailed problem selection and resolution workflows.