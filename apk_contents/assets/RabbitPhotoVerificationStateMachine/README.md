# RabbitPhotoVerificationStateMachine

___
This state machine manages photo capturing for the Rabbit OBD.
It invokes the RPC (Reusable Photo Components) state machine to use the phone's camera and implements the BRICs for
screen reviews.
___

## Workflow Diagram
![State Machine Diagram](https://drive-render.corp.amazon.com/view/rabbitowl/OBD/RabbitPhotoVerificationStateMachine_Oct_11_2024.png)

___

## States in the State Machine

### GetLocalizeStrings

**Type:** Task

**Description:** This state is to get translated strings from the resource keys.

**BRIC:** Viewless-BRIC

### InitializingState

**Type:** Pass

**Description:** Initialize the state with photo instructions, setting up necessary metadata and status indicators. as if now it is set to accept one photo request. In the future, it will be reconfigured to accept multiple photo request.

### TransformToArray

**Type:** Pass

**Description:** Convert the photo instructions into an array to standardize the processing format.

### GetMLPhotoFeedbackWeblabTreatment

**Type:** Pass

**Description:** Read the `PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK` weblab treatment, which gates Bodhi (Instacheck) dark/blurry photo feedback for all callers of this state machine (OBD and C-Returns).

### GetPhotoCaptureRateMetricsWeblabTreatment

**Type:** Pass

**Description:** Read the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` weblab treatment, which gates emission of the photo outcome metric. That metric rides the already-registered event `user_interactedwith_feature`, carrying the fanout attribute `UI_FEATURE_TYPE` = `obd_photo_outcome` so these rows land in their own PMET MethodName without any `RabbitMobileMetricsCatalog` change. The tag is declared as `QuestionVerificationWeblab.OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` (`RABBIT_ANDROID_OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE_1472887`) in `RabbitAndroidQuestionVerification` and is resolved by tag, so renaming the constant silently stops the metric. Read once here, after `TransformToArray`, so the treatment is in scope on all four terminal paths. The treatment is only half the gate: each of the four gated rules in `HasMorePhotosToCapture` and `EvaluateRPCResult` requires the treatment to be `T1` **and** `$.workflowType` to equal `OPEN_BOX_DELIVERY`, evaluated in that order, because this state machine serves Customer Returns as well as OBD and the rows are named `obd_*`. The clause order is deliberate: `AndChoiceRule` folds its children with Kotlin `&&`, which short-circuits, so a Control device resolves one cheap top-level leaf and never evaluates the clauses added after it. On `C`, on any other treatment, or on a non-OBD workflow the gated rules do not match and routing falls through to the terminals unchanged, so the fail-safe direction is metric-off. An absent `$.workflowType` behaves the same way: `StringEquals` resolves the path under `DEFAULT_PATH_LEAF_TO_NULL`, so a missing top-level leaf reads as null, the comparison is simply false, and no `IsPresent` guard is needed.

### GetPhotosToCapture

**Type:** Pass

**Description:** Filter the list of photo instructions to identify those that are still marked as 'UNDONE'.

### HasMorePhotosToCapture

**Type:** Choice

**Description:** Check if there are more photos left to capture based on the filtered list.

### IsMLPhotoFeedbackEnabled

**Type:** Choice

**Description:** On `T1`, capture via `LaunchRPCInstacheckCoordinatorStateMachine`; otherwise via `LaunchRPCStateMachine`.

### LaunchRPCStateMachine

**Type:** Task

**Description:** Launch the Reusable Photo Capture State Machine for capturing the next photo in the list. And exports the output to the rpcResult of current instruction.

**BRIC:** Child SM invocation

### LaunchRPCInstacheckCoordinatorStateMachine

**Type:** Task

**Description:** Same as `LaunchRPCStateMachine`, but launches `PhotoCaptureInstacheckCoordinatorStateMachine`, which preloads the Bodhi model in parallel with the camera UI, turns on `isMLPhotoFeedbackEnabled`, and forwards its whole input to `PhotoCaptureStateMachine`. Reached only when the `PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK` weblab is enabled.

**BRIC:** Child SM invocation

### EvaluateRPCResult

**Type:** Choice

**Description:** Evaluate the result of the RPC call for the photo capture to determine the next step or exit.

### UpdateStatus

**Type:** Pass

**Description:** Update the status of the captured photo in the main list to 'DONE' and push it back to main list.

### UpdateList

**Type:** Pass

**Description:** Refresh the list of remaining photos to capture, removing those processing is completed.

### RecordPhotoObtained

**Type:** Task

**Description:** Emit the `user_interactedwith_feature` event with `UI_FEATURE_TYPE` = `obd_photo_outcome`, `STATUS` = `SUCCESS` and `SUCCESS` = 1.0 when the photo has been captured and confirmed, then continue to `ExitStateMachine`. Reached only when the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment is `T1` and `$.workflowType` equals `OPEN_BOX_DELIVERY`, so Customer Returns photo questions never emit here and the `obd_` name on `UI_FEATURE_TYPE` is accurate. One row per MEDIA question, unbatched. `SUCCESS` = 1.0 here against 0.0 at the other three terminals is what makes `avg` on this one MethodName a bounded 0–1 completion rate, with no metric math in the alarm; `WORKFLOW_TYPE` remains on the row as an existing pivot on the event, and with the gate in place it is always `OPEN_BOX_DELIVERY`. The `States.ALL` catch also routes to `ExitStateMachine`, so a failure in the emission cannot break item verification for either OBD or C-Returns. The catch sets `ResultPath` to `$.error`, which is load-bearing rather than cosmetic: a catcher that omits `ResultPath` discards the entire state input and keeps only `{Error, Cause}`, which would leave `ExitStateMachine` unable to resolve `$.photoInstructions[0]...` for `PHOTO_ID`, `PHOTO_META_DATA_ID` and `IMAGE_TYPE`. Because `ExitStateMachine` is a `Pass` state and `Pass` cannot carry a catch, that would surface as an uncatchable `States.ResultPathMatchFailure` and tear down the session — the opposite of the intent. All four catches here set `$.error` for the same reason, matching every other catcher in this package.

### RecordPhotoSkipped

**Type:** Task

**Description:** Emit the `user_interactedwith_feature` event with `UI_FEATURE_TYPE` = `obd_photo_outcome`, `STATUS` = `SKIPPED` and `SUCCESS` = 0.0 when the driver deliberately skipped the photo via the help menu (unable to take photo), then continue to `ExitOnSkipped`. Reached only when the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment is `T1` and `$.workflowType` equals `OPEN_BOX_DELIVERY`. The `States.ALL` catch also routes to `ExitOnSkipped`.

### RecordPhotoCancelled

**Type:** Task

**Description:** Emit the `user_interactedwith_feature` event with `UI_FEATURE_TYPE` = `obd_photo_outcome`, `STATUS` = `CANCELLED` and `SUCCESS` = 0.0 when the photo question was cancelled, then continue to `ExitOnCancelled`. Reached only when the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment is `T1` and `$.workflowType` equals `OPEN_BOX_DELIVERY`. The `States.ALL` catch also routes to `ExitOnCancelled`.

### RecordPhotoAbandoned

**Type:** Task

**Description:** Emit the `user_interactedwith_feature` event with `UI_FEATURE_TYPE` = `obd_photo_outcome`, `STATUS` = `BACK_PRESSED` and `SUCCESS` = 0.0 when the driver backed out of the camera, then continue to `ExitOnBackPressed`. Reached only when the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment is `T1` and `$.workflowType` equals `OPEN_BOX_DELIVERY`. This outcome is only observable here; the parent state machine routes `BACK_PRESSED` away from its metric block. The `States.ALL` catch also routes to `ExitOnBackPressed`.

### ExitOnCancelled

**Type:** Pass

**Description:** End the state machine on Cancelled use case.

### ExitOnSkipped

**Type:** Pass

**Description:** End the state machine on Skipped use case.

### ExitOnBackPressed

**Type:** Pass

**Description:** End the state machine on Back Pressed use case.

### ExitStateMachine

**Type:** Pass

**Description:** End the state machine and return photo question verification results.

___

## Input

Input require; Question with other meta-data.

From the input structure it is converted into the below input format as a list.
- [Photo Capture State Machine Input](https://code.amazon.com/packages/RabbitStandardDeliveryWorkflowStateMachine/blobs/mainline/--/main/PhotoCaptureStateMachine/README.md)

### Sample JSON Input

```json
{
  "question": {
    "actions": [{
      "actionType": "TAKE_PHOTO"
    }],
    "body": {
      "description": "description-3",
      "title": "item1-title-3"
    },
    "id": "question-id-3",
    "metaData": {
      "failureCode": "",
      "mediaUrls": ["http://myurl.com"],
      "type": "MEDIA"
    }
  },
  "transporterId": "testTransporterId",
  "stopId": "activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37",
  "placeId": "placeId",
  "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
  "contractIds": ["testContractId"],
  "scannableIds": ["testScannableId"],
  "substopKeys": ["activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37-group-60c8a44e-fa90-5907-9a8f-06cbb226e6e1-DELIVER"],
  "orderId": ["orderId"],
  "programType": "SPEC_AMZL",
  "rpcWorkflowType": "REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY",
  "workflowType": "OPEN_BOX_DELIVERY",
  "enableUnableToTakePhoto": "true"
}
```

## Output

- **questionVerificationResult:** List of rpcResult structured according to the questionVerificationResult model.

### Sample Output

```json
{
  "questionVerificationResult": {
    "associatedResults": {
      "PHOTO_ID": "0b167819-f44e-41df-9389-9d4ff770a0c2",
      "PHOTO_META_DATA_ID": "m-0b167819-f44e-41df-9389-9d4ff770a0c2",
      "IMAGE_TYPE": "PHOTO_ON_ATTENDED_DELIVERY",
      "CLIENT_UUID": "1ebf993e-e97b-433b-98ad-dc3e55a5ac9e"
    },
    "primaryResult": "SUCCESS",
    "status": "SUCCESS"
  },
  "userAction": "ANSWER_ENTERED"
}
```
