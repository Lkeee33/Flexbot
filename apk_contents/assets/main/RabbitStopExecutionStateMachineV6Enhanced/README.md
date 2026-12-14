### RabbitStopExecutionStateMachineV6Enhanced
This state machine version branches off RabbitStopExecutionStateMachineV6 and contains optimizations to reduce latency while filtering large volume of JsonObjects. The optimization is achieved by replacing JsonPath opeartions with a `FilterFlatModelObjectsIntrinsic` that achieves simple filter opeartions at a lower execution time.

Due note, this state machine also contains workflow support for ELocker Redirect that are yet to be launched; although, workflows are only triggered if fulfillments contain a DIVERTABLE workflow construct. This workflow construct is only vended when specific feature gates for ELocker Redirect are enabled.

RabbitStopExecutionStateMachineV6Enhanced launches the following new child state machines:
 - RabbitStopExecutionConsolidateAndSaveUpdatesStateMachineV4
 - RabbitStopExecutionFilterSelectedFulfillmentDataStateMachineV2

For the time being, it is recommended to branch off from a different SESM version, while these changes go through QA phase.