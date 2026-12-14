# Propagate Value State Machine

Owner: None

At this time, help menu aspects are only capable of launching other state machines. This means you would have to write a new state machine even if you only wanted to pass some JSON back to your main state machine with `restartOnResume` as `true`. That is the express purpose of the Propagate Value state machine, to spit back to the main state machine what you have passed to it in the `Parameters` block.

Be sure to have `restartOnResume` as `true`, otherwise this state machine is useless.

-----

## Input

Any JSON block you pass to it, for example:

```
"Parameters": {
  "food": "tonkotsu ramen",
  "drink": "cheese foam jasmine tea"
}
```

-----

## Output

The output is the exact JSON block you passed to it. With the above example, the output is:

```
{
  "food": "tonkotsu ramen",
  "drink": "cheese foam jasmine tea"
}
```

-----

## Sample Aspect

```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "helpMenuOrderFoodTitle",
      "Priority": 1.0,
      "RestartOnResume": true,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitPropagateValueStateMachine",
          "Parameters": {
            "food": "tonkotsu ramen",
            "drink": "cheese foam jasmine tea"
          },
          "OutputPath": "$.helpMenu"
        }
      ]
    }
  ]
}
```
