# Mark Exception State Machine

Owner: Spyder

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines. Reason selection in this state machine only pertains to `STOP` and `SUBSTOP` operation levels and displays exception options that are part of `reasonToDisplayStringMap`. Any options that are not present in the map will be hidden and it is the responsibility of parent state-machine to ensure there is atleast one valid option to show. This state-machine also supports optional geofencing ExceptionOptions,
meaning that, if a `LOCKER_ISSUE` ExceptionOption on the fulfillment has `isGeofenced` as true, users will not be able to mark the fulfillments as `LOCKER_ISSUE` unless they are within the delivery geofence. Instead, users will fail the auxiliary state
machine and return to the previous screen in the parent state machine. Typically, a successful execuution of this state machine concludes the substop or stop as all fulfillments will be marked with the chosen reason code. This state machine includes a
`ReviewSummary` state, so be sure to include your desired child contract as part of the parameters.

-----

## What's new in V3?

- V3 adds a new state for performing the Call Remote Checkout task. Call Remote Checkout exists currently for the ELocker feature, but the task has been written feature-agnostic to support other similar data syncing activities during the execution of this state machine.
- `workflowConstructs` has been added as an input parameter for the aforementioned new state

-----

## Dynamic Exception Option Evaluation

The state machine supports automatic override of exception options based on fulfillment context. Before displaying the reason selection screen, the state machine evaluates fulfillment bundles to determine if context-specific exception options should replace the default `reasonToDisplayStringMap`.

**Flow:**
1. **PrepareEvaluateExceptionOptionsInput** - Extracts fulfillment bundles for evaluation
2. **EvaluateExceptionOptions** - Calls `rabbit:common:EvaluateExceptionOptionsFromFulfillments` task
3. **ShouldOverwriteExceptionOptions** - Checks if evaluated options are present
4. **OverwriteExceptionOptions** - Replaces default options with evaluated options (if present)
5. Continues to **SelectExceptionReason** with appropriate option set

**When to Use:** This is useful for features requiring context-specific exception options (e.g., different exception codes per marketplace/transporter-type/etc.). The task evaluates fulfillments and returns a customized `reasonToDisplayStringMap` only when necessary—otherwise, the default options are used. **Note** Using this feature requires the FIPS-vended exception options to have the comprehensive list of possible reattemptable options in order to trigger re-attempt on SESM ingress (customizing reattemptable/non-reattemptable options is not supported through this framework in order to keep things simple).

---

## Screenshots

Exception reason selection | Unsuccessful selection | Successful selection
----|----|----
![Exception reason selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonSelection.jpg) | ![Unsuccessful selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonUnsuccessfulSelection.jpg) | ![Successful selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonUnsuccessfulSelection.jpg)

-----

## Input

* **stopType** is used to populate `EventAttributes.STOP_TYPE` on package complete metrics.
* **geocode** is used to determine if the driver is outside the geofence for any exception options that are locked if outside the geofence.
* **substopBundles:** is a list of SubstopBundles upon which the stop level exceptions are being operated.
* **reasonToDisplayStringMap** is a map of FulfillmentReason to its *localized* display string. These strings are used to populate the reason selection radio list. Note that, with this map, the parent is able to control which exception options of a fulfillment can be visible. The state machine will display a list of FulfillmentReasons that is a union of `OperationLevel.STOP`/`OperationLevel.SUBSTOP` ExceptionOptions on the fulfillments and are present in **reasonToDisplayStringMap**.
* **childContract** is on the path to deprecation. Instead, ReviewStandardSummary will be the default. In the mean time, passing in a child contract is still required.

```
stopType: String,
geocode: Geocode?,
substopBundles: List<SubstopBundle>,
reasonToDisplayStringMap: Map<FulfillmentReason, String>
```
-----

## Output

This state machine has two possible outcomes. If the user selects a geofenced reason code, just as the legacy version does, the user is redirected back to the screen they were on before selecting the help menu option. In the state machine
version, we fail instead. No error handling is required on your part; this is to bring the user back to the previous screen in the main state machine. Otherwise:

```
restartType: WRITE_FULFILLMENT_UPDATES  // use this value for your main state machine's Choice state
updatedFulfillments: Map<String, FulfillmentBundle>  // a map of fulfillment ids to fulfillments updated with the reason code
```

-----

## Sample Aspect
```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "helpMenuUnableToDeliverTitle",
      "Priority": 1.0,
      "RestartOnResume": true,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitMarkExceptionStateMachine",
          "Parameters": {
            "stopType.$": "$.checkCommingledState.state",
            "geocode.$": "$.models.substops[0].substop.doorstepGeocode",
            "substopBundles.$": "$.models.substops",
            "reasonToDisplayStringMap": {
              "LOCKER_ISSUE.$": "$.localizedStrings.selectReasonLockerIssue",
              "INACCESSIBLE.$": "$.localizedStrings.selectReasonAccessProblem"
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
