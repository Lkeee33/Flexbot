# Manual Entry State Machine
- This statemachine allows the user to manually enter packageId during the lasthundredyards scan flow. This state machine is launched as result of selecting `Manually Enter Package Id` from the help menu.
- TODO DREXOR-6927 Create TaskHandler 
- TODO DREXOR 6927 Add Screenshots

Owner: Oreo

## Input
```
{
    fulfillmentBundles: List<FulfillmentBundle> // List of all fulfillmentBundles for a stop
}

## Output
```
{
    scannableId: String // Scannable id of package
}
