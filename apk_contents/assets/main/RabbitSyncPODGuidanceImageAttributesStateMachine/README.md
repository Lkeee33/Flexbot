# Rabbit Sync POD Guidance Image Attributes State Machine 

The Rabbit Sync POD Guidance Image Attributes State Machine is responsible for initiating the sync for the POD guidance image attributes. It launches Asset Cache Populator SM to perform POD guidance image caching for upcoming deliveries and deletes photos for completed deliveries. 

-----

## Workflow Diagram
![State Machine Diagram]()

-----

## Sample Launch State

```json
"LaunchRabbitSyncPODGuidanceImageAttributesStateMachine": {
    "Type": "Task",
    "Comment": "RabbitSyncPODGuidanceImageAttributesStateMachine",
    "Parameters": {
        "stateMachineName": "RabbitSyncPODGuidanceImageAttributesStateMachine",
        "stateMachineInput": {
            "models.$": "$.models" // flat itinerary models
        }
    },
    "ResultPath": null,
    "Resource": "rabbit:platform:StateMachineLaunchTask",
    "Next": "SomeState"
}
```
