# OTP Shim State Machine

This state machine (`OTPShimStateMachine`) invokes OTP workflow in two ways:

- Presents TR based OTP workflow SM, if there is no ```VERIFY_OTP``` type workflow construct 
- Presents fulfillment based OTP workflow SM, if there is ```VERIFY_OTP``` type workflow construct. Currently it is a placeholder state, which will be replaced by future work.

___

## Workflow Diagram
![State Machine Diagram](https://drive-render.corp.amazon.com/view/rabbitowl/OBD/otp_shim_sm_1007.png)

___

## HelpMenu
N/A

___

## Input
- **stopId** (`String`) - Used as the unique identifier for the stop.
- **customerName** (`String`) - Used in certain OTP messages that include the customer's name
- **directedIds** (`String`) - Used in OTP retrigger messages, or `null` retrigger will not be available.
- **actionableSubstops** (`[SubstopBundle`) - Used to get OTP workflow construct
- **actionableFulfillments** (`[FulfillmentBundle`) - Used to get trId, scannableId, etc.
- **disableBackPress** (`Boolean`) - Used to disable/enable back press from OTP enter password screen
- **featureFlags** (`AttendedDeliveryFeatureFlags`) - Feature flags of attended delivery
___

### Sample input:

```json
{

            "stopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d",
            "customerName": "Boomadevi",
            "directedIds": ["amzn1.account.AFFUV474SJJN5GWDACVFUCQMJ67A"],
            "actionableSubstops": [{
                "addressBundle": {
                    "address": {
                        "accessCodes": ["fffg"],
                        "city": "KUMBAKONAM",
                        "country": "IN",
                        "existingBusinessHours": {
                            "THURSDAY": {
                                "closeHours": 1020,
                                "open": true,
                                "openHours": 420
                            },
                            "TUESDAY": {
                                "closeHours": 1020,
                                "open": true,
                                "openHours": 420
                            },
                            "SATURDAY": {
                                "closeHours": 960,
                                "open": true,
                                "openHours": 480
                            },
                            "WEDNESDAY": {
                                "closeHours": 1020,
                                "open": true,
                                "openHours": 420
                            },
                            "FRIDAY": {
                                "closeHours": 1020,
                                "open": true,
                                "openHours": 420
                            },
                            "SUNDAY": {
                                "closeHours": 1440,
                                "open": false,
                                "openHours": 0
                            },
                            "MONDAY": {
                                "closeHours": 1020,
                                "open": true,
                                "openHours": 420
                            }
                        },
                        "geocodeMap": {},
                        "hasSecureAccess": false,
                        "id": "VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "line1": "JP Kovil East Street",
                        "name": "Boomadevi",
                        "phoneNumber": "7708322724",
                        "safetyAttributeRiskLevelMap": {},
                        "state": "TAMIL NADU",
                        "unitPlaceId": "INA346988098413",
                        "zipCode": "612001"
                    },
                    "workflowConstructs": [{
                        "id": "constraint-CUSTOMER_DIRECTED_ID-VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "type": "CUSTOMER_DIRECTED_ID",
                        "targetType": "ADDRESS",
                        "targetId": "VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "data": {
                            "directedId": "amzn1.account.AFFUV474SJJN5GWDACVFUCQMJ67A"
                        }
                    }, {
                        "id": "constraint-LOCATION_IMAGERY-VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "type": "LOCATION_IMAGERY",
                        "targetType": "ADDRESS",
                        "targetId": "VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "data": {
                            "locationImagery": ""
                        }
                    }]
                },
                "fulfillmentBundles": [{
                    "containers": [],
                    "dependencyStatusReasonMap": {},
                    "fulfillment": {
                        "clientMetaData": {
                            "externalAccountId": "RABBIT_QA"
                        },
                        "dependencies": [],
                        "exceptionOptions": [{
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "UNKNOWN"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "FAILED_TO_CONTACT"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "MISSING"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "DAMAGED"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "INACCESSIBLE"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "ACCESS_CODE_ISSUE"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "NO_SECURE_LOCATION"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "TOO_LATE"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "ADDRESS_NOT_FOUND"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "CUSTOMER_UNAVAILABLE"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "BUSINESS_CLOSED"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "NOT_WANTED"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "INCORRECT_ITEMS"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "PRODUCT_DAMAGE"
                        }, {
                            "isGeofenced": true,
                            "isVisible": false,
                            "operationLevel": "STOP",
                            "reason": "PARTIAL_DELIVERY"
                        }],
                        "externalRefId": "tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272-package1",
                        "id": "version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                        "lastUpdated": "2024-09-10T18:14:27.382Z",
                        "reason": "NONE",
                        "reattemptableOptions": ["ACCESS_CODE_ISSUE", "ADDRESS_NOT_FOUND", "NO_SECURE_LOCATION", "INACCESSIBLE", "CUSTOMER_UNAVAILABLE", "BUSINESS_CLOSED", "UNKNOWN", "FAILED_TO_CONTACT", "MISSING"],
                        "status": "IN_PROGRESS",
                        "stopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d",
                        "substopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d-VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                        "successOptions": ["DELIVERED_TO_HOUSEHOLD_MEMBER", "DELIVERED_TO_RECEPTIONIST", "DELIVERED_TO_MAIL_ROOM_CLERK", "DELIVERED_TO_OTHER_AS_INSTRUCTED", "DELIVERED_TO_NEIGHBOR", "DELIVERED_TO_SECURITY_GUARD"],
                        "type": "VAS_ATTENDED_DELIVERY"
                    },
                    "items": [],
                    "packageBundle": {
                        "package": {
                            "dimensions": {
                                "height": 12,
                                "length": 12,
                                "lengthUnit": "IN",
                                "weight": 2,
                                "weightUnit": "pounds",
                                "width": 12
                            },
                            "id": "tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272-package1",
                            "labels": [],
                            "packageType": "BOX",
                            "scannableId": "14931140659761",
                            "tags": []
                        },
                        "workflowConstructs": []
                    },
                    "workflowConstructs": [{
                        "id": "constraint-ITEM_STATE-version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                        "type": "ITEM_STATE",
                        "targetType": "FULFILLMENT",
                        "targetId": "version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                        "data": {
                            "errorMsg": "java.lang.IllegalStateException: Expected BEGIN_OBJECT but was BEGIN_ARRAY at line 1 column 2 path $",
                            "rawData": "[\n  {\n    \"itemId\": \"item-b8c8ee77-9679-9099-a441-c313a02d498c\",\n    \"state\": \"PICKED_UP\",\n    \"reason\": \"NONE\"\n  }\n]"
                        }
                    }]
                }],
                "substop": {
                    "addressId": "VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                    "doorstepGeocode": {
                        "geocodeConfidence": "MEDIUM",
                        "latitude": 10.9535798,
                        "longitude": 79.3835283,
                        "scope": 15,
                        "tolerance": -1
                    },
                    "id": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d-VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                    "sequenceNumber": 1,
                    "stopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d"
                },
                "workflowConstructs": []
            }],
            "actionableFulfillments": [{
                "containers": [],
                "dependencyStatusReasonMap": {},
                "fulfillment": {
                    "clientMetaData": {
                        "externalAccountId": "RABBIT_QA"
                    },
                    "dependencies": [],
                    "exceptionOptions": [{
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "UNKNOWN"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "FAILED_TO_CONTACT"
                    }, {
                        "isGeofenced": false,
                        "isVisible": true,
                        "operationLevel": "FULFILLMENT",
                        "reason": "MISSING"
                    }, {
                        "isGeofenced": false,
                        "isVisible": true,
                        "operationLevel": "FULFILLMENT",
                        "reason": "DAMAGED"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "INACCESSIBLE"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "ACCESS_CODE_ISSUE"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "NO_SECURE_LOCATION"
                    }, {
                        "isGeofenced": false,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "TOO_LATE"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "ADDRESS_NOT_FOUND"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "CUSTOMER_UNAVAILABLE"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "STOP",
                        "reason": "BUSINESS_CLOSED"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "FULFILLMENT",
                        "reason": "NOT_WANTED"
                    }, {
                        "isGeofenced": true,
                        "isVisible": true,
                        "operationLevel": "FULFILLMENT",
                        "reason": "INCORRECT_ITEMS"
                    }, {
                        "isGeofenced": false,
                        "isVisible": true,
                        "operationLevel": "FULFILLMENT",
                        "reason": "PRODUCT_DAMAGE"
                    }, {
                        "isGeofenced": true,
                        "isVisible": false,
                        "operationLevel": "STOP",
                        "reason": "PARTIAL_DELIVERY"
                    }],
                    "externalRefId": "tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272-package1",
                    "id": "version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                    "lastUpdated": "2024-09-10T18:14:27.382Z",
                    "reason": "NONE",
                    "reattemptableOptions": ["ACCESS_CODE_ISSUE", "ADDRESS_NOT_FOUND", "NO_SECURE_LOCATION", "INACCESSIBLE", "CUSTOMER_UNAVAILABLE", "BUSINESS_CLOSED", "UNKNOWN", "FAILED_TO_CONTACT", "MISSING"],
                    "status": "IN_PROGRESS",
                    "stopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d",
                    "substopId": "activity-72c8ee77-c0fd-d864-4c95-7140b927008d-VRJL65ROJZ3R63TNOO5AG1316NDSE345R5A5R543ESDN61WPXTQ2EIA2OX3HPLIV",
                    "successOptions": ["DELIVERED_TO_HOUSEHOLD_MEMBER", "DELIVERED_TO_RECEPTIONIST", "DELIVERED_TO_MAIL_ROOM_CLERK", "DELIVERED_TO_OTHER_AS_INSTRUCTED", "DELIVERED_TO_NEIGHBOR", "DELIVERED_TO_SECURITY_GUARD"],
                    "type": "VAS_ATTENDED_DELIVERY"
                },
                "items": [],
                "packageBundle": {
                    "package": {
                        "dimensions": {
                            "height": 12,
                            "length": 12,
                            "lengthUnit": "IN",
                            "weight": 2,
                            "weightUnit": "pounds",
                            "width": 12
                        },
                        "id": "tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272-package1",
                        "labels": [],
                        "packageType": "BOX",
                        "scannableId": "14931140659761",
                        "tags": []
                    },
                    "workflowConstructs": []
                },
                "workflowConstructs": [{
                    "id": "constraint-ITEM_STATE-version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                    "type": "ITEM_STATE",
                    "targetType": "FULFILLMENT",
                    "targetId": "version:v0:contractId:tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:suffix:operation-:cw-tr-sh-40c8ee77-9673-2625-afe0-e8e8f409b272:deliver",
                    "data": {
                        "errorMsg": "java.lang.IllegalStateException: Expected BEGIN_OBJECT but was BEGIN_ARRAY at line 1 column 2 path $",
                        "rawData": "[\n  {\n    \"itemId\": \"item-b8c8ee77-9679-9099-a441-c313a02d498c\",\n    \"state\": \"PICKED_UP\",\n    \"reason\": \"NONE\"\n  }\n]"
                    }
                }]
            }],
            "disableBackPress": true,
            "featureFlags": {
                "isDogHazardEnabled": false,
                "isPhotoCapturingVerificationEnabled": false,
                "isSignatureRequired": true,
                "shouldCollectName": true,
                "useInAppChat": false
            }
        
}
```

___

## Output
- **result** - OTP verification result, which will be one value of [this enum](https://code.amazon.com/packages/RabbitAndroidDoorStepServices/blobs/dc36ebdd26ed87b05f8bd7b0ff2af74f22047b39/--/src/main/kotlin/com/amazon/rabbit/doorstepservices/business/otp/EnterPasswordResult.kt#L6)
- **helpMenuResult** - Unable to deliver reason code

___

### Sample output for happy path:
```json
{
    "result": "PASSWORD_VALIDATION_SUCCEEDED",
    "otpInfo": {
        "hashedVerificationCode": "325287",
        "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
        "useCase": "CUST_SECURE_DELIVERY",
        "directedCustomerId": "amzn1.account.AESHG2YQS5TYYXGEXBB6PY3AAJ5A",
        "trIdToFulfillmentIdsMap": [{
            "id": "tr-sh-aac9b719-520a-ba83-6125-10ed38569fed",
            "key": "tr-sh-aac9b719-520a-ba83-6125-10ed38569fed",
            "value": ["version:v0:contractId:tr-sh-aac9b719-520a-ba83-6125-10ed38569fed:suffix:operation-:cw-tr-sh-aac9b719-520a-ba83-6125-10ed38569fed:deliver"]
        }]
    }    
}
```


### Sample output for help menu exception:
```json
{
    "helpMenuResult": {
        "restartType": "WRITE_FULFILLMENT_UPDATES",
        "updatedFulfillments": {
            "version:v0:contractId:tr-sh-0ec92f53-b595-20c3-031e-a25a810fb014:suffix:operation-:cw-tr-sh-0ec92f53-b595-20c3-031e-a25a810fb014:deliver": {
                "completionStatus": "FAILED",
                "data": "",
                "id": "0b2c0225-4915-4779-9f62-bd561a9b2f7a",
                "reason": "TOO_LATE",
                "referenceId": "version:v0:contractId:tr-sh-0ec92f53-b595-20c3-031e-a25a810fb014:suffix:operation-:cw-tr-sh-0ec92f53-b595-20c3-031e-a25a810fb014:deliver",
                "status": "COMPLETED",
                "timestamp": "2024-10-05T17:50:26.252-04:00",
                "transporterLocation": {
                    "accuracy": 5.664999961853027,
                    "altitude": 106.5,
                    "latitude": 43.4457021,
                    "longitude": -79.7309972,
                    "provider": "fused",
                    "time": "2024-10-05T17:50:26.185-04:00"
                },
                "type": "VAS_ATTENDED_DELIVERY"
            }
        }
    },
    "action": "HELP_MENU_RESTART",
    "result": "PASSWORD_VALIDATION_BYPASSED",
    "otpInfo": {
        "hashedVerificationCode": "325287",
        "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
        "useCase": "CUST_SECURE_DELIVERY",
        "directedCustomerId": "amzn1.account.AESHG2YQS5TYYXGEXBB6PY3AAJ5A",
        "trIdToFulfillmentIdsMap": [{
            "id": "tr-sh-aac9b719-520a-ba83-6125-10ed38569fed",
            "key": "tr-sh-aac9b719-520a-ba83-6125-10ed38569fed",
            "value": ["version:v0:contractId:tr-sh-aac9b719-520a-ba83-6125-10ed38569fed:suffix:operation-:cw-tr-sh-aac9b719-520a-ba83-6125-10ed38569fed:deliver"]
        }]
    }
}
```
