# Return Packages State Machine

Owner: Spyder

-----
## ⚠️This state machine has not been updated for integration
-----

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines. Reason selection in this state
machine only pertains to `FULFILLMENT` operation levels (also known as package level exceptions). As such, this state machine also includes package selection. Only exception options that are part of `reasonToDisplayStringMap` will be shown and any options that are not present in the map will be hidden. It is the responsibility of parent state machine to ensure there is at least one valid option to show.

The state machine no longer operates the same as the existing legacy workflow does today (see below chart for legacy flow). Instead, package selection will always be shown even if there is only one package. This means there is no longer any confirmation screen and thus no child contract is used in this workflow.

![Current legacy Return Items workflow](https://drive.corp.amazon.com/view/hokristi@/Images/CurrentReturnItems.png)

-----

## What's new in V3?

- V3 adds a new state for performing the Call Remote Checkout task. Call Remote Checkout exists currently for the ELocker feature, but the task has been written feature-agnostic to support other similar data syncing activities during the execution of this state machine.
- `workflowConstructs` has been added as an input parameter for the aforementioned new state

-----

## Screenshots

Return reason selection | Package selection | Partial package selection | All packages selected
----|----|----|----
![Return reason selection](https://drive.corp.amazon.com/view/hokristi@/Images/SelectReconcileReason.png) | ![Package selection](https://drive.corp.amazon.com/view/hokristi@/Images/ReturnPackages.png) | ![Partial package selection](https://drive.corp.amazon.com/view/hokristi@/Images/ReturnPackageSome.png) | ![All packages selected](https://drive.corp.amazon.com/view/hokristi@/Images/ReturnPackageAll.png)

Note: there aren't up to date screenshots of partial and all packages selected. The subtitle should mention the selected reason code as in "Package selection."

-----

## Input

* **stopType** is used to populate `EventAttributes.STOP_TYPE` on package complete metrics.
* **substopBundles:** is a list of SubstopBundles upon which the package level exceptions are being operated. Also used to populate customer name on display strings, e.g. "Michael Scott no longer wants a package." If not provided, this reason code will default to "Customer(s) no longer wants a package."
* **reasonToDisplayStringMap** is a map of FulfillmentReason to its *localized* display string. These strings are used to populate the reason selection radio list. Note that, with this map, the parent is able to control which exception options of a fulfillment can be visible. The state machine will display a list of FulfillmentReasons that is a union of `OperationLevel.FULFILLMENT` ExceptionOptions on the fulfillments and are present in **reasonToDisplayStringMap**.

```
stopType: String,
substopBundles: List<SubstopBundle>,
reasonToDisplayStringMap: Map<FulfillmentReason, String>
```
-----

## Output

```
{
  "restartType": "PACKAGE_UPDATE", // use this value for your main state machine's Choice state
  "updatedFulfillments": {
    "fulfillment-id-1": {
      "completionStatus": "FAILED",
      "data": "",
      "id": "ac5ca9b9-3eb3-48d2-9901-0b8b66e5a3f6",
      "reason": "DAMAGED",
      "referenceId": "fulfillment-id-1",
      "status": "COMPLETED",
      "timestamp": "2021-06-15T23:28:44.470-05:00",
      "transporterLocation": {
        "accuracy": 1,
        "altitude": 65,
        "latitude": 32.91900852930143,
        "longitude": -96.90230917185544,
        "provider": "gps",
        "time": "2021-06-15T23:28:44.469-05:00"
      },
      "type": "LOCKER_DELIVERY"
    }
  }
}
```

## Sample Aspect
```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "helpMenuReturnPackagesTitle",
      "CaptionKey": "helpMenuReturnPackagesLockerCaption",
      "Priority": 3.0,
      "RestartOnResume": true,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitReturnPackagesStateMachine",
          "Parameters": {
            "stopType": "DELIVERY",
            "substopBundles.$": "$.models.substops",
            "reasonToDisplayStringMap": {
              "MISSING.$": "$.localizedStrings.returnItemsMissingTitle",
              "DAMAGED.$": "$.localizedStrings.returnItemsDamagedTitle"
            },
            "workflowConstructs.$": "$.models.workflowConstructs"
          },
          "Output": "$.helpMenu"
        }
      ]
    }
  ]
}
```
