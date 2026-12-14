# Item Verification Launch State Machine

This state machine is a wrapper for (`RabbitItemVerificationStateMachine`).
First, it is checked if (`RabbitItemVerificationStateMachine`) is valid, if it is prepare the inputs and launch it.

___

## Workflow Diagram
![State Machine Diagram](https://drive.corp.amazon.com/documents/chongdou@/moonstone/RabbitItemVerificationLaunchStateMachineDiagram.svg)

___

## Input

- **models** (`String`) - all itinerary models.

___


## States in the State Machine

### InitializeResultModel

**Type:** Pass

**Description:** Initializes the result object that will be the output of this FSM.

**Output:** Result object with questionVerificationResult and flags ($.results).

### ShouldLaunchItemVerificationStateMachine

**Type:** Task

**Description:** Checks if the item verification flow should be launched.

**Output:** Boolean flag indicating if Moonstone is enabled ($.results.flags.moonstoneEnabled).

### IsEligibleForItemVerification

**Type:** Choice

**Description:** Checks if the eligibleForItemVerification flag is set to true.

### EvaluatePendingInputFulfillments

**Type:** Pass

**Description:** Evaluates the subset of fulfillments that are either IN_PROGRESS or NOT_STARTED.

**Output:** Filtered list of pending input fulfillments ($.pendingInputFulfillments).

### GetActionableSubstops

**Type:** Pass

**Description:** Gathers list of substops referenced by the actionable fulfillments.

**Output:** List of actionable substops ($.actionableSubstopsResult).

### GetQuestionVerificationWorkflowConstruct

**Type:** Pass

**Description:** Tries to find question verification workflow constructs.

**Output:** Item verification workflow constructs ($.itemVerificationWorkflowConstructs).

### LaunchItemVerificationStateMachine

**Type:** Task

**Description:** Launches the Item Verification state machine with specific parameters.

**Output:** Question verification result ($.results.questionVerificationResult).

### EndProcess

**Type:** Pass

**Description:** This state is to exit question verification workflow.

**Output:** Target & question verification result data (`$.workflowResult`, `$.targetVerificationStatusData`).
