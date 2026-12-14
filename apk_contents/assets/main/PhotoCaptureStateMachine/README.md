
# Photo Capture State Machine

Owner: DQ/Spyder
Onboarding Guide: https://w.amazon.com/bin/view/DTO/Team/TransporterXOnRoad/DQ/RPCOnboardingGuide/#HHowtoImplementPhotoCapture

---
The PhotoCaptureStateMachine manages the RPC (Reusable Photo Components) functionality. This state machine serves as the entry point for any application seeking to utilize RPC features. By launching the PhotoCaptureStateMachine with relevant parameters, applications can leverage the device camera to capture photos. Additionally, the state machine offers functionalities beyond basic capture, including image resizing, image review, retake options, the ability to opt-out of photo capture, and the generation of usage metrics.

-----

## Screenshots

| Take Photo Screen | Confirm Photo Screen | Output | Help Menu |
|-|-|-|-|
| ![](https://drive.corp.amazon.com/view/smnhasan@/Screenshots/Screenshot%202024-05-24%20at%202.12.45%E2%80%AFPM.png) | ![](https://drive.corp.amazon.com/view/smnhasan@/Screenshots/Screenshot%202024-05-24%20at%202.13.28%E2%80%AFPM.png) | ![](https://drive.corp.amazon.com/view/smnhasan@/Screenshots/Screenshot%202024-05-24%20at%202.13.42%E2%80%AFPM.png) |
![](https://drive.corp.amazon.com/view/smnhasan@/Screenshots/Screenshot%202024-05-28%20at%205.58.05%E2%80%AFPM.png) |

-----

## Usage

When adding a new `AssetCacheType`/`AssetCache+CacheType`, you need to make several modifications in RPC state machines and on Android, an RPC class.
1. PhotoCaptureStateMachine - add the new cache type to `CheckRpcCacheType` state.
2. ReusablePhotoUploadStateMachine - add the new cache type to `CheckRpcCacheType` state.
3. PhotoProcessor (Android) - there are 2 `when` statements. If you do not add to these statements, neither photo nor metadata will be saved. This change is not mandatory for compilation so you won't observe any issues until runtime.

If launching from another state machine, use Platform team's `StateMachineLaunchTask`. If launching from native code, use PhotoCaptureStateMachine launcher for taking a photo and ReusablePhotoUpload shim BRIC for uploading.

------

## Input 

* **takePhotoTitle**: *String* title of TakePhoto screen
* **confirmPhotoTitle**: *String* title of ConfirmPhoto screen
* **takePhotoSubtitle**: *String*  photo guidance message of TakePhoto screen
* **confirmPhotoSubtitle**:  *String?* subtitle of ConfirmPhoto screen
* **retakePhotoId**: *String?* retake photo id
* **retakePhotoMetadataId**: *String?* retake metadata id
* **stopId**:  *String*  used for metric
* **addressId**: *String*  used for saving photo data
* **imageType**: *TakePhotoImageType?*  

>     enum class TakePhotoImageType(val attributeValue: String) {
>          pod_unattended("PHOTO_ON_DELIVERY"),
>          pod_attended("PHOTO_ON_ATTENDED_DELIVERY")   
>     }

* **contractIds**: *List (String)*  list of transport request ids or contract ids, used in photo metadata
* **rpcWorkflowType**: *AssetCache+CacheType*/*AssetCacheType*
>     enum class AssetCacheType {
>         REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY
>     }

* **selectedReasonCode**:  *String?* used in photo metadata
* **programType**: *String* the `externalAccountId` in `TRClientMetadata`, used in photo metadata. Must not be null or blank. Use `SHIP_WITH_AMAZON` if any package is SWA.
* **placeId**: *String*  unit place id. used in photo metadata and metric
* **buildingPlaceId**: *String*  building place id. used in photo metadata and metric
* **scannableIds**: *List<String>* used in photo metadata
* **substopKeys**: *List<String>* used in metrics
* **reticleSize**: *TakePhotoReticleSize*  used for different reticle sizes

>      enum class TakePhotoReticleSize {
>            S,
>            M,
>            L,
>            XL
>      }

* **initialRetakeCount**:  *Int?*  number of times that the user has re-taken a photo of delivery
* **isPhotoReviewEnabled**:  *Boolean* is built in photo confirmation/review enabled?
* ~~**targetResizeWidth**: *Int* target width for photo resize~~ not in active use
* ~~**targetResizeHeight**:  *Int* target height for photo resize~~ not in active use
* **helpOptionGroup**: *String?* providing *CUSTOMER* will show *Text Customer* and *Call Customer* options.
* **emitBackPressResult**: *Boolean?* emits the back press result from Take Photo screen. The SM will emit BACK_PRESSED result
* **enableUnableToTakePhoto**: *Boolean?* controls visibility of "Unable to Take Photo" help menu option. Default: true (menu appears). Set to false to hide the option (e.g., for CUSTOMER_RETURN workflows).

### ML Photo Feedback (Instacheck) inputs

These inputs enable Bodhi ML-based photo feedback (e.g. "too dark", "too
blurry"). They mirror the flow used by POD and are combined with
`PhotoCaptureInstacheckCoordinatorStateMachine`, which loads the model
in parallel with capture.

* **isMLPhotoFeedbackEnabled**: *Boolean?* master switch for ML feedback.
  When `true`, the SM launches `InstacheckEgregiousImageProcessingStateMachine`
  after capture and, if the model returns photo feedback, launches
  `InstacheckEgregiousDeliveryUIStateMachine` instead of `ConfirmPhoto`.
* **activeMLModelLabels**: *Set<String>?* subset of model labels to act on (e.g.
  `["dark", "blurry"]`). Other labels are ignored.
* **overrideMLModelLabelThresholds**: *Map<String, Double>?* per-label confidence
  threshold overrides. Falls back to built-in defaults. If no default
  exists for a label and no override is supplied, the label becomes
  unactionable and no feedback will be shown for it.
* **mlModelPhotoFeedbackToMessagesMap**: *Map<String, {alertMessage,
  guidanceMessage}>?* per-label custom copy overrides keyed by
  `PhotoFeedback` enum name (e.g. `"DARK"`, `"BLURRY"`). Falls back to
  the default string resource tied to the `PhotoFeedback` enum value
  when no entry exists for a label.
* **shouldSkipDefaultMLModelSoftblockUI**: *Boolean?* when `true`, the
  default softblock UI (`InstacheckEgregiousDeliveryUIStateMachine`) is
  skipped even if a label trips. The client drives its own UX based on
  the raw confidences in the SM output. Default `false`.
* **transporterId**: *String?* used in Instacheck metrics and metadata.
* **orderId**: *String?* used by the Instacheck softblock help menu.
* **photoFeedbackOverrideOptions**: *List<{reasonCode, displayText}>?* forwarded to the Instacheck
  softblock UI. Each option carries a caller-defined `reasonCode` (emitted as the SM's
  `reasonCode` output when selected) and an already-localized `displayText` shown in the
  reason selection radio list (e.g. "Suggested location", "Safety issue"). When missing, null,
  or empty, the reason selection screen is skipped and tapping "Photo is correct" accepts the
  photo without recording an override reason code.
* **photoFeedbackOverrideQuestionText**: *String* already-localized question shown above the
  override-reason radio list (e.g. "Why is the delivery correct?"). Required when
  `photoFeedbackOverrideOptions` is non-empty.
* **photoFeedbackOverrideContinueButtonText**: *String* already-localized text for the primary
  button on the reason selection screen (e.g. "Continue delivery"). Required when
  `photoFeedbackOverrideOptions` is non-empty.

## Sample Json Input 

```
{
    "takePhotoTitle": "Photo",
    "confirmPhotoTitle": "Photo",
    "takePhotoSubtitle": "Step back and capture the package in the white frame",
    "confirmPhotoSubtitle": "Review the photo",
    "stopId": "testStopId",
    "addressId": "testAddressId",
    "imageType": "PHOTO_ON_DELIVERY",
    "contractIds": [
        "testContractId"
    ],
    "scannableIds": [
        "testScannableId"
    ],
    "substopKeys": [
        "testSubstopKey"
    ],
    "rpcWorkflowType": "REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY",
    "selectedReasonCode": "testReasonCode",
    "programType": "SPEC_AMZL",
    "placeId": "testPlaceId",
    "buildingPlaceId": "testBuildingPlaceId",
    "reticleSize": "M",
    "isPhotoReviewEnabled": true,
    "targetResizeWidth": 480,
    "targetResizeHeight": 640,
    "helpOptionGroup": "CUSTOMER",
    "emitBackPressResult": true
}
```
-----

## Output

* **photoStatus**  SUCCESS / SKIPPED / CANCELLED / BACK_PRESSED
* **photoId**  string? the key to use against AssetCache to retrieve the photo (when photoStatus is "SUCCESS")
* **photoMetadataId**  string? the key to use against AssetCache to retrieve the photo metadata  (when photoStatus is "SUCCESS")
* **retakeCount** Int retake count of photo (when photoStatus is "SUCCESS")
* **mlModelLabelConfidenceValues** *Map<String, Float>?* raw Bodhi label → confidence values. Only present when ML photo feedback was enabled and the model ran (i.e. `photoStatus` is "SUCCESS" and `egregiousImageResult.modelScores` was emitted by the BRIC).
* **photoFeedbackOverrideReasonCode** *String?* the `reasonCode` of the `PhotoFeedbackOverrideOption` the user selected on the softblock reason-selection screen. Sourced from `$.instacheckResult.reasonCode`, which is set only when the InstaCheck softblock UI ran and the user selected a reason; absent (and unreachable) on flows where the softblock was skipped. Use this to record *why* the user overrode the softblock for the captured photo.

-----
## Back Press Behavior:

1. If you are launching the **PhotoCaptureStateMachine** with **emitBackPressResult = false**, following is applicable for you:

> When the "Back" button is pressed on the "Take Photo" screen, you will experience
> the default platform back button behavior: which takes you to the previous UI state.
> But if you are launching the SM from a non-ui SM, you will see following exception: 
> "com.amazon.rabbit.asl.interpreter.StateMachineRedirectException: Redirect"

2. If you are launching the **PhotoCaptureStateMachine** with **emitBackPressResult = true**, following is applicable for you:

> When the "Back" button is pressed on the "Take Photo" screen, the
> "BACK_PRESSED" photoStatus is propagated as output instead of the default
> platform back button behavior.

3. If you are launching the **PhotoCaptureStateMachine** with **isPhotoReviewEnabled = true** and **emitBackPressResult = false**, following is applicable for you:

> When the "Back" button is pressed on the "Photo Review" screen, the
> "CANCELLED" photoStatus is propagated as output instead of the default
> platform back button behavior.

4. If you are launching the **PhotoCaptureStateMachine** with **isPhotoReviewEnabled = true** and **emitBackPressResult = true**, following is applicable for you:

> When the "Back" button is pressed on the "Photo Review" screen, the
> "BACK_PRESSED" photoStatus is propagated as output instead of the default
> platform back button behavior.

-----