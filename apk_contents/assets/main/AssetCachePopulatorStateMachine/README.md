# Asset Cache Populator State Machine 

The Asset Cache Populator State Machine is responsible for managing the lifecycle of different kinds of assets, e.g. Proof Of Delivery (click and upload pictures), Polaroid (pictures of past successful deliveries), Instacheck (machine learning model based verification of accurate Photo On Delivery aka POD) etc.

-----

## Workflow Diagram
![State Machine Diagram](https://drive.corp.amazon.com/view/mengyshi@/Lockstep/Asset_cache_SM.png)

-----

## Sample Launch State

```json
"LaunchAssetCachePopulatorStateMachine": {
    "Type": "Task",
    "Comment": "AssetCachePopulatorStateMachine",
    "Parameters": {
        "stateMachineName": "AssetCachePopulatorStateMachine",
        "stateMachineInput": {
            "assetType.$": "$.assetType", // GUIDANCE_IMAGE, POD_VECTOR, POLAROID_IMAGE, etc.
            "assetsRequired.$": "$.assetsRequired" // list of assets(definition: https://code.amazon.com/packages/RabbitAssetStore-Swift/blobs/a9c746df4f2b2651a9333f75cce5cd2ca5968d3d/--/Sources/RabbitAssetStore/AssetCachePopulator/Models/AssetCacheModels.swift#L11)
        }
    },
    "ResultPath": null, // downloaded assets are recorded in DB
    "Resource": "rabbit:platform:StateMachineLaunchTask",
    "Next": "SomeState"
}
```
