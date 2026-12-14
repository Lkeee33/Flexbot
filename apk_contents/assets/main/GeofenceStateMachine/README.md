# Geofence State Machine

Geofence creates frictions to driver while his/her distance from the delivery address exceeds certain threshold. Every delivery address has a geocode(latitude/longitude) associated with it. Rabbit maps geofence which is an area centered around the delivery address planned geocode to denote the correct delivery location. Geofence is used to guide and restrict drivers to the right delivery location. 

This geofence circle is drawn with a radius determined using the combination of “geofence tolerance” vended as part of address geocode object from fulfillment models. Based on different treatments available and the distance of driver to the planned geocode, app will either softblock or hardblock the user from delivery workflow.

Below sections showcase some demo gifs of existing functionalities of Geofence SM and the input/output of it. 

-----

## Workflow Diagram

| State Machine Diagram | Geofence Shown Demo on iOS | Geofence Correction Demo on Android |
|-|-|-|
| ![](https://drive.corp.amazon.com/view/mengyshi@/geofence/Geofence_SM_final_ver_2.png) | ![](https://drive.corp.amazon.com/view/mengyshi@/geofence/geofence_sm_ultimate.gif) | ![](https://drive.corp.amazon.com/view/mengyshi@/geofence/android_geofence_correction.gif) |


-----

## Input

* State machine’s input: 
    * **stopBundle**: Stop Bundle from fulfillment models. 
    * **title**: Localized string of header title needed to be displayed in Geofence screen.
    * **stopId**: stop id for current delivery. 
    * **addressId**: address id for current delivery. Used in metric logging.
    * **actionSource**: source that launches Geofence SM. Used in metric logging. Examples: "DELIVERY_ON_REASON_SELECTION", "DELIVERY_ON_SWIPE_TO_FINISH" etc.
    * **selectedReasonCode**: selected reason code from reason code selection workflow. 
    * **workflowType**: workflow type of source that launches Geofence SM. Examples: "DELIVERY", "RETURN_UTD" etc.
    * **geofenceFeatureFlags**: Contains all Geofence feature flag values, current feature flags on [iOS](https://code.amazon.com/packages/RabbitStandardDeliveries-Swift/blobs/4fa771d226f7a8765e3d883463557baa10d014bd/--/Sources/StandardDeliveries/FeatureGates/GetFeatureFlagsTaskHandler.swift#L22) and [Android](https://code.amazon.com/packages/RabbitAndroidStandardDelivery/blobs/7a33c34f132fb2602405cb4b0fbf09e0e359b966/--/src/main/kotlin/com/amazon/rabbit/android/delivery/getfeatureflags/GetFeatureFlagsInteractor.kt#L97).   
    * **staticSoftblockNeighborRadius**: SreCon-vended Geofence Softblock radius for Neighbor reason code
    * **staticSoftblockRadius**: SreCon-vended Geofence Softblock radius
    

    ```
    stopBundle: StopBundle
    title: String
    stopId: String
    addressId: String
    actionSource: String
    selectedReasonCode: String?
    workflowType: String
    geofenceFeatureFlags: [String: Bool]
    staticSoftblockNeighborRadius: Double
    staticSoftblockRadius: Double
    ```

    * Help Options input: 

    * **address**: used by Call Support task
    * **orderIds**: used by Call Support task
    * **packages**: used by Call Support task
    * **isDomainDebuggable**: used to determine if current build is dev build to enable "debug override" option in help menu


    ```
    address: AddressBundle
    orderIds: [WorkflowConstruct]
    packages: [Package]
    isDomainDebuggable: Bool
    ```



-----

## Output

* State machine’s output:
    * geofenceResult.result
        - SUCCESS: Geofence is successfully displayed and bypassed (either by user moving inside Geofence circle or by overriding)
        - SUCCESS_GEOFENCE_ALREADY_BYPASSED: Geofence is never shown and bypassed directly (e.g. Geofence disabled)


-----

## Sample Launch State

```
"InitializeGeofenceInput": {
    "Type": "Pass",
    "Comment": "Initialize Geofence SM input",
    "Parameters": {
        "stopBundle.$": "$.primaryStop",
        "title.$": "$.strings.deliveryTitle",
        "stopId.$": "$.primaryStop.stop.id",
        "addressId.$": "$.primaryStop.stop.addressId",
        "actionSource.$": "$.geofenceContext",
        "selectedReasonCode.$": "$.reasonSelectionResult.selectedReasonCodeKey",
        "workflowType": "DELIVERY",
        "geofenceFeatureFlags.$": "$.featureFlags.geofenceFeatureFlags",
        "staticSoftblockNeighborRadius.$": "Rabbit.Task('rabbit:common:GetSReConValueAsDoubleTask', States.StringToJson('{\"srecon\":\"DELIVERY_NEIGHBOR_GEOFENCE_RADIUS\"}'))",
        "staticSoftblockRadius.$": "Rabbit.Task('rabbit:common:GetSReConValueAsDoubleTask', States.StringToJson('{\"srecon\":\"DELIVERY_GEOFENCE_RADIUS\"}'))",
        "address.$": "$.primaryStop.addressBundle",
        "orderIds.$": "$.models.fulfillments[*].constraints[?(@.type == 'ORDER_ID')].data",
        "packages.$": "$.models.fulfillments[*].packageBundle.package",
        "isDomainDebuggable.$": "$.isDomainDebuggable"
    },
    "ResultPath": "$.geofenceInput",
    "Next": "LaunchGeofenceStateMachine"
},
"LaunchGeofenceStateMachine": {
    "Type": "Task",
    "Comment": "Geofence branch",
    "Parameters": {
        "stateMachineName": "GeofenceStateMachine",
        "stateMachineInput.$": "$.geofenceInput"
    },
    "ResultPath": "$.geofenceResult",
    "Resource": "rabbit:platform:StateMachineLaunchTask",
    "Next": "EvaluateGeofenceResult"
}
```
