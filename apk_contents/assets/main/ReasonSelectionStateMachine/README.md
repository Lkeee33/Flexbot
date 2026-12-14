# Reason Selection State Machine

The Reason Selection State Machine shows the workflow of selecting Reason Codes. At this time, the state machine:

- Presents Reason Selection Screen
- Choose Gavel Reason Code
- Choose Default Reason Code

## Workflow Diagram

![Reason Selection State Machine Diagram]() - To be updated

## Screenshots

![Reason Selection Screen](https://drive.corp.amazon.com/view/nalsen@/SM/ReasonSelectionScreen.jpg)

## HelpMenu

- Text Customer
- Call Customer
- Return Items **[Currently Unavailable]**
- Unable to Deliver **[Currently Unavailable]**
- Report a dog on your route
- Driver support
- Emergency Help

## Input

- **stopId** (`String`) - is used for metrics and as the identifier for reason selection options
- **title:** (`String`) - Used as the title on the reason selection screen, ex: "DELIVER"
- **subtitle:** (`String`) - Used as the subtitle on the reason selection screen, ex: “Where are you leaving the package?”
- **customerName:** (`String`) - Used in certain reason codes that include the customer's name
- **recipientName:** (`String`) - Used in certain reason codes that include the recipient's name
- **recipientDoorNumber:** (`String`) - Used in certain reason codes that include the recipient's door number
- **isGroupStop:** (`Boolean`) - Used to determine appropriate labels to display to the user
- **selectedReasonCode:** (`String`) - providing an optional preselected reason code when displaying reason selection.
- **validReasons** (`Map<String, List<ReasonCodeOption>`) - Used in filtering reason codes to determine which options are valid versus preferred.  The Map contains list of all valid codes ("validReasonCodes") and a list of the preferred codes ("validPreferredReasonCodes").
- **substopBundles:** (`[SubstopBundle]`) - is used to construct Notes component in Reason Selection screen.
- **reasonSelectionFeatureFlags:** (`ReasonSelectionFeatureFlags`) - Feature flag bucket for gating required within the reason selection screen
- **reasonDisplayStringMap:** (`Map<FulfillmentReason, String`) - Map of reason codes to the localized display strings for those codes.
- **strings:** (`Map<String, String>`) - Map of localized strings needed to properly display the UI
- **callSupport:** object containing the below values. [See also](https://code.amazon.com/packages/RabbitHelpMenuStateMachines/blobs/mainline/--/main/RabbitCallSupportStateMachine/README.md).
  - **address:** an AddressBundle whose details are passed in C2C request
  - **orderIds:** a `List<OrderIdWorkflowConstruct>` of actionable fulfillmens passed in the C2C request
  - **packages:** a `List<Package>` of actionable packages whose details are passed in the C2c request

### Sample input:
```json
"stopId" : "activity-82c4b4cb-bfae-c150-1acb-8b40d6d29007",
  "title" : "",
  "subtitle" : "",
  "customerName" : "",
  "recipientName" : "",
  "recipientDoorNumber" : "",
  "selectedReasonCode" : "",
  "successOptions" : [],
  "preferredSuccessOptions" : [],
  "reasonConfigs" : [],
  "substopBundles" : [
    {
      "addressBundle": {
          "address": {
              "accessCodes": [
                  "Barista gate 1001 2269"
              ],
              "addressType": "COMMERCIAL",
              "city": "SEATTLE",
              "country": "US",
              "existingBusinessHours": {
                  "THURSDAY": {
                      "closeHours": 1440,
                      "open": false,
                      "openHours": 0
                  },
                  "TUESDAY": {
                      "closeHours": 743,
                      "open": true,
                      "openHours": 697
                  },
                  "WEDNESDAY": {
                      "closeHours": 1440,
                      "open": false,
                      "openHours": 0
                  },
                  "SATURDAY": {
                      "closeHours": 660,
                      "open": true,
                      "openHours": 780
                  },
                  "FRIDAY": {
                      "closeHours": 1440,
                      "open": false,
                      "openHours": 0
                  },
                  "MONDAY": {
                      "closeHours": 720,
                      "open": true,
                      "openHours": 720
                  },
                  "SUNDAY": {
                      "closeHours": 682,
                      "open": true,
                      "openHours": 758
                  }
              },
              "geocodeMap": {},
              "id": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
              "landmark": "The BARISTA bar0",
              "line1": "4326 UNIVERSITY WAY NE",
              "name": "Brandon Mebane",
              "phoneNumber": "2064358337",
              "safetyAttributeRiskLevelMap": {
                  "DOG_RISK_LEVEL": "LOW"
              },
              "state": "WA",
              "zipCode": "98105-5809"
          },
          "workflowConstructs": [
              {
                  "data": {
                      "addressHints": {
                          "DELIVERY": "Barista main entrance gate120"
                      }
                  },
                  "id": "constraint-ADDRESS_HINT-7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetId": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetType": "ADDRESS",
                  "type": "ADDRESS_HINT"
              },
              {
                  "data": {
                      "directedId": "amzn1.account.AE2FWFV6UIXYGE63JQ2FTVEL7CMA"
                  },
                  "id": "constraint-CUSTOMER_DIRECTED_ID-7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetId": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetType": "ADDRESS",
                  "type": "CUSTOMER_DIRECTED_ID"
              },
              {
                  "data": {
                      "locationImagery": ""
                  },
                  "id": "constraint-LOCATION_IMAGERY-7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetId": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "targetType": "ADDRESS",
                  "type": "LOCATION_IMAGERY"
              }
          ]
      },
      "fulfillmentBundles": [
          {
              "containers": [],
              "dependencyStatusReasonMap": {},
              "fulfillment": {
                  "dependencies": [],
                  "exceptionOptions": [
                      {
                          "isGeofenced": true,
                          "isVisible": true,
                          "operationLevel": "STOP",
                          "reason": "UNKNOWN"
                      },
                      {
                          "isGeofenced": true,
                          "isVisible": true,
                          "operationLevel": "STOP",
                          "reason": "UNKNOWN"
                      }
                  ],
                  "externalRefId": "tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069-package1",
                  "id": "version:v0:contractId:tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:suffix:operation-:cw-tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:deliver",
                  "lastUpdated": "2023-07-18T11:48:41.298-07:00",
                  "reason": "NONE",
                  "reattemptableOptions": [
                      "MISSING",
                      "SPACE_TOO_SMALL"
                  ],
                  "status": "IN_PROGRESS",
                  "stopId": "activity-82c4b4cb-bfae-c150-1acb-8b40d6d29007",
                  "substopId": "activity-82c4b4cb-bfae-c150-1acb-8b40d6d29007-7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
                  "successOptions": [
                      "UNKNOWN"
                  ],
                  "type": "UNATTENDED_DELIVERY"
              },
              "packageBundle": {
                  "package": {
                      "dimensions": {
                          "height": 12.0,
                          "length": 12.0,
                          "lengthUnit": "IN",
                          "weight": 2.0,
                          "weightUnit": "pounds",
                          "width": 12.0
                      },
                      "id": "tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069-package1",
                      "labels": [],
                      "packageType": "BOX",
                      "scannableId": "57UTZT401Q9AESQNQQUN"
                  },
                  "workflowConstructs": []
              },
              "workflowConstructs": [
                  {
                      "data": {
                          "successOptions": [
                              "PHOTO_TAKEN",
                              "PHOTO_SKIPPED"
                          ],
                          "exceptionOptions": [
                              {
                                  "reason": "APP_FAILURE",
                                  "operationLevel": "DOORSTEP",
                                  "isVisible": false,
                                  "isGeofenced": false
                              }
                          ]
                      },
                      "id": "constraint-PHOTO_ON_DELIVERY-version:v0:contractId:tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:suffix:operation-:cw-tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:deliver",
                      "targetId": "version:v0:contractId:tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:suffix:operation-:cw-tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:deliver",
                      "targetType": "FULFILLMENT",
                      "type": "PHOTO_ON_DELIVERY"
                  },
                  {
                      "data": {},
                      "id": "constraint-PROMISE_TYPE-version:v0:contractId:tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:suffix:operation-:cw-tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:deliver",
                      "targetId": "version:v0:contractId:tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:suffix:operation-:cw-tr-sh-d8c4b4ca-6165-5f18-9a73-4c43c7de4069:deliver",
                      "targetType": "FULFILLMENT",
                      "type": "PROMISE_TYPE"
                  }
              ]
          }
      ],
      "substop": {
          "addressId": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
          "doorstepGeocode": {
              "geocodeConfidence": "HIGH",
              "latitude": 47.660494,
              "longitude": -122.312607,
              "scope": 10,
              "tolerance": 19.29
          },
          "id": "activity-82c4b4cb-bfae-c150-1acb-8b40d6d29007-7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
          "sequenceNumber": 1,
          "stopId": "activity-82c4b4cb-bfae-c150-1acb-8b40d6d29007"
      },
      "workflowConstructs": []
    }
  ],
  "packageDimensions" : [
    {
      "height" : 12,
      "length" : 12,
      "lengthUnit" : "IN",
      "weight" : 2,
      "weightUnit" : "pounds",
      "width" : 12
    }
  ],
  "workflowConstructs" : [],
  "callSupport": {
    "address": {
      "address": {
        "accessCodes": [
            "Barista gate 1001 2269"
        ],
        "addressType": "COMMERCIAL",
        "city": "SEATTLE",
        "country": "US",
        "existingBusinessHours": {
            "THURSDAY": {
                "closeHours": 1440,
                "open": false,
                "openHours": 0
            },
            "TUESDAY": {
                "closeHours": 743,
                "open": true,
                "openHours": 697
            },
            "WEDNESDAY": {
                "closeHours": 1440,
                "open": false,
                "openHours": 0
            },
            "SATURDAY": {
                "closeHours": 660,
                "open": true,
                "openHours": 780
            },
            "FRIDAY": {
                "closeHours": 1440,
                "open": false,
                "openHours": 0
            },
            "MONDAY": {
                "closeHours": 720,
                "open": true,
                "openHours": 720
            },
            "SUNDAY": {
                "closeHours": 682,
                "open": true,
                "openHours": 758
            }
        },
        "geocodeMap": {},
        "id": "7BA7DBD3FIHCSN2XNAFMG13Z6KPUI9D4IMAMI4D9IUPK6ZSPXTQ2EIA2OXRNKNPZ",
        "landmark": "The BARISTA bar0",
        "line1": "4326 UNIVERSITY WAY NE",
        "name": "Brandon Mebane",
        "phoneNumber": "2064358337",
        "safetyAttributeRiskLevelMap": {
            "DOG_RISK_LEVEL": "LOW"
        },
        "state": "WA",
        "zipCode": "98105-5809"
    },
      "workflowConstructs": []
    },
    "orderIds": [],
    "packages": []
  },
  "reasonSelectionFeatureFlags" : {
    "isGavelEnabled" : true,
    "addBusinessHoursButtonEnabled" : false,
    "blockNeighborDelivery" : true,
    "enableSidePorchDelivery" : false,
    "enableTerraceDelivery" : false,
    "enableDoorstepDelivery" : false,
    "alternateMailslotDimensionEnabled" : false,
    "podForMailRoomAndMailSlotEnabled" : false,
    "shouldBlockNameCollection" : false,
    "shouldBlockReasonCodeSignatureCollection" : false
  },
  "reasonToDisplayStringMap": {
    "DELIVERED_TO_HOUSEHOLD_MEMBER": "% or other Household Member",
    "DELIVERED_TO_RECEPTIONIST": "Receptionist",
    "DELIVERED_TO_PORCH": "Porch",
    "DELIVERED_TO_SAFE_LOCATION": "Another Safe Location",
    "DELIVERED_TO_FRONT_DOOR": "Front Door",
    "DELIVERED_TO_REAR_DOOR": "Rear Door"
  },
  "strings" : {
    "delivery_recipient_suggested_location_single": "%s is the suggested location for this delivery",
    "delivery_recipient_suggested_location_multiple": "This is not the suggested delivery location",
    "delivery_recipient_group_delivery_customer_name": "One of these customers",
    "reason_household_member": "Customer or a household member",
    "delivery_customer_present_header": "%s or a household member must be present to complete delivery",
    "delivery_customer_present_body": "If you are unable to hand the package directly to the customer, press “Cancel” and find a safe location to leave the package.",
    "delivery_customer_present_acknowledge": "Acknowledge and continue",
    "delivery_customer_present_cancel": "Cancel",
    "delivery_recipient_more_options": "More Options",
    "continueButton": "Continue"
  }
}
```

## Output

- **selectedReasonCodeKey:** (`String`) - The TR reason code key for the selected reason code
- **selectedFulfillmentReasonCodeKey:** (`String`) - The Fulfillment reason code key for the selected reason code
- **selectedReasonCodeDisplayString:** (`String`) - The localized display string of the selected reason code
- **action:** (`ReasonSelectionAction`) - Indicates `SUCCESS` / `FAIL` 

### Sample output:
```json
{
  "selectedReasonCodeKey.$": "$.reasonCodeSelection.selectedReasonCodeKey",
  "selectedFulfillmentReasonCodeKey.$": "$.reasonCodeSelection.selectedFulfillmentReasonCodeKey",
  "selectedReasonCodeDisplayString.$": "$.reasonCodeSelection.selectedReasonCodeDisplayString",
  "action.$": "$.reasonCodeSelection.action"
}
```

## Sample Launch State

```json
"LaunchReasonSelection": {
  "Type": "Task",
  "Parameters": {
    "stateMachineName": "ReasonSelectionStateMachine",
    "stateMachineInput":
    {
      "stopId.$": "$.stopId",
      "title.$": "$.title",
      "subtitle.$": "$.subtitle",
      "customerName.$": "$.customerName",
      "recipientName.$": "$.recipientName",
      "recipientDoorNumber.$": "$.recipientDoorNumber",
      "isGroupStop.$": "$.isGroupStop",
      "selectedReasonCode": "$.selectedReasonCode",
      "validReasons": "$.validReasons",
      "substopBundles.$": "$.substopBundles",
      "reasonSelectionFeatureFlags.$": "$.reasonSelectionFeatureFlags",
      "reasonDisplayStringMap.$": "$.reasonDisplayStringMap",
      "strings.$": "$.strings"
    }
  },
  "ResultPath": "$.reasonSelectionResult",
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Next": "SomeNextState"
}
```
