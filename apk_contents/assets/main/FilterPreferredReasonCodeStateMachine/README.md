# Filter Preferred Reason Code State Machine 

The Filter Preferred Reason Code State Machine that is executed before the last one hundred yards staging.
Its responsability is to compile a map of auto selection reason codes per sub stop ID which are later injected
into the LHY flow in order to display recommended reason code selection. 

-----

## Workflow Diagram
![State Machine Diagram](https://quip-amazon.com/arPRAOXObKpc/Project-TellTale-TBARSM-Migration-HLDLLD#temp:C:eadf1e2927d9a6c433aaa4fee141)

-----

## Sample Launch State

```json
"LaunchFilterPreferredReasonCodeStateMachine": {
    "Type": "Task",
    "Comment": "FilterPreferredReasonCodeStateMachine",
    "Parameters": {
        "stateMachineName": "FilterPreferredReasonCodeStateMachine",
        "stateMachineInput": {
            "models.$": "$.models"
        }
    },
    "ResultPath": "$.filterPreferredReasonCodeResult", // <substopId, ReasonCodeOption>
    "Resource": "rabbit:platform:StateMachineLaunchTask",
    "Next": "LastHundredYardsStaging"
}
```
