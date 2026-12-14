
### RabbitManualGroupingStateMachine
- This statemachine extracts logic to allow user to manual group stops that are nearby. Previously, this logic existed  in the WayfindingOverview bric.
- TODO DREXOR-6914 Create TaskHandler 
- TODO DREXOR 6914 Add Screenshots

## Input
```
{
    stop: StopBundle, // Current stop in progress and previously grouped stop
    groupableStops: List<StopBundle>, // Nearby stops that can be grouped with current stops
    ungroupableStopsWithReason: List<UngroupableStopWithReason>, // List of UngroupableStop with GroupabilityReason
    startIndexOfNextGroupableStops: Integer // Pointer to indicate stops sequenced after current stop in the itinerary
}

// UngroupableStopWithReason
{
    stop: StopBundle, // Ungroupable Stop
    groupabilityResult: GroupabilityResult // Ungroupable Reason
}
```

## Output
```
{
    isUpdated: Boolean, // Indicates if any changes were made to stop groupings
    lastHundredYardsManuallyGroupedFulfillmentIds: HashSet<String>, // Fulfillments that are grouped together
    status: String, ["COMPLETED_WITHOUT_EXCEPTIONS", "COMPLETED_WITH_EXCEPTIONS"] // Statemachine lifecycle for events
}
```
