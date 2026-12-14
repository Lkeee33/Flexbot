# Call Customer State Machine

Owner: Longhorn

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines if the retail customer is a person or business. It currently supports sending a TCS/InitiateC2CCustomer request. If the request is successful, the user will receive a call connecting them to the customer. If the app is unable to make the request, generally the app will post an error notification. It is a dialog, and generally should be overlaid atop of the parent state machine.

Note that this state machine is based on a hacky version of call customer BRIC. You will need to be on duty with a stop assigned to be able to use this state machine, even from the debug menu. In future iterations, the call to customer experience should be properly migrated.

-----

## Screenshots

Proper ones to be added. The debug menu is configured to show the state machine output upon state machine completion and the hacky BRIC immediately calls completion on the task handler, resulting in the state machine finishing despite the dialog still being visible to the user.

Customer has no number | Driver has no number
---|---
![Call customer hacky bric where address has no number](https://drive.corp.amazon.com/view/hokristi@/Images/CallCustomerNoCustomerNumber.jpg) | ![Call customer hacky bric where the driver has no number](https://drive.corp.amazon.com/view/hokristi@/Images/CallCustomerUpdateNumber.jpg)

-----

## Input

Please refer to somankit@ on this value. It does not appear to be used in the BRIC.

```
action: String
```

-----

## Output

This state machine does not restart on resume.  

```
n/a
```

-----

## Sample Aspect

The aspect parameters should match CallCustomerContract.

```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "helpMenuCallCustomerTitle",
      "Priority": 1.0,
      "RestartOnResume": false,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitCallCustomerStateMachine",
          "Parameters": {}
        }
      ]
    }
  ]
}
```
