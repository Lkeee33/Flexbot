# Instacheck Egregious Delivery UI State Machine

The Instacheck Egregious Delivery UI State Machine governs the UI workflow for Egregious Delivery SoftBlock and Reason Selection. It is launched when the Bodhi ML model returns photo feedback for a captured image (e.g. `TOO_DARK`, `TOO_BLURRY`). At this time, the state machine:

* Presents the Egregious Delivery softblock with the Bodhi feedback
* Lets the user retake the photo or override the softblock
* If overriding and reason keys are supplied, presents the override-reason selection screen

-----

## Workflow Diagram
![Instacheck State Machine Diagram](https://drive.corp.amazon.com/view/nalsen@/testing/SM/Instacheck-StateMachine-Diagram.png)

## Screenshots

Egregious Delivery SoftBlock | Instacheck Override SoftBlock Reason Selection
----|----
![Egregious Delivery SoftBlock](https://drive.corp.amazon.com/view/nalsen@/testing/SM/EgregiousSoftBlock.png) | ![Instacheck Reason Selection](https://drive.corp.amazon.com/view/nalsen@/testing/SM/InstacheckReasonSelection.png)

-----

## Input

* **photoId**: *String* identifier for the captured photo. Used to load the photo from the cache for display in the softblock screen.
* **cacheType**: *AssetCacheType* the [`AssetCache`](https://code.amazon.com/packages/RabbitAndroidCommon/blobs/mainline/--/src/main/kotlin/com/amazon/rabbit/android/util/cache/AssetCache.kt) the photo is stored in. POD passes `PHOTO_ON_DELIVERY`; RPC callers pass the RPC cache type (e.g. `REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY`).
* **egregiousImageResult**: *Object* the full result object from `InstacheckEgregiousImageProcessingStateMachine`. The SM reads:
  * `egregiousImageResult.photoFeedback`: *String* — the `PhotoFeedback` enum name (e.g. `DARK`, `BLURRY`) that drives which copy is shown on the softblock screen.
  * `egregiousImageResult.modelType`: *String* — used as the `ACTIVITY_TYPE` attribute on the user-interaction metrics.
  * `egregiousImageResult.modelResultData` and `egregiousImageResult.modelScores`: forwarded into the SM output for the parent SM to attach to upload metadata.
* **mlModelPhotoFeedbackToMessagesMap**: *Map<String, {alertMessage, guidanceMessage}>?* per-label custom copy keyed by `PhotoFeedback` enum name (e.g. `"DARK"`, `"BLURRY"`). Falls back to the default string resource tied to the `PhotoFeedback` enum value when no entry exists for a label.
* **reportIssueOptions**: *List<{reasonCode, displayText}>?* override-reason options shown after the user taps "Photo is correct". Each option has a caller-defined `reasonCode` (emitted as the SM's `reasonCode` output when selected) and an already-localized `displayText` shown in the radio list. When missing, null, or empty, the reason selection screen is skipped and the SM emits `USE_PHOTO` without a `reasonCode`.
* **questionText**: *String* already-localized question shown above the override-reason radio list (e.g. "Why is the delivery correct?"). Required when `reportIssueOptions` is non-empty.
* **continueButtonText**: *String* already-localized text for the primary button on the reason selection screen (e.g. "Continue delivery"). Required when `reportIssueOptions` is non-empty.
* **workflowType**: *String* tag used as the `WORKFLOW_TYPE` attribute on user-interaction metrics. Currently always `INSTACHECK_FEATURE_TYPE`.
* **stopId**, **addressId**, **scannableIds**: forwarded onto user-interaction metrics (`STOP_ID`, `ADDRESS_ID`, and `SCANNABLE_ID` joined to a string).
* **source**: *String?* the workflow that launched this softblock UI. POD callers pass `"PHOTO_ON_DELIVERY"`. RPC callers pass the specific `rpcWorkflowType` (e.g. `REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY`, `REUSABLE_PHOTO_COMPONENT_PHOTO_ON_NON_DELIVERY`). Tagged onto the user-interaction metrics via the `ACTION_SOURCE` attribute so dashboards can break down softblock choice (retake vs override) by source.

-----

## Output

Retry photo capture:

```json
{
  "action": "RETAKE_PHOTO"
}
```

Override the softblock (always emits `modelResultData`, `modelVersion`, `modelScores`; `reasonCode` only when reason selection ran):

```json
{
  "action": "USE_PHOTO",
  "reasonCode": "<reason-code-from-selection>",
  "modelResultData": "<egregiousImageResult.modelResultData>",
  "modelVersion": "<egregiousImageResult.modelResultData.modelVersion>",
  "modelScores": "<egregiousImageResult.modelScores>"
}
```

`reasonCode` is omitted when `reportIssueOptions` is missing, null, or empty (the reason selection screen is skipped).

-----

## Sample Launch State

```json
"LaunchInstacheckEgregiousDeliveryUI": {
  "Type": "Task",
  "Parameters": {
    "stateMachineName": "InstacheckEgregiousDeliveryUIStateMachine",
    "stateMachineInput": {
      "photoId.$": "$.photoId",
      "cacheType.$": "$.cacheType",
      "egregiousImageResult.$": "$.egregiousImageResult",
      "mlModelPhotoFeedbackToMessagesMap.$": "$.mlModelPhotoFeedbackToMessagesMap",
      "reportIssueOptions.$": "$.reportIssueOptions",
      "questionText.$": "$.questionText",
      "continueButtonText.$": "$.continueButtonText",
      "workflowType": "INSTACHECK_FEATURE_TYPE",
      "stopId.$": "$.stopId",
      "addressId.$": "$.addressId",
      "scannableIds.$": "$.scannableIds"
    }
  },
  "ResultPath": "$.instacheckSoftBlockResult",
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Next": "SomeNextState"
}
```
