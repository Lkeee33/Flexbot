# Polaroid Image Caching State Machine

The Polaroid Image Caching State Machine shows the background workflow of background downloading & caching Polaroid photos for later retrieval. At this time, the state machine:

- Top-level SM - The overall ImageCaching SM, this is what will be launched by other SM in the app
- Internal SM - The SM defined inside the ItemProcessor field of the Map state within the top-level SM, more details below

---

## Workflow Diagram

**DIAGRAM_TO_BE_UPDATED**
![Polaroid Image Caching State Machine Diagram](https://drive.corp.amazon.com/view/mengyshi@/Polaroid_SM/PolaroidImageCachingSM_diagram.png) 

The diagram above shows the high level overview of the SM. In short, the SM will be launched with the addressId and array of photo date to be downloaded. The first state is a Map state allowing for parallel downloading of multiple images. Once downloading of all images is complete, the SM will report metrics in the case of a failure before reaching the end state.

Within the Map state is an “internal” SM, shown in the large nested boxes in the image above. This SM describes the sequence of states visited when downloading a single image. 

- We retrieve the photo URL and report success metrics. In the case of failure, the TH will report an error using SM error reporting. This error will be caught and failure metrics will be recording
    - States: `GetPhotoURL`, `RecordURLRetrievalSuccessMetric` / `RecordURLRetrievalFailureMetric`
- Then, we download the photo, store to disk and report metrics
    - States: `DownloadPhoto`, `RecordDownloadSuccessMetric` / `RecordDownloadFailureMetric`
- Finally, we save the mapping between the disk location of the image and a key into the SM DB. This DB entry will be used to retrieve the platform specific path/key for a particular photo when we need to display/delete it in other SMs
    - States: `StorePhoto`

In the case of metric states, all failure metric states will go to `PhotoDownloadCompletionState` after reporting the metric. `PhotoDownloadCompletionState` is the end state of the internal SM. Success metric states will go to the next state in the sequence as described above.


---

## Top-level Input

- **stopId** is used for metrics and as part of identifier for cache photo key in DB
- **addressId** is used for metrics and as part of identifier for cache photo key in DB
- **transporterId:** is used for metrics
- **photoData:** an array containing pairs of `photoTag` and `photoId` to be downloaded and stored

```json
{
    "transporterId": "transporterId",
    "stopId": "stopId",
    "addressId": "addressId",
    "photoData": [
        {
            "photoTag": "photoTag1",
            "photoId": "photoId1"
        },
        {
            "photoTag": "photoTag2",
            "photoId": "photoId2"
        }
    ]
}
```

## Internal Input

- The input to each iteration of the Map state ProcessAllImages will look as follows. ProcessAllImages will pre-process the array of photoIds in the top-level input into individual addressId / photoId pairs. This pair will be passed as the initial input to the internal SM so it can download the single image. 

```json
{
    "transporterId": "transporterId",
    "stopId": "stopId",
    "addressId": "addressId",
    "photoTag": "photoTag",
    "photoId": "photoId"
}
```

---

## Output

N/A

---

## Sample Launch State

```json
"LaunchPolaroidImageCaching": {
  "Type": "Task",
  "Parameters": {
    "stateMachineName": "PolaroidImageCachingStateMachine",
    "stateMachineInput":
    {
      "stopId.$": "$.stopId",
      "addressId.$": "$.addressId",
      "transporterId.$": "$.transporterId",
      "photoData": "$.photoData"
    }
  },
  "ResultPath": null,
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Next": "SomeNextState"
}
```
