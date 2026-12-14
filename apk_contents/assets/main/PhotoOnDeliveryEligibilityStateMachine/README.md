# Photo On Delivery Eligibility State Machine

The Photo on Delivery Eligibility state machine encompasses all the logic to determine if the current delivery workflow is eligible to collect a POD.  This includes:
* Selected reason code supports POD for region
* Fulfillment includes POD workflow construct
* This is not a MultiLocationStop (Legacy GroupStop)
* There is a valid rear camera on the device
* The device has sufficient storage space to save a POD

There is no UI, it just runs through various eligibility checks and returns the result

-----

## Input
* **source:** the state machine that is launching PODEligibilityStateMachine (and PODStateMachine if eligible). Used to record metrics.
* **stopId:** the stop id of the stop for which POD may be taken. Used to record metrics.
* **addressId:** the address id that, ideally, is associated with the POD if one will be taken. Used to record metrics.
* **opsType:** (optional) the OpsType or business line for the order. E.g. AMZL, PRIME_NOW. Used to record metrics.
* **actionableFulfillmentBundles:** list of fulfillments that are not completed yet.  Used to determine if we have a Multi-location Delivery and record metrics
* **selectedReasonConfig:** Required to determine if selected reason code supports POD
* **isMultipleLocationDelivery:** used to determine if POD supported for multi location deliveries

```
source: String,
stopId: String,
addressId: String,
opsType: String?,
actionableFulfillmentBundles: List<FulfillmentBundle>,
selectedReasonConfig: ReasonCodeOption,
isMultipleLocationDelivery: Boolean
```

-----

## Output

```
{
  "isEligible": true/false // Workflow eligible for POD collection
}

-----

## Sample Launch State

```
"LaunchPODEligibilityStateMachine": {
  "Type": "Task",
  "Comment": "Launches State Machine to determine POD eligibility for this workflow",
  "Parameters": {
    "stateMachineName": "PhotoOnDeliveryEligibilityStateMachine",    
    "stateMachineInput": {
      "selectedReasonConfig.$": "$.reasonSelectionResult.selectedReasonCodeConfig",
      "actionableFulfillmentBundles.$": "$.models.actionableFulfillments",
      "isMultipleAddressDelivery.$": "$.multipleAddressResult.isMultipleLocation"
    }
  },
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "ResultPath": "$.podEligibilityResult",
  "Next": "IsWorkflowEligibleForPOD"
},
```
