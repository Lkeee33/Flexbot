# PhotoOnNonDeliveryStateMachine

## Input Parameters

| Parameter | Data Type    | Description                                                                            |
|-----------|--------------|----------------------------------------------------------------------------------------|
| `stopBundle` | `StopBundle` | Complete stop bundle containing substops, fulfillments, and address information        |
| `selectedFulfillmentReasonCode` | `String`     | The selected fulfillment reason code (e.g., "BUSINESS_CLOSED", "CUSTOMER_UNAVAILABLE") |
| `availableReasonCodes` | `Object`     | Object containing `reasonCodeOptions` array with available reason codes                |
| `selectedReasonCodeOptionType` | `String`     | Type of reason code option, typically "undeliverableOptions" or "returnOptions"        |
| `opsType` | `OpsType`    | Operations type from the calling state machine (e.g., "AMZL", "PRIME_NOW", "SWA")      |

## State Machine Flow

1. **LocalizeStrings** - Loads localized strings for photo capture UI
2. **SetProgramType** - Extracts program type from fulfillment metadata
3. **GetShipperIdsFromFulfillments** - Checks for shipper IDs to determine SWA delivery
4. **DetermineIfSWADelivery** - Routes to SWA-specific handling if applicable
5. **SetSelectedReasonCodeOptions** - Filters reason codes based on selected fulfillment reason
6. **CheckPhotoOnNonDeliveryEnabled** - Calls task to determine if photo is required
7. **DeterminePONDConfig** - Sets appropriate configuration based on reason code
8. **ShowPhotoCaptureFTUX** - Shows contextual FTUX based on reason type
9. **LaunchPhotoCapture** - Launches photo capture state machine with proper configuration

## Output

Returns the result from the PhotoCaptureStateMachine execution, which includes:
- Photo capture results if enabled
- Empty result if photo capture is disabled

## Supported Reason Codes

- `BUSINESS_CLOSED` - Shows business closed specific guidance
- `CUSTOMER_UNAVAILABLE` - Shows customer unavailable guidance
- `INACCESSIBLE` - Shows inaccessible location guidance
- `NO_SECURE_LOCATION` - Shows no secure location guidance

## Usage

This state machine determines if photo capture should be triggered for non-delivery scenarios and provides contextual guidance based on the specific reason for non-delivery.
