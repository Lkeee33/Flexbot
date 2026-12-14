# Text Customer State Machine

Owner: Longhorn

Help menu option commonly available throughout stop execution, including travel, last 100 yards, and fulfillment state machines if the retail customer is a person or business. Can support legacy text to customer by SMS or the new in app chat treatment if the weblab treatment is enabled.

Note that this state machine is based on a hacky version of text customer BRIC. You will need to be on duty with a stop assigned to be able to use this state machine, even from the debug menu. In future iterations, the text to customer experience should be properly migrated.

-----

## Screenshots

Proper ones to be added. The debug menu is configured to show the state machine output upon state machine completion and the hacky BRIC immediately calls completion on the task handler, resulting in the state machine finishing despite the dialog still being visible to the user.

Text customer | In app chat with customer
---|---
![Text customer hacky bric in legacy flow](https://drive.corp.amazon.com/view/hokristi@/Images/TextCustomerIACFalse.jpg) | ![Text customer hacky bric with in app chat enabled](https://drive.corp.amazon.com/view/hokristi@/Images/TextCustomerBRICIACTrue.jpg)

-----

## Input

Please refer to somankit@ or mixiao@ on the role of `action`. It does not appear to be used in the BRIC.

```
action: String,
useInAppChat: Boolean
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
      "TitleKey": "helpMenuTextCustomerTitle",
      "Priority": 1.0,
      "RestartOnResume": false,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitTextCustomerStateMachine",
          "Parameters": {
            "useInAppChat": true
          }
        }
      ]
    }
  ]
}
```
