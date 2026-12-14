# Reason Selection State Machine

The Reason Selection State Machine shows the workflow of selecting Reason Codes. At this time, the state machine:

- Presents Reason Selection Screen
- Choose configured Reason Codes

## Workflow Diagram

![VAS Reason Selection State Machine Diagram](https://drive.corp.amazon.com/view/rabbitowl/OBD/VasAttendedDeliveryReasonSelectionStateMachine.png)

## HelpMenu

- Text Customer
- Call Customer
- Unable to Deliver
- Problem with parcel
- Report a dog on your route
- Driver support
- Emergency Help

## Input

- **stopId** (`String`) - is used for metrics and as the identifier for reason selection options
- **title:** (`String`) - Used as the title on the reason selection screen, ex: "DELIVER"
- **subtitle:** (`String`) - Used as the subtitle on the reason selection screen, ex: “Where are you leaving the package?”
- **customerName:** (`String`) - Used in certain reason codes that include the customer's name
- **successOptions** (`Map<String, List<ReasonCodeOption>`) - Used in filtering reason codes to determine which options are valid versus preferred.  The Map contains list of all valid codes ("validReasonCodes") and a list of the preferred codes ("validPreferredReasonCodes").
- **reasonConfigs** - Used for filtering reason codes from fulfillment success options
- **packagesDimensions** - Used for filtering reason codes from fulfillment success options
- **workflowConstructs** - Used for filtering reason codes from fulfillment success options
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
{
            "stopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f",
            "stopBundle": {
                "addressBundle": {
                    "address": {
                        "accessCodes": ["accessCode1"],
                        "addressType": "RESIDENTIAL",
                        "city": "Toronto",
                        "country": "Canada",
                        "existingBusinessHours": {
                            "MONDAY": {
                                "closeHours": 0,
                                "open": true,
                                "openHours": 0
                            }
                        },
                        "geocodeMap": {},
                        "hasSecureAccess": true,
                        "id": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "landmark": "landmark",
                        "line1": "120 Bremner Blvd",
                        "name": "Letian Xu",
                        "phoneNumber": "phone",
                        "safetyAttributeRiskLevelMap": {
                            "DOG_RISK_LEVEL": "HIGH"
                        },
                        "state": "On",
                        "unitPlaceId": "placeId",
                        "zipCode": "M5J 0A8"
                    },
                    "workflowConstructs": [{
                        "id": "constraint-CUSTOMER_DIRECTED_ID-EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "type": "CUSTOMER_DIRECTED_ID",
                        "targetType": "ADDRESS",
                        "targetId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "data": {
                            "directedId": "amzn1.account.AE2FWFV6UIXYGE63JQ2FTVEL7CMA"
                        }
                    }]
                },
                "stop": {
                    "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                    "geocode": {
                        "geocodeConfidence": "HIGH",
                        "latitude": 33.3,
                        "longitude": 33.3,
                        "scope": 10,
                        "tolerance": 1
                    },
                    "id": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f",
                    "isVisibleWhenNotExecutable": true,
                    "roadEntryGeocode": {
                        "geocodeConfidence": "HIGH",
                        "latitude": 33.3,
                        "longitude": 33.3,
                        "scope": 10,
                        "tolerance": 1
                    },
                    "sequenceNumber": 1
                },
                "substopBundles": [{
                    "addressBundle": {
                        "address": {
                            "accessCodes": ["accessCode1"],
                            "addressType": "RESIDENTIAL",
                            "city": "Toronto",
                            "country": "Canada",
                            "existingBusinessHours": {
                                "MONDAY": {
                                    "closeHours": 0,
                                    "open": true,
                                    "openHours": 0
                                }
                            },
                            "geocodeMap": {},
                            "hasSecureAccess": true,
                            "id": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                            "landmark": "landmark",
                            "line1": "120 Bremner Blvd",
                            "name": "Letian Xu",
                            "phoneNumber": "phone",
                            "safetyAttributeRiskLevelMap": {
                                "DOG_RISK_LEVEL": "HIGH"
                            },
                            "state": "On",
                            "unitPlaceId": "placeId",
                            "zipCode": "M5J 0A8"
                        },
                        "workflowConstructs": [{
                            "id": "constraint-CUSTOMER_DIRECTED_ID-EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                            "type": "CUSTOMER_DIRECTED_ID",
                            "targetType": "ADDRESS",
                            "targetId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                            "data": {
                                "directedId": "amzn1.account.AE2FWFV6UIXYGE63JQ2FTVEL7CMA"
                            }
                        }]
                    },
                    "fulfillmentBundles": [{
                        "containers": [{
                            "color": "BLACK",
                            "containerType": "BAG",
                            "id": "containerId",
                            "isMovable": true,
                            "labelInfo": {
                                "name": "Container Name"
                            },
                            "location": "location",
                            "scannableId": "scannableId"
                        }],
                        "dependencyStatusReasonMap": {},
                        "fulfillment": {
                            "clientMetaData": {
                                "externalAccountId": "SPEC_AMZL"
                            },
                            "dependencies": [],
                            "exceptionOptions": [{
                                "isGeofenced": true,
                                "isVisible": true,
                                "operationLevel": "STOP",
                                "reason": "ADDRESS_NOT_FOUND"
                            }, {
                                "isGeofenced": true,
                                "isVisible": true,
                                "operationLevel": "STOP",
                                "reason": "NO_SECURE_LOCATION"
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
                                "reason": "BUSINESS_CLOSED"
                            }, {
                                "isGeofenced": true,
                                "isVisible": true,
                                "operationLevel": "STOP",
                                "reason": "FAILED_TO_CONTACT"
                            }, {
                                "isGeofenced": false,
                                "isVisible": true,
                                "operationLevel": "STOP",
                                "reason": "TOO_LATE"
                            }, {
                                "isGeofenced": false,
                                "isVisible": true,
                                "operationLevel": "FULFILLMENT",
                                "reason": "NOT_WANTED"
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
                                "operationLevel": "SUBSTOP",
                                "reason": "UNSAFE_DUE_TO_DOG"
                            }],
                            "externalRefId": "tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                            "id": "cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                            "lastUpdated": "2024-08-28T15:55:25.665-04:00",
                            "reason": "NONE",
                            "reattemptableOptions": ["ADDRESS_NOT_FOUND", "ACCESS_CODE_ISSUE", "NO_SECURE_LOCATION", "INACCESSIBLE", "CUSTOMER_UNAVAILABLE", "FAILED_TO_CONTACT", "BUSINESS_CLOSED", "MISSING"],
                            "status": "IN_PROGRESS",
                            "stopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f",
                            "substopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f-group-a8c8ccaf-0d47-2ab5-6688-7ba0c969a17c-DELIVER",
                            "successOptions": ["DELIVERED_TO_HOUSEHOLD_MEMBER", "DELIVERED_TO_RECEPTIONIST", "DELIVERED_TO_MAIL_ROOM_CLERK", "DELIVERED_TO_NEIGHBOR", "DELIVERED_TO_SECURITY_GUARD"],
                            "type": "VAS_ATTENDED_DELIVERY"
                        },
                        "items": [],
                        "packageBundle": {
                            "package": {
                                "color": "GREEN",
                                "containerId": "containerId",
                                "dimensions": {
                                    "height": 1,
                                    "length": 2,
                                    "lengthUnit": "CM",
                                    "weight": 4,
                                    "weightUnit": "LB",
                                    "width": 3
                                },
                                "id": "tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                                "labelInfo": {
                                    "customerName": "Letian xu"
                                },
                                "labels": [{
                                    "content": "Hextech",
                                    "isScannable": true,
                                    "labelName": "Label name",
                                    "labelType": "SLAM"
                                }, {
                                    "color": "#FEE966",
                                    "content": "123",
                                    "isScannable": false,
                                    "labelName": "DRIVER_ASSIST",
                                    "labelType": "SORT_ASSIST"
                                }],
                                "packageSize": "MEDIUM",
                                "packageType": "BOX",
                                "scannableId": "scannableId",
                                "sortAssistId": "sortAssistId",
                                "tags": ["TAG1", "TAG2"]
                            },
                            "workflowConstructs": []
                        },
                        "workflowConstructs": [{
                            "id": "constraint-QUESTION_VERIFICATION-cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                            "type": "QUESTION_VERIFICATION",
                            "targetType": "FULFILLMENT",
                            "targetId": "cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                            "data": {
                                "questionsInformations": [{
                                    "decisionTree": {
                                        "nodeMap": {
                                            "question-id-1": {
                                                "decisionMap": {
                                                    "YES": "question-id-2",
                                                    "NO": "question-id-3"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-1"
                                            },
                                            "question-id-2": {
                                                "decisionMap": {
                                                    "response2": "question-id-3",
                                                    "other": "terminal-id-1"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-2"
                                            },
                                            "question-id-3": {
                                                "decisionMap": {
                                                    "response3": "terminal-id-1"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-3"
                                            },
                                            "terminal-id-1": {
                                                "decisionMap": {},
                                                "metaData": {
                                                    "nodeType": "TERMINAL",
                                                    "terminationStatus": "SUCCESS"
                                                },
                                                "nodeId": "terminal-id-1"
                                            }
                                        },
                                        "rootNodeId": "question-id-1"
                                    },
                                    "questions": [{
                                        "actions": [{
                                            "actionType": "READ_WRITE"
                                        }],
                                        "body": {
                                            "description": "description-1",
                                            "options": ["Yes", "No"],
                                            "title": "item1-title-1"
                                        },
                                        "id": "question-id-1",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "MULTI"
                                        }
                                    }, {
                                        "actions": [{
                                            "actionType": "READ_WRITE"
                                        }],
                                        "body": {
                                            "description": "description-2",
                                            "title": "item1-title-2"
                                        },
                                        "id": "question-id-2",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "TEXT"
                                        }
                                    }, {
                                        "actions": [{
                                            "actionType": "TAKE_PHOTO"
                                        }],
                                        "body": {
                                            "description": "description-3",
                                            "title": "item1-title-3"
                                        },
                                        "id": "question-id-3",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "MEDIA"
                                        }
                                    }],
                                    "targetId": "itemId-1",
                                    "verificationTitle": "Verify Item 1"
                                }, {
                                    "decisionTree": {
                                        "nodeMap": {
                                            "question-id-21": {
                                                "decisionMap": {
                                                    "YES": "question-id-22",
                                                    "NO": "question-id-23"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-21"
                                            },
                                            "question-id-22": {
                                                "decisionMap": {
                                                    "response22": "question-id-23",
                                                    "other": "terminal-id-2"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-22"
                                            },
                                            "question-id-23": {
                                                "decisionMap": {
                                                    "response23": "terminal-id-2"
                                                },
                                                "metaData": {
                                                    "nodeType": "QUESTION"
                                                },
                                                "nodeId": "question-id-23"
                                            },
                                            "terminal-id-2": {
                                                "decisionMap": {},
                                                "metaData": {
                                                    "nodeType": "TERMINAL",
                                                    "terminationStatus": "SUCCESS"
                                                },
                                                "nodeId": "terminal-id-2"
                                            }
                                        },
                                        "rootNodeId": "question-id-21"
                                    },
                                    "questions": [{
                                        "actions": [{
                                            "actionType": "READ_WRITE"
                                        }],
                                        "body": {
                                            "description": "description-1",
                                            "options": ["Yes", "No"],
                                            "title": "item2-title-1"
                                        },
                                        "id": "question-id-21",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "MULTI"
                                        }
                                    }, {
                                        "actions": [{
                                            "actionType": "READ_WRITE"
                                        }],
                                        "body": {
                                            "description": "description-2",
                                            "title": "item2-title-2"
                                        },
                                        "id": "question-id-22",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "TEXT"
                                        }
                                    }, {
                                        "actions": [{
                                            "actionType": "TAKE_PHOTO"
                                        }],
                                        "body": {
                                            "description": "description-3",
                                            "title": "item2-title-3"
                                        },
                                        "id": "question-id-23",
                                        "metaData": {
                                            "failureCode": "",
                                            "mediaUrls": ["http://myurl.com"],
                                            "type": "MEDIA"
                                        }
                                    }],
                                    "targetId": "itemId-2",
                                    "verificationTitle": "Verify Item 2"
                                }]
                            }
                        }]
                    }],
                    "substop": {
                        "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "doorstepGeocode": {
                            "geocodeConfidence": "HIGH",
                            "latitude": 33.3,
                            "longitude": 33.3,
                            "scope": 10,
                            "tolerance": 1
                        },
                        "id": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f-group-a8c8ccaf-0d47-2ab5-6688-7ba0c969a17c-DELIVER",
                        "sequenceNumber": 1,
                        "stopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f"
                    },
                    "workflowConstructs": []
                }],
                "workflowConstructs": []
            },
            "title": "Deliver",
            "subtitle": "Who is the recipient?",
            "customerName": "Letian xu",
            "successOptions": ["DELIVERED_TO_HOUSEHOLD_MEMBER", "DELIVERED_TO_RECEPTIONIST", "DELIVERED_TO_MAIL_ROOM_CLERK", "DELIVERED_TO_NEIGHBOR", "DELIVERED_TO_SECURITY_GUARD"],
            "reasonConfigs": [{
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": true,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_HOUSEHOLD_MEMBER",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": false,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_CUSTOMER",
                "recipientNameRequired": false,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_HOUSEHOLD_MEMBER",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": false,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_HOUSEHOLD_MEMBER",
                "recipientNameRequired": false,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": false,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "COUNTER",
                "isAccessCodeMandatory": false,
                "isAttended": false,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": false,
                "isSignatureRequired": false,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_STORE",
                "recipientNameRequired": false,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD", "BULK_DELIVERY"],
                "showForTrInstructions": ["DELIVER_TO_STORE"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": false,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": true,
                "fulfillmentReasonCode": "DELIVERED_TO_NEIGHBOR",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": true,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": true,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_NEIGHBOR",
                "recipientNameRequired": true,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_RECEPTIONIST",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": true,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_RECEPTIONIST",
                "recipientNameRequired": true,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD", "BULK_DELIVERY"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_MAIL_ROOM_CLERK",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": false,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_MAIL_ROOM_CLERK",
                "recipientNameRequired": false,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD", "BULK_DELIVERY"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": true,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_SECURITY_GUARD",
                "hideForTrInstructions": ["DELIVER_TO_STORE"],
                "isAccessCodeMandatory": false,
                "isAttended": true,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": false,
                "isRadEligible": false,
                "isRecipientNameRequired": true,
                "isSignatureRequired": true,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": false,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_SECURITY_GUARD",
                "recipientNameRequired": true,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD", "BULK_DELIVERY"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": true,
                "validForGroupReturn": false
            }, {
                "accessCodeMandatory": false,
                "attended": false,
                "autopopulateCustomerName": false,
                "availableOutsideGeofence": false,
                "canOperateOnOrder": false,
                "canOperateOnPackages": false,
                "checkDimensions": false,
                "doorNumberRequired": false,
                "fulfillmentReasonCode": "DELIVERED_TO_SECURITY_DESK",
                "hideForTrInstructions": ["REQUIRE_ATTENDANT", "REQUIRE_SIGNATURE", "DELIVER_TO_STORE", "VERIFY_AGE", "CASH_ON_DELIVERY"],
                "isAccessCodeMandatory": false,
                "isAttended": false,
                "isDoorNumberRequired": false,
                "isItemVerificationOption": false,
                "isLockerNumberMandatory": false,
                "isPhotoOnDelivery": true,
                "isRadEligible": false,
                "isRecipientNameRequired": false,
                "isSignatureRequired": false,
                "isValidForGroupReturn": false,
                "itemVerificationOption": false,
                "launchDeliveryBoxActivity": false,
                "lockerNumberMandatory": false,
                "photoOnDelivery": true,
                "radEligible": false,
                "reasonCode": "DELIVERED_TO_SECURITY_DESK",
                "recipientNameRequired": false,
                "requireCustomerPresence": false,
                "requiresCustomerNotes": false,
                "showForOperationAttributes": ["STANDARD"],
                "showInMenu": false,
                "showOption": true,
                "signatureRequired": false,
                "validForGroupReturn": false
            }],
            "substopBundles": [{
                "addressBundle": {
                    "address": {
                        "accessCodes": ["accessCode1"],
                        "addressType": "RESIDENTIAL",
                        "city": "Toronto",
                        "country": "Canada",
                        "existingBusinessHours": {
                            "MONDAY": {
                                "closeHours": 0,
                                "open": true,
                                "openHours": 0
                            }
                        },
                        "geocodeMap": {},
                        "hasSecureAccess": true,
                        "id": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "landmark": "landmark",
                        "line1": "120 Bremner Blvd",
                        "name": "Letian Xu",
                        "phoneNumber": "phone",
                        "safetyAttributeRiskLevelMap": {
                            "DOG_RISK_LEVEL": "HIGH"
                        },
                        "state": "On",
                        "unitPlaceId": "placeId",
                        "zipCode": "M5J 0A8"
                    },
                    "workflowConstructs": [{
                        "id": "constraint-CUSTOMER_DIRECTED_ID-EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "type": "CUSTOMER_DIRECTED_ID",
                        "targetType": "ADDRESS",
                        "targetId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "data": {
                            "directedId": "amzn1.account.AE2FWFV6UIXYGE63JQ2FTVEL7CMA"
                        }
                    }]
                },
                "fulfillmentBundles": [{
                    "containers": [{
                        "color": "BLACK",
                        "containerType": "BAG",
                        "id": "containerId",
                        "isMovable": true,
                        "labelInfo": {
                            "name": "Container Name"
                        },
                        "location": "location",
                        "scannableId": "scannableId"
                    }],
                    "dependencyStatusReasonMap": {},
                    "fulfillment": {
                        "clientMetaData": {
                            "externalAccountId": "SPEC_AMZL"
                        },
                        "dependencies": [],
                        "exceptionOptions": [{
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "ADDRESS_NOT_FOUND"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "NO_SECURE_LOCATION"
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
                            "reason": "BUSINESS_CLOSED"
                        }, {
                            "isGeofenced": true,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "FAILED_TO_CONTACT"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "STOP",
                            "reason": "TOO_LATE"
                        }, {
                            "isGeofenced": false,
                            "isVisible": true,
                            "operationLevel": "FULFILLMENT",
                            "reason": "NOT_WANTED"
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
                            "operationLevel": "SUBSTOP",
                            "reason": "UNSAFE_DUE_TO_DOG"
                        }],
                        "externalRefId": "tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                        "id": "cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                        "lastUpdated": "2024-08-28T15:55:25.665-04:00",
                        "reason": "NONE",
                        "reattemptableOptions": ["ADDRESS_NOT_FOUND", "ACCESS_CODE_ISSUE", "NO_SECURE_LOCATION", "INACCESSIBLE", "CUSTOMER_UNAVAILABLE", "FAILED_TO_CONTACT", "BUSINESS_CLOSED", "MISSING"],
                        "status": "IN_PROGRESS",
                        "stopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f",
                        "substopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f-group-a8c8ccaf-0d47-2ab5-6688-7ba0c969a17c-DELIVER",
                        "successOptions": ["DELIVERED_TO_HOUSEHOLD_MEMBER", "DELIVERED_TO_RECEPTIONIST", "DELIVERED_TO_MAIL_ROOM_CLERK", "DELIVERED_TO_NEIGHBOR", "DELIVERED_TO_SECURITY_GUARD"],
                        "type": "VAS_ATTENDED_DELIVERY"
                    },
                    "items": [],
                    "packageBundle": {
                        "package": {
                            "color": "GREEN",
                            "containerId": "containerId",
                            "dimensions": {
                                "height": 1,
                                "length": 2,
                                "lengthUnit": "CM",
                                "weight": 4,
                                "weightUnit": "LB",
                                "width": 3
                            },
                            "id": "tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                            "labelInfo": {
                                "customerName": "Letian xu"
                            },
                            "labels": [{
                                "content": "Hextech",
                                "isScannable": true,
                                "labelName": "Label name",
                                "labelType": "SLAM"
                            }, {
                                "color": "#FEE966",
                                "content": "123",
                                "isScannable": false,
                                "labelName": "DRIVER_ASSIST",
                                "labelType": "SORT_ASSIST"
                            }],
                            "packageSize": "MEDIUM",
                            "packageType": "BOX",
                            "scannableId": "scannableId",
                            "sortAssistId": "sortAssistId",
                            "tags": ["TAG1", "TAG2"]
                        },
                        "workflowConstructs": []
                    },
                    "workflowConstructs": [{
                        "id": "constraint-QUESTION_VERIFICATION-cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                        "type": "QUESTION_VERIFICATION",
                        "targetType": "FULFILLMENT",
                        "targetId": "cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                        "data": {
                            "questionsInformations": [{
                                "decisionTree": {
                                    "nodeMap": {
                                        "question-id-1": {
                                            "decisionMap": {
                                                "YES": "question-id-2",
                                                "NO": "question-id-3"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-1"
                                        },
                                        "question-id-2": {
                                            "decisionMap": {
                                                "response2": "question-id-3",
                                                "other": "terminal-id-1"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-2"
                                        },
                                        "question-id-3": {
                                            "decisionMap": {
                                                "response3": "terminal-id-1"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-3"
                                        },
                                        "terminal-id-1": {
                                            "decisionMap": {},
                                            "metaData": {
                                                "nodeType": "TERMINAL",
                                                "terminationStatus": "SUCCESS"
                                            },
                                            "nodeId": "terminal-id-1"
                                        }
                                    },
                                    "rootNodeId": "question-id-1"
                                },
                                "questions": [{
                                    "actions": [{
                                        "actionType": "READ_WRITE"
                                    }],
                                    "body": {
                                        "description": "description-1",
                                        "options": ["Yes", "No"],
                                        "title": "item1-title-1"
                                    },
                                    "id": "question-id-1",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "MULTI"
                                    }
                                }, {
                                    "actions": [{
                                        "actionType": "READ_WRITE"
                                    }],
                                    "body": {
                                        "description": "description-2",
                                        "title": "item1-title-2"
                                    },
                                    "id": "question-id-2",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "TEXT"
                                    }
                                }, {
                                    "actions": [{
                                        "actionType": "TAKE_PHOTO"
                                    }],
                                    "body": {
                                        "description": "description-3",
                                        "title": "item1-title-3"
                                    },
                                    "id": "question-id-3",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "MEDIA"
                                    }
                                }],
                                "targetId": "itemId-1",
                                "verificationTitle": "Verify Item 1"
                            }, {
                                "decisionTree": {
                                    "nodeMap": {
                                        "question-id-21": {
                                            "decisionMap": {
                                                "YES": "question-id-22",
                                                "NO": "question-id-23"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-21"
                                        },
                                        "question-id-22": {
                                            "decisionMap": {
                                                "response22": "question-id-23",
                                                "other": "terminal-id-2"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-22"
                                        },
                                        "question-id-23": {
                                            "decisionMap": {
                                                "response23": "terminal-id-2"
                                            },
                                            "metaData": {
                                                "nodeType": "QUESTION"
                                            },
                                            "nodeId": "question-id-23"
                                        },
                                        "terminal-id-2": {
                                            "decisionMap": {},
                                            "metaData": {
                                                "nodeType": "TERMINAL",
                                                "terminationStatus": "SUCCESS"
                                            },
                                            "nodeId": "terminal-id-2"
                                        }
                                    },
                                    "rootNodeId": "question-id-21"
                                },
                                "questions": [{
                                    "actions": [{
                                        "actionType": "READ_WRITE"
                                    }],
                                    "body": {
                                        "description": "description-1",
                                        "options": ["Yes", "No"],
                                        "title": "item2-title-1"
                                    },
                                    "id": "question-id-21",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "MULTI"
                                    }
                                }, {
                                    "actions": [{
                                        "actionType": "READ_WRITE"
                                    }],
                                    "body": {
                                        "description": "description-2",
                                        "title": "item2-title-2"
                                    },
                                    "id": "question-id-22",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "TEXT"
                                    }
                                }, {
                                    "actions": [{
                                        "actionType": "TAKE_PHOTO"
                                    }],
                                    "body": {
                                        "description": "description-3",
                                        "title": "item2-title-3"
                                    },
                                    "id": "question-id-23",
                                    "metaData": {
                                        "failureCode": "",
                                        "mediaUrls": ["http://myurl.com"],
                                        "type": "MEDIA"
                                    }
                                }],
                                "targetId": "itemId-2",
                                "verificationTitle": "Verify Item 2"
                            }]
                        }
                    }]
                }],
                "substop": {
                    "addressId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                    "doorstepGeocode": {
                        "geocodeConfidence": "HIGH",
                        "latitude": 33.3,
                        "longitude": 33.3,
                        "scope": 10,
                        "tolerance": 1
                    },
                    "id": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f-group-a8c8ccaf-0d47-2ab5-6688-7ba0c969a17c-DELIVER",
                    "sequenceNumber": 1,
                    "stopId": "activity-7cc8ccaf-31a0-593d-b6b8-8cbcb129783f"
                },
                "workflowConstructs": []
            }],
            "packagesDimensions": [{
                "height": 1,
                "length": 2,
                "lengthUnit": "CM",
                "weight": 4,
                "weightUnit": "LB",
                "width": 3
            }],
            "workflowConstructs": [{
                "id": "constraint-QUESTION_VERIFICATION-cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                "type": "QUESTION_VERIFICATION",
                "targetType": "FULFILLMENT",
                "targetId": "cw-tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                "data": {
                    "questionsInformations": [{
                        "decisionTree": {
                            "nodeMap": {
                                "question-id-1": {
                                    "decisionMap": {
                                        "YES": "question-id-2",
                                        "NO": "question-id-3"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-1"
                                },
                                "question-id-2": {
                                    "decisionMap": {
                                        "response2": "question-id-3",
                                        "other": "terminal-id-1"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-2"
                                },
                                "question-id-3": {
                                    "decisionMap": {
                                        "response3": "terminal-id-1"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-3"
                                },
                                "terminal-id-1": {
                                    "decisionMap": {},
                                    "metaData": {
                                        "nodeType": "TERMINAL",
                                        "terminationStatus": "SUCCESS"
                                    },
                                    "nodeId": "terminal-id-1"
                                }
                            },
                            "rootNodeId": "question-id-1"
                        },
                        "questions": [{
                            "actions": [{
                                "actionType": "READ_WRITE"
                            }],
                            "body": {
                                "description": "description-1",
                                "options": ["Yes", "No"],
                                "title": "item1-title-1"
                            },
                            "id": "question-id-1",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "MULTI"
                            }
                        }, {
                            "actions": [{
                                "actionType": "READ_WRITE"
                            }],
                            "body": {
                                "description": "description-2",
                                "title": "item1-title-2"
                            },
                            "id": "question-id-2",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "TEXT"
                            }
                        }, {
                            "actions": [{
                                "actionType": "TAKE_PHOTO"
                            }],
                            "body": {
                                "description": "description-3",
                                "title": "item1-title-3"
                            },
                            "id": "question-id-3",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "MEDIA"
                            }
                        }],
                        "targetId": "itemId-1",
                        "verificationTitle": "Verify Item 1"
                    }, {
                        "decisionTree": {
                            "nodeMap": {
                                "question-id-21": {
                                    "decisionMap": {
                                        "YES": "question-id-22",
                                        "NO": "question-id-23"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-21"
                                },
                                "question-id-22": {
                                    "decisionMap": {
                                        "response22": "question-id-23",
                                        "other": "terminal-id-2"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-22"
                                },
                                "question-id-23": {
                                    "decisionMap": {
                                        "response23": "terminal-id-2"
                                    },
                                    "metaData": {
                                        "nodeType": "QUESTION"
                                    },
                                    "nodeId": "question-id-23"
                                },
                                "terminal-id-2": {
                                    "decisionMap": {},
                                    "metaData": {
                                        "nodeType": "TERMINAL",
                                        "terminationStatus": "SUCCESS"
                                    },
                                    "nodeId": "terminal-id-2"
                                }
                            },
                            "rootNodeId": "question-id-21"
                        },
                        "questions": [{
                            "actions": [{
                                "actionType": "READ_WRITE"
                            }],
                            "body": {
                                "description": "description-1",
                                "options": ["Yes", "No"],
                                "title": "item2-title-1"
                            },
                            "id": "question-id-21",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "MULTI"
                            }
                        }, {
                            "actions": [{
                                "actionType": "READ_WRITE"
                            }],
                            "body": {
                                "description": "description-2",
                                "title": "item2-title-2"
                            },
                            "id": "question-id-22",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "TEXT"
                            }
                        }, {
                            "actions": [{
                                "actionType": "TAKE_PHOTO"
                            }],
                            "body": {
                                "description": "description-3",
                                "title": "item2-title-3"
                            },
                            "id": "question-id-23",
                            "metaData": {
                                "failureCode": "",
                                "mediaUrls": ["http://myurl.com"],
                                "type": "MEDIA"
                            }
                        }],
                        "targetId": "itemId-2",
                        "verificationTitle": "Verify Item 2"
                    }]
                }
            }],
            "reasonSelectionFeatureFlags": {
                "addBusinessHoursButtonEnabled": false,
                "alternateMailslotDimensionEnabled": false,
                "blockNeighborDelivery": true,
                "enableDoorStepDelivery": false,
                "enableSWAFrontDoorDelivery": false,
                "enableSidePorchDelivery": false,
                "enableTerraceDelivery": false,
                "isDropPointEnabled": false,
                "isGavelEnabled": true,
                "podForMailRoomAndMailSlotEnabled": false,
                "requiresCustomerNotesDisabled": false,
                "shouldBlockNameCollection": false,
                "shouldBlockReasonCodeSignatureCollection": true
            },
            "useInAppChat": true,
            "isDogHazardEnabled": true,
            "sequenceNumber": 1,
            "callSupport": {
                "address": {
                    "address": {
                        "accessCodes": ["accessCode1"],
                        "addressType": "RESIDENTIAL",
                        "city": "Toronto",
                        "country": "Canada",
                        "existingBusinessHours": {
                            "MONDAY": {
                                "closeHours": 0,
                                "open": true,
                                "openHours": 0
                            }
                        },
                        "geocodeMap": {},
                        "hasSecureAccess": true,
                        "id": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "landmark": "landmark",
                        "line1": "120 Bremner Blvd",
                        "name": "Letian Xu",
                        "phoneNumber": "phone",
                        "safetyAttributeRiskLevelMap": {
                            "DOG_RISK_LEVEL": "HIGH"
                        },
                        "state": "On",
                        "unitPlaceId": "placeId",
                        "zipCode": "M5J 0A8"
                    },
                    "workflowConstructs": [{
                        "id": "constraint-CUSTOMER_DIRECTED_ID-EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "type": "CUSTOMER_DIRECTED_ID",
                        "targetType": "ADDRESS",
                        "targetId": "EXTHI5DAMNNBQ4KNJAFAG126GUNKE8TAOA2HOAT8EKNUG65PXTQ2EIA2OXC5DZMS",
                        "data": {
                            "directedId": "amzn1.account.AE2FWFV6UIXYGE63JQ2FTVEL7CMA"
                        }
                    }]
                },
                "orderIds": [],
                "packages": [{
                    "color": "GREEN",
                    "containerId": "containerId",
                    "dimensions": {
                        "height": 1,
                        "length": 2,
                        "lengthUnit": "CM",
                        "weight": 4,
                        "weightUnit": "LB",
                        "width": 3
                    },
                    "id": "tr-sh-eec8ccaf-0d4b-b1ce-66ad-02bb24fcce85",
                    "labelInfo": {
                        "customerName": "Letian xu"
                    },
                    "labels": [{
                        "content": "Hextech",
                        "isScannable": true,
                        "labelName": "Label name",
                        "labelType": "SLAM"
                    }, {
                        "color": "#FEE966",
                        "content": "123",
                        "isScannable": false,
                        "labelName": "DRIVER_ASSIST",
                        "labelType": "SORT_ASSIST"
                    }],
                    "packageSize": "MEDIUM",
                    "packageType": "BOX",
                    "scannableId": "scannableId",
                    "sortAssistId": "sortAssistId",
                    "tags": ["TAG1", "TAG2"]
                }]
            },
            "reasonToDisplayStringMap": {
                "DELIVERED_TO_HOUSEHOLD_MEMBER": "%s or a household member",
                "DELIVERED_TO_RECEPTIONIST": "Receptionist or doorman",
                "DELIVERED_TO_MAIL_ROOM_CLERK": "Mailroom attendant",
                "DELIVERED_TO_OTHER_AS_INSTRUCTED": "Another person, per customer's instructions",
                "DELIVERED_TO_FRONT_DOOR": null,
                "DELIVERED_TO_REAR_DOOR": null,
                "DELIVERED_TO_MAIL_ROOM": "In a secure mailroom",
                "DELIVERED_TO_SAFE_LOCATION": "Another safe location",
                "DELIVERED_TO_NEIGHBOR": "Neighbor",
                "DELIVERED_TO_SECURITY_GUARD": "Security Guard",
                "DELIVERED_TO_MAIL_SLOT": "Mail slot",
                "DELIVERED_TO_GARAGE": "Garage",
                "DELIVERED_TO_GREENHOUSE": "Greenhouse",
                "DELIVERED_TO_GARDEN": "Garden",
                "DELIVERED_TO_SHED": "Shed",
                "DELIVERED_TO_BEHIND_WHEELIE_BIN": "Behind wheelie bin",
                "DELIVERED_TO_TERRACE": "Terrace",
                "DELIVERED_TO_SECURITY_DESK": "Security Desk",
                "DELIVERED_TO_GAS_METER": "Gas Meter",
                "DELIVERED_TO_DELIVERY_BOX": "Delivery Box",
                "DELIVERED_TO_BICYCLE_BASKET": "Bicycle Basket",
                "DELIVERED_TO_SIDE_PORCH": "Side porch",
                "DELIVERED_TO_PORCH": "Porch",
                "DELIVERED_TO_STORE": "Store"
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
    "selectedReasonCodeKey": "DELIVERED_TO_HOUSEHOLD_MEMBER",
    "selectedFulfillmentReasonCodeKey": "DELIVERED_TO_HOUSEHOLD_MEMBER",
    "selectedReasonCodeDisplayString": "Letian xu or a household member",
    "action": "SUCCESS"
}
```
