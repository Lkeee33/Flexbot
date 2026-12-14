# Photo On Delivery State Machine V2

The Photo on Delivery state machine encompasses the core photo of delivery workflow. This is an updated version of the original Photo on Delivery state machine where the fulfillment data has been decoupled from state machine inputs. The state machine:

* Takes a photo
* If enabled, runs an ML model to detect if the photo is considered egregious
* Displays a "softblock" screen if the photo is considered egregious

Photo confirmation no longer exists in this version.

-----

## Workflow Diagram
![POD State Machine Diagram](https://drive.corp.amazon.com/view/nalsen@/testing/SM/POD-StateMachine-Diagram.png)

## Screenshots

Take Photo
----|----
![Take photo on delivery](https://drive.corp.amazon.com/view/hokristi@/Images/TakePhoto.gif)

-----

## Input
* **stopId** is used for metrics and as the identifier for photo storage into the File system.
* **addressId** is used for metrics and help options.
* **isAttended** boolean flag indicating whether or not the selected reason code is attended.
* **selectedReasonCode** optional fulfillment or transport object reason used in SPSS metadata, determines reticle size, as well as if instacheck for photo on mail slot and delivery box are enabled (POMD).
* **contractIds** is used for metrics and help menu options.
* **scannableIds** is used for metrics and help menu options.
* **substopKeys** is used for metrics.
* **imageType** must be a TakePhotoImageType. Used in POD metadata and metrics.
* **transporterId** expected input for two Instacheck child state machines.
* **orderId** is used for help menu options. Following legacy, provide the order id from the first tr or workflow construct.
* **workflowType** the kind of POD workflow requested.
* **featureFlags** mappings of all feature flags that POD and its child state machines would use. This includes instacheck feature flags.
  * isInstacheckEnabled
  * isEgregiousDeliveryModelEnabledForSimultaneousDeliveries
  * isEgregiousDeliverySoftblockEnabledForSimultaneousDeliveries
  * isInstacheckSoftblockEnabledForSimultaneousDeliveries
  * isEgregiousDeliveryModelEnabledForMailSlotDeliveries
  * isEgregiousDeliverySoftblockEnabledForMailSlotDeliveries
  * isBodhiModelEnabled
  * isBodhiModelSoftblockEnabled
* **instacheckPhotoFeedbackOverrideOptions** *List<{reasonCode, displayText}>* override-reason options shown in a radio list when a photo is egregious. Each option has a caller-defined `reasonCode` and an already-localized `displayText`.
* **instacheckPhotoFeedbackOverrideQuestionText** *String* already-localized question shown above the override-reason radio list (e.g. "Why is the delivery correct?").
* **instacheckPhotoFeedbackOverrideContinueButtonText** *String* already-localized text for the primary button on the reason selection screen (e.g. "Continue delivery").
* **useInAppChat** boolean flag to determine whether text customer help option opens in app chat or uses legacy contact methods.
* **helpOptionGroup** expected input for an Instacheck child state machine's help options, SECURE (for Amazon Key) or STANDARD.
* **instacheck** wrapper around the threshold used for the egregious model
  * egregiousModelThreshold
* **programType** must be a non-null, non-blank String. Used in POD metadata and metrics. Use the tr client id or `SHIP_WITH_AMAZON` if at least one package is SWA.
* **placeId** optional place id of the address associated with the POD, used in POD metadata. PhotoUpload state machine may overwrite this value.
* **isSimultaneousDelivery** boolean flag to indicate whether or not the delivery included more than one customer.
* **stopBundle** the fulfillment based StopBundle model required by Project Roadrunner that we hope to delete.
* **autoReasonSelectionContract** optional AutoReasonSelectionContract if Project RoadRunner or POD Guidance Images are enabled.
* **mapsToolbarContract** optional MapsToolbarContract if the maps subheader with address and a button to launch WayfindingSelection should be visible.

-----

## Output

Success

```
{
  "podTaken": true,
  "photoId": "photo-id",
  "photoMetadataId": "photo-metadata-id"
}
```

Failure/Not Eligible

```
{
  "podTaken": false
}
```

Workflow Type values

```
PACKAGING_REMOVAL, // Deprecated
STANDARD_DELIVERY,
DEFAULT
```

-----

## Sample Launch State

```

Please refer to the input section for the most up to date information.

"LaunchPhotoOnDelivery": {
  "Type": "Task",
  "Parameters": {
    "stateMachineName": "PhotoOnDeliveryStateMachineV2",
    "stateMachineInput": {
      "isLegacyFlow": true,
      "stopId": "sample stop id",
      "addressId": "sample address id",
      "selectedReasonCode": "DELIVERED_TO_DOORSTEP",
      "trIds": ["sample tr id"],
      "scannableIds": ["sample sacannable id"],
      "substopKeys": ["sample substop key"],
      "orderId": "order id",
      "featureFlags": "$.featureFlags",
      "workflowType": "DEFAULT"
    }
  },
  "ResultPath": "$.photoOnDelivery",
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Next": "SomeNextState"
}
```
