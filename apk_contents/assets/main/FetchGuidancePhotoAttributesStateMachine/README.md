# GuidancePhotoAttributes State Machine

The SM fetches the assetIds for GuidanceImages and maps it with the corresponding reason code which is later used to show guidance images in AutoReasonSelection View

-----

## Workflow Diagram
![State Machine Diagram](https://quip-amazon.com/dKFoAUigQVkK/GuidancePhotoAttributesStateMachine)

-----

## Sample Launch State

```json
"LaunchGuidancePhotoAttributesStateMachine": {
"Type": "Task",
"Comment": "Gather photo attributes for auto reason selection",
"Parameters": {
"stateMachineName": "GuidancePhotoAttributesStateMachine",
"stateMachineInput": {
"models.$": "$.models"
}
},
"ResultPath": "$.guidancePhotoAttributesResult",
"Resource": "rabbit:platform:StateMachineLaunchTask",
"Next": "GatherResult"
}
```
