# RabbitPostPhotoVerificationStateMachine

___

This state machine manages the process of extracting, reviewing, and potentially retaking photos for a given task. It
interacts with various tasks to ensure that each photo is correctly captured and confirmed according to the workflow
requirements.

___

## Workflow Diagram
![State Machine Diagram](https://drive-render.corp.amazon.com/view/rabbitowl/OBD/RabbitPostPhotoVerificationStateMachine_Dec_06_2024.png)

___

## States in the State Machine

### GetLocalizeStrings

**Type:** Task

**Description:** This state is to get translated strings from the resource keys.

**BRIC:** Viewless-BRIC

### GetMLPhotoFeedbackWeblabTreatment

**Type:** Pass

**Description:** Read the `PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK` weblab treatment, which gates Bodhi (Instacheck) dark/blurry photo feedback for all callers of this state machine (OBD and C-Returns).

### ExtractPhotoIds

**Type:** Pass

**Description:** This state extracts the photo IDs from the rpcPhotosData array, specifically targeting the primaryResult field within the verificationResult. The extracted IDs are stored in the capturedPhotoIds variable which is later used in Review All Photos BRIC.

**Output:** List of captured photo IDs.

### CheckCapturedPhotoIds

**Type:** Choice

**Description:** This state checks if the capturedPhotoIds array exists at-least with one value. The state machine transitions to Next State. Otherwise, it Exits.

### ReviewAllPhotos

**Type:** Task

**Description:** Review all the captured photos to ensure they meet the required criteria.

**BRIC:** View-BRIC

![ReviewAllPhotos](https://drive-render.corp.amazon.com/view/sujeeiku@/PhotoCaptureSM/ReviewAllPhotos.png)

### DeterminePhotoReviewingResult

**Type:** Choice

**Description:** This state evaluates the action recommended by the reviewResult. Determine the next step after reviewing photos, such as continuing, retaking, or showing a photo.

### ReviewOnePhoto

**Type:** Task

**Description:** This state asks the transporter whether to use the current photo or retake it. The selected photo's ID and metadata are used to trigger the state.
It decides if it meets the criteria or needs to be retaken. This calls `rabbit:reusablephotocomponent:ConfirmPhotoTask` behind the scene.

**BRIC:** View-BRIC

[Further Information](https://code.amazon.com/packages/RabbitReusablePhotoComponent-Kotlin/trees/mainline/--/src/main/kotlin/com/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto)

### FindQuestionId

**Type:** Pass

**Description:** This state retrieves the questionId for the photo that needs to be retaken by filtering rpcPhotosData based on the primaryResult that matches the photoId in reviewResult.
This is trigger before whenever review-one photo or retake one photo is called.

### HandlePhotoAction

**Type:** Choice

**Description:** Decides the next step based on the action from `reviewResult.action`. It either proceeds to `RetakePhoto` if a retake is required or to `ShowPhoto` if the photo needs to be displayed.

### CheckPhotoConfirmed

**Type:** Choice

**Description:** Check the status of the RPC result for photo confirmation to decide the next action.

### BuildRetakePhotoInput

**Type:** Pass

**Description:** Build the photo capture input for the identified questionId once, at `$.retakePhotoInput`, so both retake launch states share it.

### IsMLPhotoFeedbackEnabled

**Type:** Choice

**Description:** On `T1`, retake via `RetakePhotoWithInstacheck`; otherwise via `RetakePhoto`.

### RetakePhoto

**Type:** Task

**Description:** This state initiates the process to retake the photo based on the identified questionId. It launches a new instance of the `PhotoCaptureStateMachine` to handle the photo capture.

**BRIC:** ViewLess-BRIC

### RetakePhotoWithInstacheck

**Type:** Task

**Description:** Same as `RetakePhoto`, but launches `PhotoCaptureInstacheckCoordinatorStateMachine`, which preloads the Bodhi model in parallel with the camera UI, turns on `isMLPhotoFeedbackEnabled`, and forwards its whole input to `PhotoCaptureStateMachine`. Reached only when the `PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK` weblab is enabled.

**BRIC:** ViewLess-BRIC

### RemapResult

**Type:** Pass

**Description:** This state reformats the output of the retaken photo task to match the input format expected by the system. It updates the rpcPhotosData array with the new verification result.

### InitializeRemainingRPCPhotosToUpload

**Type:** Pass

**Description:** This state is to initialize pending RPC(the Reusable Photo Component) photos data for photo uploading.

### HasMoreRPCPhotosToUpload

**Type:** Choice

**Description:** This state is to check if there are any more RPC photos which need to be uploaded.

### InitializeRPCPhotoUploadInput

**Type:** Pass

**Description:** This state is to initialize ReusablePhotoUploadStateMachine input.

### LaunchReusablePhotoUploadStateMachine

**Type:** Task

**Description:** This state is to Launch `ReusablePhotoUploadStateMachine` to upload photos to SPUS (SecurePhotoUploadService) using SPRS (SecurePhotoRetrievalService).

### GetRemainingRPCPhotosToUpload

**Type:** Pass

**Description:** This state is to remove the first RPC photo data which has been uploaded and get the remaining photos.

### ExitOnBackPressed

**Type:** Pass

**Description:** End the state machine with BACK_PRESSED user action when back button is clicked.

### ExitStateMachine

**Type:** Pass

**Description:** This is the terminal state of the state machine. It outputs the final rpcPhotosData array and marks the state machine as finished.

___

### Input

The State Machine input is related to a delivery or verification process. Below are the key components and their descriptions:

- **addressId** `String`: A unique identifier for the delivery address.

- **contractIds** `List<String>`: An array meant to hold contract identifiers related to the delivery.

- **orderId** `List or String`: An array or string for order identifiers, which may be empty or used to track orders.

- **placeId** `String`: Represents the place or location identifier.

- **programType** `TakePhotoProgramType`: An enum value set to "SPEC_AMZL," representing a specific program or service. [Enum Documentation](https://code.amazon.com/packages/RabbitReusablePhotoComponent-Kotlin/blobs/mainline/--/src/main/kotlin/com/amazon/rabbit/android/reusablephotocomponent/capturephoto/takephoto/TakePhotoTaskHandlerContract.kt).

- **questions** `List<Object>`: An array containing question objects with all information related to question properties.

- **scannableIds** `List<String>`: An array containing scannable identifiers.

- **stopId** `String`: A unique identifier for a stop.

- **substopKeys** `List<String>`: An array with keys or identifiers for substops.

- **transporterId** `String`: A string that may hold a transporter identifier, or `null` if not applicable.

```json
{
  "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
  "contractIds": ["testContractId"],
  "orderId": ["orderId"],
  "placeId": "placeId",
  "programType": "SPEC_AMZL",
  "questions": [{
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
  }],
  "rpcPhotosData": [{
    "id": "itemId-1-question-id-3",
    "stopId": "activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37",
    "targetId": "itemId-1",
    "questionId": "question-id-3",
    "verificationResult": {
      "associatedResults": {
        "PHOTO_ID": "0b167819-f44e-41df-9389-9d4ff770a0c2",
        "PHOTO_META_DATA_ID": "m-0b167819-f44e-41df-9389-9d4ff770a0c2",
        "IMAGE_TYPE": "PHOTO_ON_ATTENDED_DELIVERY",
        "CLIENT_UUID": "1ebf993e-e97b-433b-98ad-dc3e55a5ac9e"
      },
      "primaryResult": "SUCCESS",
      "status": "SUCCESS"
    }
  }],
  "scannableIds": ["testScannableId"],
  "stopId": "activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37",
  "substopKeys": ["activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37-group-60c8a44e-fa90-5907-9a8f-06cbb226e6e1-DELIVER"],
  "transporterId": "testTransporterId",
  "workflowType": "OPEN_BOX_DELIVERY",
  "rpcWorkflowType": "REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY",
  "enableUnableToTakePhoto": "true"
}
```
___

### Output

The output of the state machine is kept in the same format as the `rpcPhotosData` for consistency.

```json
[{
  "id": "itemId-1-question-id-3",
  "stopId": "activity-2ec8a44f-60cf-c917-3fb3-649819b2ab37",
  "targetId": "itemId-1",
  "questionId": "question-id-3",
  "verificationResult": {
    "associatedResults": {
      "PHOTO_ID": "0b167819-f44e-41df-9389-9d4ff770a0c2",
      "PHOTO_META_DATA_ID": "m-0b167819-f44e-41df-9389-9d4ff770a0c2",
      "IMAGE_TYPE": "PHOTO_ON_ATTENDED_DELIVERY",
      "CLIENT_UUID": "1ebf993e-e97b-433b-98ad-dc3e55a5ac9e"
    },
    "primaryResult": "SUCCESS",
    "status": "SUCCESS"
  }
}]
```

___
