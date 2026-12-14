# Mark Exception State Machine

Owner: Spyder

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines. Reason selection in this state machine only pertains to `STOP` and `SUBSTOP` operation levels and displays exception options that are part of `reasonToDisplayStringMap`. Any options that are not present in the map will be hidden and it is the responsibility of parent state-machine to ensure there is atleast one valid option to show. This state-machine also supports optional geofencing ExceptionOptions,
meaning that, if a `LOCKER_ISSUE` ExceptionOption on the fulfillment has `isGeofenced` as true, users will not be able to mark the fulfillments as `LOCKER_ISSUE` unless they are within the delivery geofence. Instead, users will fail the auxiliary state
machine and return to the previous screen in the parent state machine. Typically, a successful execuution of this state machine concludes the substop or stop as all fulfillments will be marked with the chosen reason code. This state machine includes a
`ReviewSummary` state, so be sure to include your desired child contract as part of the parameters.

-----

## Screenshots

Exception reason selection | Unsuccessful selection | Successful selection
----|----|----
![Exception reason selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonSelection.jpg) | ![Unsuccessful selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonUnsuccessfulSelection.jpg) | ![Successful selection](https://drive.corp.amazon.com/view/hokristi@/Images/MarkExceptionReasonUnsuccessfulSelection.jpg)

-----

## Input

**fulfillments** are not necessary to add to the child contract block. The state machine will replace any existing information in `$.childContract.fulfillments` with the list of **fulfillmentBundles** updated with the selected reason code.

* **stopType** is used to populate `EventAttributes.STOP_TYPE` on package complete metrics.
* **addressBundle** is used for metrics, call support, and address feedback.
* **geocode** is used to determine if the driver is outside the geofence for any exception options that are locked if outside the geofence.
* **fulfillmentBundles** is a list of FulfillmentBundles upon which the stop level exception is being operated.
* **reasonToDisplayStringMap** is a map of FulfillmentReason to its *localized* display string. These strings are used to populate the reason selection radio list. Note that, with this map, the parent is able to control which exception options of a fulfillment can be visible. The state machine will display a list of FulfillmentReasons that is a union of `OperationLevel.STOP`/`OperationLevel.SUBSTOP` ExceptionOptions on the fulfillments and are present in **reasonToDisplayStringMap**.
* **childContract** is on the path to deprecation. Instead, ReviewStandardSummary will be the default. In the mean time, passing in a child contract is still required.

```
stopType: String,
addressBundle: AddressBundle,
geocode: Geocode?,
fulfillmentBundles: List<FulfillmentBundle>,
reasonToDisplayStringMap: Map<FulfillmentReason, String>,
childContract: {
  type: String // must be a registered ReviewSummaryChildContract type
  // fields specific to the ReviewSummaryChildContract type
}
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
            "addressBundle.$": "$.models.substops[0].addressBundle",
            "geocode.$": "$.models.substops[0].substop.doorstepGeocode",
            "fulfillmentBundles.$": "$.models.fulfillments",
            "reasonToDisplayStringMap": {
              "LOCKER_ISSUE.$": "$.localizedStrings.selectReasonLockerIssue",
              "INACCESSIBLE.$": "$.localizedStrings.selectReasonAccessProblem"
            },
            "childContract": {
              "type": "ReviewLockerSummaryContract",
              "address.$": "$.models.substops[0].addressBundle.address",
              "lockerLabel.$": "$.strings.lockerLabel"
            }
          },
          "Output": "$.helpMenu"
        }
      ]
    }
  ]
}
```
