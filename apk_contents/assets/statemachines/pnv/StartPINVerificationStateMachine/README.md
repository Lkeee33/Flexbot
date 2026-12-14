# PIN Verification State Machine

## 📋 Overview

The **PINVerificationStateMachine** is an state machine that handles phone number-based PIN verification for delivery workflows.
---

## 🎯 Purpose

- Verify customer identity using phone number PIN validation
- Support resume capability through checkpoint persistence
- Handle help menu interactions and restarts
- Provide localized user experience
- Ensure secure delivery workflows

---

## 🔄 High-Level Flow

**Note:** Checks and initialization happen first, then main tasks execute.

```mermaid
graph TD
    A[Start] --> B{Check: Help Menu Restart?}
    B -->|Yes| C[Handle Restart]
    B -->|No| D[Init: Strings]
    D --> E[Init: Localize Strings]
    E --> F[Init: Organize Resources]
    F --> G{Check: Recipient Name?}
    G -->|Present| H[Set: Recipient Name]
    G -->|Missing| I[Set: Default Name]
    H --> J[TASK: Get PIN Properties]
    I --> J
    J --> K{Check: PIN Type?}
    K -->|PHONE_NUMBER| L[TASK: Launch Guidance SM]
    K -->|Other| M[Exit: Empty Result]
    L --> N[Init: Checkpoint Data]
    N --> O[Check: Retrieve Checkpoints]
    O --> P{Check: Checkpoint Exists?}
    P -->|No| Q[Init: Setup Checkpoint]
    Q --> O
    P -->|Yes| R{Check: Resume State?}
    R -->|SUCCESS| S[Set: Success Result]
    R -->|FAIL| T[Set: Fail Result]
    R -->|PENDING| U[TASK: Mask PIN]
    U --> V[TASK: PIN Verification]
    V --> W{Check: Verified?}
    W -->|Yes| X[Save: Success Checkpoint]
    W -->|No| Y[Save: Fail Checkpoint]
    X --> S
    Y --> T
    S --> Z[TASK: Show Success UI]
    T --> AA[TASK: Show Failure UI]
    Z --> AB[Exit]
    AA --> AB
    M --> AB
    C --> AB
```

---

## 📥 Input Schema

```json
{
  "stopId": "string",
  "transporterId": "string",
  "fulfillments": "array",
  "addressBundle": {
    "address": {
      "name": "string (optional)",
      "phoneNumber": "string (required)",
      ...
    }
  },
  "featureFlags": {
    "isPINVerificationEnabled": "boolean",
    "maxStartPINVerificationNaviDisplayCount": "number",
    "useInAppChat": "boolean (optional)"
  },
  "checkPointsTable": "string",
  "workflowType": "string"
}
```

### Required Fields
- ✅ `stopId` - Unique stop identifier
- ✅ `addressBundle.address.phoneNumber` - Customer phone number for PIN verification
- ✅ `checkPointsTable` - Database table for checkpoints
- ✅ `workflowType` - Workflow type (e.g., "OPEN_BOX_DELIVERY")
- ✅ `featureFlags.isPINVerificationEnabled` - Feature toggle (boolean)
- ✅ `featureFlags.maxStartPINVerificationNaviDisplayCount` - Max guidance displays (number)

### Optional Fields
- `addressBundle.address.name` - Recipient name (fallback to default if not provided)
- `transporterId` - Transporter identifier
- `fulfillments` - Array of fulfillments to process
- `featureFlags.useInAppChat` - Enable in-app chat for help menu text customer option

---

## 📤 Output Schema

### Success Case
```json
{
  "actionableFulfillments": [...],
  "subWorkflowType": "START_PIN_VERIFICATION",
  "result": "PIN_VALIDATION_SUCCEEDED"
}
```

### Failure Case
```json
{
  "subWorkflowType": "START_PIN_VERIFICATION",
  "result": "PIN_VALIDATION_FAILED"
}
```

### Help Menu Restart
```json
{
  "helpMenuResult": {...},
  "action": "HELP_MENU_RESTART",
  "subWorkflowType": "START_PIN_VERIFICATION"
}
```

---

## 🏗️ State Breakdown

### 1. **Entry & Routing States**

| State                     | Type   | Purpose                              |
|---------------------------|--------|--------------------------------------|
| `CheckForHelpMenuRestart` | Choice | Detects if restarting from help menu |
| `HandleHelpMenuRestart`   | Choice | Routes restart types                 |
| `EvaluatePINType`         | Choice | Validates PIN type is PHONE_NUMBER   |

### 2. **Initialization States**

| State                                   | Type   | Purpose                              |
|-----------------------------------------|--------|--------------------------------------|
| `InitializeStrings`                     | Pass   | Lists string keys for localization   |
| `LocalizeStrings`                       | Task   | Fetches localized strings            |
| `OrganizeStartPINVerificationResources` | Pass   | Structures UI resources              |
| `ChooseRecipientName`                   | Choice | Checks if recipient name exists      |
| `SetRecipientName`                      | Pass   | Sets recipient name from address     |
| `SetDefaultRecipientName`               | Pass   | Sets default recipient name fallback |

### 3. **PIN Properties & Validation**

| State                                            | Type   | Purpose                                              |
|--------------------------------------------------|--------|------------------------------------------------------|
| `GetStartPINVerificationProperties`              | Task   | Gets PIN config (type, length, format, max attempts) |
| `LaunchStartPINVerificationGuidanceStateMachine` | Task   | Shows guidance UI to driver                          |
| `MaskPIN`                                        | Task   | Formats and masks phone number                       |
| `StartPINVerification`                           | Task   | Presents PIN input UI and validates                  |
| `CheckStartPINVerificationResult`                | Choice | Evaluates verification result                        |

### 4. **Checkpoint Management**

| State                                        | Type   | Purpose                              |
|----------------------------------------------|--------|--------------------------------------|
| `InitCheckpointPredicateData`                | Pass   | Prepares checkpoint query data       |
| `RetrieveCheckpoints`                        | Task   | Fetches existing checkpoints from DB |
| `HasCheckpoints`                             | Choice | Checks if valid checkpoint exists    |
| `SetupCheckpoints`                           | Task   | Creates initial PENDING checkpoint   |
| `ResumeFromCheckpoint`                       | Choice | Routes based on checkpoint state     |
| `SetStartPINVerificationSucceededCheckpoint` | Task   | Saves SUCCESS to DB                  |
| `SetStartPINVerificationFailedCheckpoint`    | Task   | Saves FAIL to DB                     |

**Checkpoint States:**
- `PENDING` - Verification in progress
- `SUCCESS` - Already verified
- `FAIL` - Already failed

### 5. **Result Handling & UI**

| State                                    | Type | Purpose                          |
|------------------------------------------|------|----------------------------------|
| `SetStartPINVerificationSucceededResult` | Pass | Formats success output           |
| `SetStartPINVerificationFailedResult`    | Pass | Formats failure output           |
| `ShowStartPINVerificationSuccessResult`  | Task | Displays success UI with banner  |
| `ShowStartPINVerificationFailureResult`  | Task | Displays failure UI with warning |

### 6. **Exit States**

| State                          | Type    | Purpose                                    |
|--------------------------------|---------|--------------------------------------------|
| `CompileEmptyResult`           | Pass    | Returns empty result when PIN type invalid |
| `CompileHelpMenuRestartResult` | Pass    | Returns help menu restart data             |
| `ExitStateMachine`             | Succeed | Terminal success state                     |
| `UnrecognizedHelpMenuRestart`  | Fail    | Terminal error state                       |

---

## 🔧 Key Features

### ✅ Checkpoint Persistence
- Saves verification state to database
- Supports resume after app crash/restart
- Prevents duplicate verification

### ✅ Help Menu Integration
- Handles help menu interruptions
- Supports restart from help menu
- Preserves context across restarts

**Available Help Menu Options (during `StartPINVerification` state):**
1. **Call Support** (Priority 6.0) - Launches `RabbitCallSupportStateMachine`
2. **Call Customer** (Priority 5.0) - Launches `RabbitCallCustomerStateMachine` 
3. **Text Customer** (Priority 4.0) - Launches `RabbitTextCustomerStateMachine` with in-app chat support
4. **Unable to Deliver** (Priority 3.0) - Launches `RabbitMarkExceptionStateMachineV3` for marking delivery exceptions
5. **Problem with Package** (Priority 2.0) - Launches `RabbitReturnPackagesStateMachineV3` for package return workflow

Note: Help menu restart types `WRITE_FULFILLMENT_UPDATES` and `PACKAGE_UPDATE` are supported.

### ✅ Localization
- Fetches strings based on driver's locale
- Supports multiple languages
- Fallback to default strings

### ✅ Error Handling
- Graceful failure with user feedback
- Database error recovery
- Invalid input handling

### ✅ Feature Flagging
- Can be disabled via feature flag
- Graceful degradation when disabled

---

## 📦 Dependencies

### External Tasks
- `rabbit:common:LocalizeStringsTask` - String localization
- `rabbit:platform:StateMachineLaunchTask` - Launches guidance state machine
- `rabbit:questionverification:GetStartPINVerificationPropertiesTask` - Gets PIN config
- `rabbit:common:ParseMaskedPINTask` - Formats phone number
- `rabbit:common:RequirePINValidationTask` - PIN input UI
- `rabbit:securedelivery:PerformConsentCheckTask` - Failure UI
- `rabbit:Select` - Database SELECT
- `rabbit:Upsert` - Database UPSERT

### Child State Machines
- `StartPINVerificationGuidanceStateMachine` - Shows guidance to driver

---

## 🚀 Usage Example

### JSON
```json
{
  "stopId": "activity-16ca5eec-b394-41ac-f02f-76bbfa22ba50",
  "transporterId": "$.transporterId",
  "fulfillments": [{
    "fulfillment": {
      "id": "version:v0:contractId:tr-sh-98ca5ee6-a0eb-69e0-6266-4dcf879702e7:suffix:operation-:cw-tr-sh-98ca5ee6-a0eb-69e0-6266-4dcf879702e7:deliver",
      "type": "VAS_ATTENDED_DELIVERY",
      "status": "IN_PROGRESS"
    }
  }],
  "addressBundle": {
    "address": {
      "id": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
      "addressType": "RESIDENTIAL",
      "name": "Lenovo",
      "line1": "390 Old Mahabalipuram Road",
      "line2": "Apt 4B",

      "city": "Chennai",
      "state": "TAMIL NADU",
      "country": "IN",
      "zipCode": "600096",
      "phoneNumber": "+919668772288",
      "accessCodes": ["tea"],
      "existingBusinessHours": {},
    "safetyAttributeRiskLevelMap": {},
    "geocodeMap": {},
      "hasSecureAccess": false
    }
  },
  "featureFlags": {
    "isPINVerificationEnabled": true,
    "maxStartPINVerificationNaviDisplayCount": 5,
    "useInAppChat": true
  },
  "checkPointsTable": "StartPIVCheckPointsTable",
  "workflowType": "OPEN_BOX_DELIVERY"
}
```

---

## ⚠️ Error Scenarios

| Error                            | Cause                  | Handling             |
|----------------------------------|------------------------|----------------------|
| `UNRECOGNIZED_HELP_MENU_RESTART` | Unknown restart type   | Fails state machine  |
| `PathNotFoundException`          | Missing required field | Task failure         |
| `States.TaskFailed`              | Database error         | Propagates to caller |
| Feature flag disabled            | `isPNVEnabled = false` | Returns empty result |
| Invalid PIN type                 | Not "PHONE_NUMBER"     | Returns empty result |

---

## 📊 Metrics & Logging

All states log:
- ⭐ State machine start/end
- 🔵 State start
- 🟢 State success
- 🔴 State failure
- ❌ State machine failure

Example:
```
🔵 [Task|rabbit:common:RequirePINValidationTask] StartPINVerification BEGAN
🟢 StartPINVerification ENDED {"output": true}
```

---

## 🔐 Security Considerations

- ✅ Phone numbers are masked before display
- ✅ PIN validation happens server-side
- ✅ Checkpoint data is encrypted at rest
- ✅ No sensitive data in logs
- ✅ Max attempt count enforced (default: 3)

---

## 🧪 Testing

### Test Cases
1. ✅ Happy path - Successful verification
2. ✅ Failed verification - Wrong PIN
3. ✅ Feature disabled - Skip verification
4. ✅ Checkpoint resume - SUCCESS state
5. ✅ Checkpoint resume - FAIL state
6. ✅ Checkpoint resume - PENDING state
7. ✅ Missing recipient name - Use default
8. ✅ Help menu restart
9. ✅ Invalid PIN type

---
