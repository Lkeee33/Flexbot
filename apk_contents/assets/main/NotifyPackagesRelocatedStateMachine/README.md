# Notify Packages Relocated State Machine

If packages can be redirected/diverted to a less preferential delivery location, we inform the driver which of their delivery packages they are expected to deliver in the secondary location by way of a full screen modal. This state machine handles deciding which packages are eligible to go to the secondary location and displays the modal using feature-agnostic language.

-----

## Future Changes

Currently this state machine shows the packages relocated modal with an assumption the itinerary has a divert stop. In the future, we should also consider implementing a mechanism to verify there is a fulfillment or transport request based activity in the itinerary that has a dependency on the current stop's fulfillment failing. In other words, we should ensure there is actually a divert stop in the itinerary as a condition to render the packages relocated modal.

-----

## Screenshots

Note: there is no toolbar in the final product, we don't have screenshots capturing it at this time.

Light mode | Dark mode
---|---
![The full screen modal informing the driver which packages are going to another stop](https://drive.corp.amazon.com/view/hokristi@/Images/NotifyPackagesRelocatedList.png) | ![The full screen modal informing the driver which packages are going to another stop in dark mode](https://drive.corp.amazon.com/view/hokristi@/Images/NotifyPackagesRelocatedListDark.png)
-----

## Input

* **fulfillments** a list of Fulfillment, *not* FulfillmentBundle, but used to create FulfillmentBundles. The Fulfillment should have already been updated with the applicable reason code and status.
* **packages** a list of Package, *not* PackageBundle, used to create FulfillmentBundles. Needed for access to **scannableId**.
* **workflowConstructs** as list of WorkflowConstruct, to check if a Fulfillment has a `DIVERTABLE` WorkflowConstruct.

```
fulfillments: List<Fulfillment>,
packages: List<Package>,
workflowConstructs: List<WorkflowConstruct>
```
-----

## Output

This state machine has no output. Please set your `ResultPath` to a garbage path you won't be referencing.

-----

## Sample Launch State
```
"LaunchNotifyPackagesRelocated": {
  "Comment": "Launch state machine to show redirect dialog, if needed",
  "Type": "Task",
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Parameters": {
    "stateMachineName": "NotifyPackagesRelocatedStateMachine",
    "stateMachineInput": {
      "fulfillments.$": "$.models.fulfillments",
      "packages.$": "$.models.packages",
      "workflowConstructs.$": "$.models.workflowConstructs"
    }
  },
  "ResultPath": "$.garbage",
  "Next": "ExitStateMachine"
}
```
