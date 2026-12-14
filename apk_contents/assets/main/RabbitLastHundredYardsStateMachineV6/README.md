
### RabbitLastHundredYardsStateMachineV6
- This state machine version branches off RabbitLastHundredYardsStateMachineV4
- Once the changes are merged in RabbitLastHundredYardsStateMachineV5, V6 will be updated to include changes from V5
- queries.json file is a direct copy of RabbitLastHundredYardsStateMachineV4/aspects/queries.json. Changes are expected be made as part of DREXOR-7072
- aspects.json file is a direct copy of RabbitLastHundredYardsStateMachineV4/aspects.json. No changes are expected to be made in this version.

This version of LHYSM contains the following new states:
- CheckPreviousState (Renamed from CheckForScanInProgress)
- FetchOverviewStopBundles
- PresentNotesAcknowledgment
- ShouldLaunchManualGrouping
- LastHundredYardsManualGrouping
- DetermineIfScanIsNeeded (Renamed from DetermineIfStagingScanIsNeeded)
- CheckIfScanIsNeeded (Renamed from CheckIfStagingScanIsNeeded)
- PrepareLastHundredYardsScanInput
- LastHundredYardsScan (Renamed from PerformStagingScan)
- PrepareLastHundredYardsStagingInput
- LastHundredYardsStaging
- FilterSelectedFulfillmentData
- LaunchFulfillmentStateMachine
- ConsolidateFulfillmentsAfterFulfillmentStateMachine
- UpdatedInMemoryFulfillmentsAfterFulfillmentStateMachine
- DetermineFulfillmentStateMachineOutcome
