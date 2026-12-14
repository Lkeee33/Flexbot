# Item Verification State Machine

This state machine (`RabbitItemVerificationStateMachine`) shows the workflow of OBD(Open Box Delivery) Item/Question Verification. At this time, the state machine:

- Presents Question Verification Screen
  - Includes Text Question, Multiple Option Question and Media(Photo) Question
- Presents Photo Capture and Photo Review Screen for Photo Question

___

## Workflow Diagram
![State Machine Diagram](https://drive-render.corp.amazon.com/view/rabbitowl/OBD/RabbitItemVerificationStateMachine_Dec_30_2024.png)

___

## HelpMenu

- Call Customer
- Text Customer
- Unable to take photo
- Driver Support
- Emergency Help

___

## Input

- **placeId** (`String`) - Used as the place or location identifier.
- **addressId** (`String`) - Used as the unique identifier for the delivery address.
- **stopId** (`String`) - Used as the unique identifier for the stop.
- **transporterId** (`String`) - Used as the transporter identifier, or `null` if not applicable.
- **programType** (`TakePhotoProgramType`) - An enum value set to `SPEC_AMZL`, which is used in photo metadata. [Enum Documentation](https://code.amazon.com/packages/RabbitReusablePhotoComponent-Kotlin/blobs/mainline/--/src/main/kotlin/com/amazon/rabbit/android/reusablephotocomponent/capturephoto/takephoto/TakePhotoTaskHandlerContract.kt)
- **fulfillments** (`List<FulfillmentBundle>`) - List of fulfillment bundles used to derive other required parameters internally in SM.
- **questionWorkflowConstructs** - Object containing questions' info which need to be verified.
- **workflowType** (`WorkFlow`) - An enum value set to `OPEN_BOX_DELIVERY`, which is used as workflow type.
- **enableUnableToTakePhoto** (`Boolean`, optional) - Controls the visibility of the "Unable to Take Photo" help menu option in photo capture screens.

___

### Sample input:

- https://drive.corp.amazon.com/documents/rabbitowl/OBD/RabbitItemVerificationStateMachine_Sample_Input_Jan22_2025.txt

___

## Output
- **questionVerificationWorkflowData** - The verification result containing question info/status and target info.
- **targetVerificationStatusData** - The data containing target verification status.

___

### Sample output:

```json
{
    "questionVerificationWorkflowData": [{
        "questionStatusMap": {
            "f6cd5510-3d47-4c2c-bcaa-440fc2fbba34": {
                "associatedResults": {
                    "CLIENT_RESPONSE": "Yes"
                },
                "primaryResult": "SUCCESS",
                "status": "SUCCESS"
            },
            "c85918bd-9a97-42cc-a2c2-059f4a5ea1d8": {
                "associatedResults": {
                    "CLIENT_RESPONSE": "Yes"
                },
                "primaryResult": "SUCCESS",
                "status": "SUCCESS"
            },
            "c7154b4a-5c29-455f-a361-c6788950f4dc": {
                "associatedResults": {
                    "CLIENT_RESPONSE": "Yes"
                },
                "primaryResult": "SUCCESS",
                "status": "SUCCESS"
            },
            "1b4b721f-0ad7-44d1-9889-9319cd4dc744": {
                "associatedResults": {
                    "PHOTO_ID": "87217048-48e7-4fbd-946c-429273c14c16",
                    "PHOTO_META_DATA_ID": "m-87217048-48e7-4fbd-946c-429273c14c16",
                    "IMAGE_TYPE": "PHOTO_ON_ATTENDED_DELIVERY",
                    "CLIENT_UUID": "944ff4d9-c4b3-4cfa-b8a1-238a2efd807c"
                },
                "primaryResult": "SUCCESS",
                "status": "SUCCESS"
            },
            "57cfd131-c48d-4aa7-b324-ae354f83eb3f": {
                "associatedResults": {
                    "PHOTO_ID": "5f965f28-cbea-400f-a360-4669e6bcf9cb",
                    "PHOTO_META_DATA_ID": "m-5f965f28-cbea-400f-a360-4669e6bcf9cb",
                    "IMAGE_TYPE": "PHOTO_ON_ATTENDED_DELIVERY",
                    "CLIENT_UUID": "fafe6217-0876-467a-a8f9-6fc12f763d4b"
                },
                "primaryResult": "SUCCESS",
                "status": "SUCCESS"
            }
        },
        "targetId": "12087358681945",
        "terminalNodeId": "dd8ca88d-b611-43f3-a171-f0948084c892",
        "trackingId": "14931140659761"
    }],
    "targetVerificationStatusData": [{
        "stopId": "activity-12c90da1-2ee7-a465-3a27-8ddecf58adc9",
        "scannableId": "14931140659761",
        "targetId": "12087358681945",
        "terminationStatus": "SUCCESS",
        "terminationId": "dd8ca88d-b611-43f3-a171-f0948084c892"
    }]
}
```

___

## States in the State Machine

### SpanStart_ItemVerificationWorkflow

**Type:** Task (`rabbit:common:RecordSpanStartTask`)

**Description:** Start state. Starts the `ItemVerificationWorkflow` workflow span (`user_started_workflow`). A failure is caught into `$.spanError` and does not change the flow.

### SpanTimeStart_ItemVerificationWorkflow

**Type:** Pass

**Description:** Records the SNTP span start time and `success: true` in `$.itemVerificationWorkflowSpan`, then continues to `CheckSource`.

### InitializeRequiredParameters

**Type:** Pass

**Description:** Initialize required parameters to perform question verification by using passed in fulfillments",

**Output:** Required parameters structure

### FetchTargetsWithQuestions

**Type:** Task

**Description:** This state is to fetch verification questions from workflow constructs paired with package.

**Output:** List of packages with its targets and questions to be verified (`$.packageQuestions`).

### ClearQuestionWCs

**Type:** Pass

**Description:** This state is to remove question WCs from input - to reduce input($) size.

**Output:** Question workflow constructs to be removed (`$.questionWorkflowConstructs`).

### GetPhotoCaptureRateMetricsWeblabTreatment

**Type:** Pass

**Description:** This state reads the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` weblab treatment, which gates emission of the item-verification-started metric. That metric rides the already-registered event `user_interactedwith_feature`, carrying the fanout attribute `UI_FEATURE_TYPE` = `obd_itemverification_started` so these rows land in their own PMET MethodName without any `RabbitMobileMetricsCatalog` change. The tag is declared as `QuestionVerificationWeblab.OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` (`RABBIT_ANDROID_OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE_1472887`) in `RabbitAndroidQuestionVerification` and is resolved by tag, so renaming the constant silently stops the metric. It sits outside the per-package loop so the treatment is read once per verification session rather than once per package. The treatment is only half the gate: `IsPackageVerified` requires the treatment to be `T1` **and** `$.workflowType` to equal `OPEN_BOX_DELIVERY`, evaluated in that order, because this state machine serves Customer Returns as well as OBD and the rows are named `obd_*`. On `C`, on any other treatment, or on a non-OBD workflow the rule does not match and the `Default` routes straight to `RetrievingTargetsFromPackage`, so the fail-safe direction is metric-off. An absent `$.workflowType` is the same fail-safe: `StringEquals` resolves the path under `DEFAULT_PATH_LEAF_TO_NULL`, so a missing top-level leaf reads as null, the comparison is simply false, and no `IsPresent` guard is needed.

**Output:** Weblab treatment (`$.photoCaptureRateMetricsWeblab`).

### HasMorePackageToVerify

**Type:** Choice

**Description:** This state is to check if there are any more packages which need to be verified.

### IsPackageVerified

**Type:** Choice

**Description:** This state is to check if the package has been verified. A verified package routes to `GetRemainingPackages` regardless of weblab treatment — that rule is pre-existing routing and stays first, so it wins whatever the gate says. An unverified package routes to `RecordPackageVerificationMetric` only when the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment is `T1` **and** `$.workflowType` equals `OPEN_BOX_DELIVERY`, and otherwise falls through to `RetrievingTargetsFromPackage`.

The two gate clauses are ordered weblab then workflow type, and that order is deliberate: `AndChoiceRule` folds its children with Kotlin `&&`, which short-circuits, so a Control device resolves one cheap top-level leaf and never evaluates the workflow-type clause. An absent `$.workflowType` resolves to null under `DEFAULT_PATH_LEAF_TO_NULL` rather than throwing, so the rule is false and the metric is simply off; no `IsPresent` guard is required.

### RecordPackageVerificationMetric

**Type:** Task

**Description:** Emit the `user_interactedwith_feature` event with `UI_FEATURE_TYPE` = `obd_itemverification_started` for each package about to be verified, then continue to `RetrievingTargetsFromPackage`. This is the denominator for the OBD photo completion rate, and `UI_FEATURE_TYPE` deliberately differs from the numerator's `obd_photo_outcome` in `RabbitPhotoVerificationStateMachine` so the two emissions occupy separate PMET MethodNames while sharing one registered event.

Sitting inside the per-package loop is what fixes the grain: a stop holding N OBD packages emits N rows, and `InitializeRequiredParameters` establishes package : TR as 1 : 1, so both launch paths — `VasAttendedDeliveryStateMachine` (per stop) and `RabbitItemVerificationShimStateMachine` (per TR) — yield one row per TR. Packages already verified never reach here; `IsPackageVerified` routes them to `GetRemainingPackages`. `SUCCESS` is 1 unconditionally because the row count is the signal, so use `Stat` = `n` rather than `avg`. `SCANNABLE_ID` takes `$.packageQuestions[0].scannableId` directly rather than the joined form, so Helios can count distinct packages; `TRANSPORT_REQUEST_ID` is the session's joined contract list, since `packageQuestions` entries carry no TR id of their own.

Reaching this state requires the `OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE` treatment to be `T1` and `$.workflowType` to equal `OPEN_BOX_DELIVERY`, so Customer Returns sessions never emit here and the `obd_` name on `UI_FEATURE_TYPE` is accurate rather than aspirational.

The `States.ALL` catch also routes to `RetrievingTargetsFromPackage`, and is required rather than optional here: the state invokes `JoinToStringTask` and `RecordMetricsTask`, either of which can throw, and it sits on the critical path of every OBD item verification — so a failure inside a metric emission must not fail the session. Note the gate now guarantees `$.workflowType` is present and equal to `OPEN_BOX_DELIVERY` before this state runs, so a missing workflow type is no longer one of the failures the catch has to absorb.

**Output:** Discarded to `$.garbage`; on failure the error is written to `$.error`.

### RetrievingTargetsFromPackage

**Type:** Pass

**Description:** This state retrieves targets to be verified from package,

**Output:** Targets with questions

### HasMoreTargetsToVerify

**Type:** Choice

**Description:** This state is to check if there are any more targets which need to be verified.

### InitializeCurrentVerification

**Type:** Pass

**Description:** This state is to initialize current question verification's context including current question, etc.

**Output:** Current question context, including verification title, current question, next question info, etc (`$.currentVerificationContext`).

### InitializePreviousQuestionContext

**Type:** Pass

**Description:** This state is to initialize previous question info for all the verified questions.

**Output:** Previous Question Context, including target(item) id and prevQuestionMap (`$.previousQuestionContext`).

### GetRPCWorkflowType

**Type:** Task

**Description:** This state is to get RPC workflow type based on the given workflow type.

**Output:** RPC workflow type (`$.rpcWorkflowType`).

**BRIC:** Viewless-BRIC

### CheckEnableUnableToTakePhoto

**Type:** Choice

**Description:** This state checks if the `enableUnableToTakePhoto` parameter exists in the input. If present, proceeds to question verification. If not provided, sets a default value to ensure backward compatibility.

**Output:** Routes to either `DetermineNextQuestion` (if present) or `SetDefaultEnableUnableToTakePhoto` (if missing).

### SetDefaultEnableUnableToTakePhoto

**Type:** Pass

**Description:** This state sets the default value for `enableUnableToTakePhoto` to `true` when the parameter is not provided in input. This ensures backward compatibility with existing callers and provides a safe default behavior (showing the "Unable to Take Photo" help menu option).

**Output:** Sets `$.enableUnableToTakePhoto` to `true`.

### DetermineNextQuestion

**Type:** Task

**Description:** This state is to get the next available question to start the question verification flow.

**Output:** Next question information (`$.currentVerificationContext.nextQuestioninfo`).

**BRIC:** Viewless-BRIC

### HasValidNextQuestion

**Type:** Choice

**Description:** This state is to check if the next question info is valid.

### HasMoreQuestionsToVerify

**Type:** Choice

**Description:** This state is to check if there are more questions which need to be verified.

### UpdatePreviousQuestionMap

**Type:** Task

**Description:** This state is to update prevQuestionMap with mapping between next question id and current question id.

**Output:** Previous question map (`$.previousQuestionContext.prevQuestionMap`).

**BRIC:** Viewless-BRIC

### NavigateNextQuestion

**Type:** Pass

**Description:** This state is to navigate to the next question in the remaining questions.

**Output:** Current question context which contains the next question info (`$.currentVerificationContext`).

### GetNextQuestion

**Type:** Pass

**Description:** This state is to get the next question in the remaining questions.

**Output:** Current question context which contains the next question info (`$.currentVerificationContext`).

### DetermineQuestionTypes

**Type:** Choice

**Description:** This state is to decide to invoke different question verification flow depending on different question types.

### TextQuestionVerification

**Type:** Task

**Description:** This state is to display text verification question for user to answer.

**Output:** Current text question verification result.

**BRIC:** View-BRIC

### MultiOptionQuestionVerification

**Type:** Task

**Description:** This state is to display multiple option verification question for user to answer.

**Output:** Current option question verification result.

**BRIC:** View-BRIC

### PhotoQuestionVerification

**Type:** Task

**Description:** This state is to launch Photo Capturing State Machine (`RabbitPhotoVerificationStateMachine`) to display photo verification question.

**Output:** Current photo question verification result.

**BRIC:** View-BRIC, Child State Machine invocation

### UpdateCurrentQuestionResult

**Type:** Pass

**Description:** This state is to update current question's result with the verification result.

**Output:** Current question containing the verification result (`$.currentVerificationContext.currentQuestion`).

### DetermineUserAction

**Type:** Choice

**Description:** This state is to check user action to determine moving forward or going back to the last verified question.

### CreateVerifiedQuestionRecord

**Type:** Pass

**Description:** This state is to create one question's verification result record.

**Output:** Question verification result record (`$.verifiedQuestionRecord`).

### SaveVerifiedQuestionRecord

**Type:** Task

**Description:** This state is to save one question's verification result record into database.

**BRIC:** Viewless-BRIC

### DeterminePreviousQuestion

**Type:** Task

**Description:** This state is to get the previous question to continue the question verification flow.

**Output:** Next Question (last verified question) Information (`$.currentVerificationContext.nextQuestioninfo`).

**BRIC:** Viewless-BRIC

### HasValidPreviousQuestion

**Type:** Choice

**Description:** This state is to check if the previous question info is valid.

### RetrievePreviousQuestionVerificationRecords

**Type:** Task

**Description:** This state is to retrieve the previous question verification records from the verifiedQuestion tables.

**Output:** The previous question verification records (`$.previousQuestionRecords`).

**BRIC:** Viewless-BRIC

### SimplifyPreviousQuestionVerificationRecords

**Type:** Pass

**Description:** This state is to simplify the previous question verification result records.

**Output:** The simplified previous question verification records (`$.simplePreviousQuestionRecords`).

### ShouldDeletePreviousQuestionVerificationRecords

**Type:** Choice

**Description:** This state is to check if the previous question verification result records exist, to decide if delete the previous question verification records or not.

### ShouldDeletePhotosFromCache

**Type:** Choice

**Description:** This state is to check the question type of previous question verification records, to determine if deleting the photo from cache is required.

### DeletePreviousPhotoFromCache

**Type:** Task

**Description:** This state is to delete the previous taken photo from persistence store.

**BRIC:** Viewless-BRIC

### DeletePreviousQuestionVerificationRecords

**Type:** Task

**Description:** This state is to delete the previous question verification records from the verifiedQuestion tables.

**BRIC:** Viewless-BRIC

### CreateVerifiedTargetRecord

**Type:** Pass

**Description:** This state is to create verified target record.

**Output:** Verified target record (`$.verifiedTargetRecord`).

### SaveVerifiedTargetRecord

**Type:** Task

**Description:** This state is to save one verified target record into database.

**BRIC:** Viewless-BRIC

### RetrievePhotoVerificationRecords

**Type:** Map

**Description:** This state is to extract list of IDs from media type questions.

**Output:** List of question IDs from media type questions.

### LaunchPostPhotoVerificationStateMachine

**Type:** Task

**Description:** This state is to launch Post Photo Capturing State Machine (`RabbitPostPhotoVerificationStateMachine`) to Review photo verification question.

**Output:** Post photo verification result (`$.postPhotoResult`).

**BRIC:** Child State Machine invocation

### DetermineReviewAllPhotosUserAction

**Type:** Choice

**Description:** This state is to check user action for Review All Photos screen.

### UpdateNextQuestionInfoOnBackPressedFromReviewAllPhotos

**Type:** Pass

**Description:** This state is to update next question information after back-pressed from Review All Photos screen.

**Output:** The updated next question info (`$.currentVerificationContext.nextQuestionInfo`).

### UpdatePhotoVerificationRecords

**Type:** Map

**Description:** This state is to resave the latest question's answer.

**Output:** Total question verification result (`$.totalResult`).

### GetRemainingTargets

**Type:** Pass

**Description:** This state is to remove the first target/item which has been verified in the list and get the remaining targets/items.

**Output:** The remaining targets/items (`$.remainingTargets`).

### GetRemainingPackages

**Type:** Pass

**Description:** This state is to remove the first package which has been verified in the list and get the remaining packages.

**Output:** The remaining packages (`$.packageQuestions`).

### RetrieveVerifiedQuestionsResult

**Type:** Task

**Description:** This state is to retrieve the verified questions' result from data store.

**Output:** The verified questions' result (`$.verifiedQuestionsResult`).

**BRIC:** Viewless-BRIC

### RetrieveVerifiedTargetsResult

**Type:** Task

**Description:** This state is to retrieve all the verified target results from data store.

**Output:** The verified targets' result (`$.verifiedTargetsResult`).

**BRIC:** Viewless-BRIC

### CreateQuestionVerificationTypeData

**Type:** Task

**Description:** This state is to create question verification type data to fill in `WorkflowConstructTypeDataMap`.

**Output:** The workflow result (`$.workflowResult`).

**BRIC:** Viewless-BRIC

### PassTargetVerificationStatusData

**Type:** Pass

**Description:** This state is to pass retrieved target verification status data.

**Output:** Target verification status data (`$.targetVerificationStatusData`).

### SpanTimeEnd_ItemVerificationWorkflow

**Type:** Pass

**Description:** Reached from `PassTargetVerificationStatusData` and `MarkItemVerificationWorkflowSpanFailed`. Computes the span duration from the SNTP start time.

### MarkItemVerificationWorkflowSpanFailed

**Type:** Pass

**Description:** Reached only from the `Catch` on `RetrieveVerifiedQuestionsResult` and `RetrieveVerifiedTargetsResult`. Sets `$.itemVerificationWorkflowSpan.success` to false. A driver marking an item wrong or skipped is a success.

### SpanEnd_ItemVerificationWorkflow

**Type:** Task (`rabbit:common:RecordSpanEndTask`)

**Description:** Ends the `ItemVerificationWorkflow` span (`user_completed_workflow`) with `success` from `$.itemVerificationWorkflowSpan.success` and `duration`. A failure goes to `SpanEndWithoutDuration_ItemVerificationWorkflow`.

### SpanEndWithoutDuration_ItemVerificationWorkflow

**Type:** Task (`rabbit:common:RecordSpanEndTask`)

**Description:** Fallback end with the same `success` and no duration. A failure is caught into `$.spanError` and does not change the flow.

### EndProcess

**Type:** Pass

**Description:** This state is to exit question verification workflow.

**Output:** Target & question verification result data (`$.workflowResult`, `$.targetVerificationStatusData`).
