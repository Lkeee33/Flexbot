# Photo Upload State Machine

Owner: DQ/Spyder

---
A state machine for uploading Photo On Delivery and Signature photos via the Message Bus.  This state machine loads the photo image data and metadata from storage.  That information is bundled and published using the `rabbit:MessageBusPublishMessage` Task.

This state machine supports two versions of `SecurePhotoUploadService#UploadImageRequest`.
  * Version 1 is the default. It only supports uploading an image with a single `UploadImageRequestImageInfo` for a single address.
  * Version 2 is enabled by Photo On Simultaneous Delivery (POSD) gating mechanism. It supports uploading an image with multiple `UploadImageRequestImageInfo` for multiple addresses, but can also be used to send a single `UploadImageRequestImageInfo` for a single address. 

PhotoUploadStateMachine is used if:
  * The photo upload state machine gating mechanism is enabled, or
  * If the photo is for an attended SWA POD (POAD), or
  * If the photo is for a simultaneous delivery (POSD), or
  * If the photo is for a mail slot or delivery box POD (POMD), although there are no API changes in POMD, or
  * If the photo is for customer signatures and the migration to SPUS gating mechanism is enabled

-----

## Screenshots

No UI

-----

## Photo On Delivery Input
* **imageType** determines which photo type we are uploading, e.g. `PHOTO_ON_DELIVERY`, `PHOTO_ON_ATTENDED_DELIVERY`. Refer to the [SecurePhotoCommonModel](https://code.amazon.com/packages/SecurePhotoCommonModel/blobs/mainline/--/model/datatypes.xml) definition.
* **imageContentType** specifies the format of the POD. Refer to the [SecurePhotoCommonModel](https://code.amazon.com/packages/SecurePhotoCommonModel/blobs/mainline/--/model/datatypes.xml) definition.
* **photoId** id to retrieve the stored POD from AssetCache.
* **photoMetadataId** is to retrieve the stored POD's metadata from AssetCache.
* **stopId** id of the stop being executed, used in metrics.
* **substopAddressId** used to set the address id in POD metadata. We use the first substop's address id if available, stop id if not, and blank string as a final default.
* **substopCount** number of substops associated with the POD, used in metrics.
* **placeId** optional place id of the address associated with the POD. Used in POD metadata.
* **transporterId** directed id of the logged in user, used as the `photographerId` in POD metadata.
* **contractIds** list of contract or transport request ids that should be associated with the POD, used in metrics and POD metadata.
* **trackingIds** list of scannable ids that should be associated with the POD, used in metrics and POD metadata.
* **isRoarImage** boolean flag set in POD metadata.
* **isSimultaneousDelivery** indicates whether there are multiple customers associated to the same POD for POSD. Used in UploadImageRequestV2 POD metadata.
* **isUsingV2UploadImageRequestModel** indicates whether or not to use UploadImageRequestV2 model. Regardless of simultaneous delivery, if POSD is enabled, all PhotoUpload SM traffic will use V2.
* **programType** ideally, the external account id of the transport requests associated with the POD. Should be overwritten with `SHIP_WITH_AMAZON` if there is at least 1 SWA transport request. Supplies the `TR_CLIENT_ID` and `trClientId` properties in POD metadata.
* **addressIdImageMetadataList** optional list of `AddressIdImageMetadata` containing address-specific attributes, such as address id, scannable ids, etc. Required in UploadImageRequestV2 POD metadata.
* **instacheckResult** optional instacheck related data, e.g. the model result, that goes into POD metadata. Pass null if no result or instacheck is disabled.

### Customer Signature Input
* **image** base 64 encoded string of the captured signature PNG.
* **imageType** determines which photo type we are uploading, use `CUSTOMER_SIGNATURE`.
* **imageContentType** specifies the format of the image. Refer to the [SecurePhotoCommonModel#ImageContentType](https://code.amazon.com/packages/SecurePhotoCommonModel/blobs/mainline/--/model/datatypes.xml) definition.
* **idempotencyTokens** list of 1 randomly generated string. Required by [SecurePhotoUploadServiceMessageBusLambda](https://code.amazon.com/packages/SecurePhotoUploadServiceMessageBusLambda/blobs/mainline/--/src/main/java/com/amazon/securephotouploadservicemessagebuslambda/model/message/input/Payload.java).
* **recipientName** name of the recipient whose signature is being uploaded.
* **contractIds** list of contract or transport request ids that should be associated with the signature, used in metrics and metadata.
* **stopId** id of the stop being executed, used in metrics.
* **substopAddressId** used to set the address id in signature metadata. We use the first substop's address id if available, stop id if not, and blank string as a final default.
* **placeId** optional place id of the address associated with the signature. Used in signature metadata.
* **transporterId** directed id of the logged in user, used as the `photographerId` in signature metadata.
* **countryCode** last known country code of the logged in user. Used in signature metadata.
* **location** last known location of the logged in user. Used in signature metadata. Refer to the [SecurePhotoCommonModel#DeviceGeocode](https://code.amazon.com/packages/SecurePhotoCommonModel/blobs/mainline/--/model/datatypes.xml) definition.
  * latitude
  * longitude
  * altitude
  * accuracy
  * locationProvider
  * locationTime
* **timestamp** time signature was taken as a unix timestamp, used as the `photographedDate` in signature metadata.

See also [LaunchUploadPhotoOnDeliveryShimInteractor.UploadPhotoInput](https://code.amazon.com/packages/RabbitAndroidStandardDelivery/blobs/mainline/--/src/main/kotlin/com/amazon/rabbit/android/pod/upload/LaunchUploadPhotoOnDeliveryShimInteractor.kt).

```
{
    "imageType": PHOTO_ON_DELIVERY | CUSTOMER_SIGNATURE | BUSINESS_HOURS,
    "imageContentType": image/jpeg | image/png,
    "photoId": "Id used to load image data",
    "photoMetadataId": "Id used to load image meta data",
    "stopId": "Stop Id",
    "substopAddressId": "Address Id",
    "substopCount": 1,
    "transporterId": "Transporter Id",
    "contractIds": "List of Contract Ids",
    "trackingIds": "List of scannable Ids",
    "isRoarImage": Boolean,
    "isSimultaneousDelivery": false,
    "isUsingV2UploadImageRequestModel": true,
    "instacheckResult": {
        "instacheckModelScore": "0.768",
        "instacheckModelDecision": "pass",
        "instacheckModelThreshold": "0.99",
        "instacheckModelLatency": "143",
        "driverFeedback": null,
        "instacheckRetakeCount": "2",
        "modelVersion": "1.3"
    }
}
```

-----

## Output

Response is always successful.  Errors reported through metrics

-----
