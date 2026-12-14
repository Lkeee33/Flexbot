# Reusable Photo Upload State Machine

Owner: DQ/Spyder
Onboarding Guide: https://w.amazon.com/bin/view/DTO/Team/TransporterXOnRoad/DQ/RPCOnboardingGuide/#HHowtoImplementPhotoUpload

---
A state machine for uploading a photo and its metadata to SPUS via the Message Bus. This state machine loads the photo's image data and metadata from AssetCache using the IDs provided in its input. This state machine is intended to be used by clients of RPC (the Reusable Photo Component) and is currently designed to be launched after capturing a photo with PhotoCaptureStateMachine (but it may be used to upload other images in the future such as signatures). The state machine relies on the `rabbit:MessageBusPublishMessage` Task to upload a payload containing the base-64 encoded image data and corresponding metadata. The `user_interactedwith_feature` metric will be recorded with the `UI_FEATURE_TYPE` attribute set to "rpc_photo_upload". The `success` attribute indicates whether or not the state machine succeeded. If it did not succeed, the `error_type` attribute holds the error message. To query only metric events for your usage of the state machine, add a where clause that checks whether the `workflow_type` attribute matches your RPC workflow type.

-----

## Screenshots

No UI

-----

## Input
* **photoId** - The key used to retrieve the photo's image data from AssetCache.
* **photoMetadataId** - The key used to retrieve the photo's metadata from AssetCache.
* **requesterImageId** - A string that is used to differentiate between multiple photos uploaded for the same contract/TR ID. For example, the transporter may need to take a photo of each side of a product (left, right, etc.).
* **imageType** - Must be `PHOTO_ON_DELIVERY`, `PHOTO_ON_ATTENDED_DELIVERY`, `BUSINESS_HOURS`, or `CUSTOMER_SIGNATURE`; otherwise the state machine will fail. 
* **imageContentType** - The type of image data being uploaded. If uploading a photo taken with the `PhotoCaptureStateMachine`, this should be "image/jpeg".
* **rpcWorkflowType** - The workflow that created this photo (e.g. `REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY`). This should be the same as the string value of the cacheType of the AssetCache that was used to store the photo/metadata. If no matching `AssetCache.CacheType` exists, the state machine will fail.
* **valueAddedServices** - An array containing all of the value added services that the current delivery is associated with (e.g. OPEN_BOX_DELIVERY).
* **additionalMetadata** - Map that can be used by clients to add custom metadata to the `metadataMap` that is uploaded to SPUS. Each key that is included in this map must be added to the [`ImageMetadataType` enum in the backend](https://code.amazon.com/packages/SecurePhotoCommonModel/blobs/heads/mainline/--/model/datatypes.xml); otherwise, upload will fail.
* **isRoarImage** - Indicates whether the current delivery is a ROAR (aka Amazon Today) delivery. Included in `metadataMap`.
* **transporterId** - Uploaded to SPUS as `photographerId` in `imageInfo`
* **substopAddressId** - Uploaded to SPUS as `addressId` in `imageInfo`
* **placeId** - Uploaded to SPUS as `placeId` in `imageInfo`.
* **contractIds** - Uploaded to SPUS as `trIds` in `imageInfo`. This array must contain at least one non-empty string.
* **scannableIds** - Uploaded to SPUS as `trackingIds` in `imageInfo`. This array must contain at least one non-empty string. 

```
{
    "photoId": "testPhotoId",
    "photoMetadataId": "testPhotoMetadataId",
    "requesterImageId": "testRequesterImageId",
    "imageType": "PHOTO_ON_DELIVERY",
    "imageContentType": "image/jpeg",
    "rpcWorkflowType": "REUSABLE_PHOTO_COMPONENT_OPEN_BOX_DELIVERY",
    "valueAddedServices": [
        "OPEN_BOX_DELIVERY"
    ],
    "transporterId": "testTransporterId",
    "isRoarImage": false,
    "substopAddressId": "testAddressId",
    "placeId": "testPlaceId",
    "additionalMetadata": {
    },
    "contractIds": [
        "testContractId"
    ],
    "scannableIds": [
        "testScannableId"
    ]
}
```

-----

## Output
* **success** - A boolean indicating whether or not the state machine succeeded.
* **output** - If execution succeeded, this will contain a JSON encoded `MessageBusMessage`; otherwise, it will contain an error message.    

-----