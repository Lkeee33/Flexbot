# Call Support State Machine V2

Owner: Longhorn

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines. It currently supports sending a TCS/InitiateC2CAgent request. If the request is successful, the user will receive a call connecting them to support. If the app is unable to make the request, the app redirects the user to the phone dialer with the direct dial support number pre-populated. It is a dialog, and generally should be overlaid atop of the parent state machine, but that capability is not possible in state machines at this time. Note that this state machine does **not** currently support phone number verification or address selection for multi substop use cases.

V2: It decouples the state machine input from fulfillment bundle.

-----

## To Do

* Support multi substop use case: https://sim.amazon.com/issues/BULL-8050

-----

## Screenshots

Click to request call | Requesting call | Request failed
----|----|----
![Call support with packages](https://drive.corp.amazon.com/view/hokristi@/Images/CallSupportWithPackages.jpg) | ![Requesting call](https://drive.corp.amazon.com/view/hokristi@/Images/CallSupportWithPackagesRequesting.jpg) | ![Request to call failed](https://drive.corp.amazon.com/view/hokristi@/Images/CallSupportWithPackagesRequestFailed.jpg)

-----

## Input

```
address: AddressBundle
orderIds: List<OrderIdConstraint>
packages: List<Package>
```

-----

## Output

This state machine does not restart on resume.

```
n/a
```

-----

## Sample Aspect

The aspect parameters should generally match the CallSupportWithPackagesContract

```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "helpMenuCallSupportTitle",
      "Priority": 4.0,
      "RestartOnResume": false,
      "UseOwnNavigationStack": true,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitCallSupportStateMachineV2",
          "Parameters": {
             "addressId.$": "$.addressId",
             "directedId.$": "$.directedId",
             "orderId.$": "$.orderId",
             "scannableId.$": "Rabbit.Task('rabbit:common:JoinToStringTask', $.scannableIds)",
             "trId.$": "Rabbit.Task('rabbit:common:JoinToStringTask', $.trIds)",
             "isSecureDelivery": false
          }
        }
      ]
    }
  ]
}
```
