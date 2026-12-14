### RabbitStopExecutionStopInProgressStatusStateMachineV2
This state machine version branches off RabbitStopExecutionStopInProgressStatusStateMachine and has invocations to a task ('rabbit:onroad:GetNonLocalIdTask'), to verify and convert a non local id belonging to a top level TBAR entity - [Stop]/[Substop]/[Fulfillment]/[Address]/[WorkflowConstruct].

A local id represents an id belonging to a locally translated TBAR entity with a [LOCAL_SUFFIX].
