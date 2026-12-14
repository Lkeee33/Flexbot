# Unable to Take Photo State Machine V2

Unable to Take Photo state machine is an auxiliary state machine for the Photo of Delivery experience. This is an updated version of the original Unable to Take Photo state machine where the fulfillment data has been decoupled from state machine inputs. It encompasses a one screen workflow wherein the user may describe why they are unable to take a photo of delivery. This workflow is also dubbed "bypass photo." The user input is recorded within in a metric , therefore there is no output from this state machine. If a POD image has been taken, this state machine will also delete it.

This state machine does not launch a child state machine.

-----

## Screenshots

![Unable to take photo of delivery](https://drive.corp.amazon.com/view/hokristi@/Images/UnableToTakePhoto.gif)

-----

## Input
* **stopId** is used for metrics.
* **trIds:** An array of transport request IDs which are recorded using the `TRANSPORT_REQUEST_ID` field in the `user_selected_unabletotakephoto` metric event. This field is batched meaning that if there are more than 200 characters of TR IDs (including commas), the app will record duplicate metric events for the remaining batches of TR IDs until there are none left.
* **scannableIds:** An array of scannable IDs which are recorded using the SCANNABLE_ID field in the user_selected_unabletotakephoto metric event. These are not batched so only the first 200 characters of scannable IDs will be recorded - the rest will be dropped.
* **photoId:** is used to delete POD image if present
* **photoMetadataId** is used to delete POD metadata if present
* **unableToTakePhotoConfigType** (optional): The config type to use for the unable to take photo options screen. Defaults to `UNABLE_TO_TAKE_PHOTO` if not provided. Valid values are:
    * `UNABLE_TO_TAKE_PHOTO` (standard bypass reasons)
    * `UNABLE_TO_TAKE_EXCEPTION_PHOTO` (exception photo bypass reasons)
    * `UNABLE_TO_TAKE_PICKUP_PHOTO` (pickup bypass reasons: the standard list without "customer left with the package", which does not apply to a pickup)

    Each value must be registered on both platforms before it can be passed here: on Android in `SelectSingleOptionConfigType` (RabbitAndroidApp), on iOS in `SelectSingleOptionConfigType` (RabbitiOSReasonCodes). An unregistered value fails to deserialize at runtime.

```
"stopId.$": "$.stopId",
"trIds.$": "$.trIds",
"scannableIds.$": "$.scannableIds",
"photoId.$": "$.photoId.id",
"photoMetadataId.$": "$.photoId.metadataId",
"unableToTakePhotoConfigType": "UNABLE_TO_TAKE_PHOTO"
```

-----

## Output

```
{}
```
-----

## Sample Aspect

```
{
  "Type": "HelpMenu",
  "Items": [
        {
          "TitleKey": "helpMenuUnableToTakePhotoTitle",
          "CaptionKey": "helpMenuUnableToTakePhotoCaption",
          "Priority": 3.0,
          "RestartOnResume": true,
          "UseOwnNavigationStack": true,
          "Resources": [
            {
              "ResourceType": "StateMachine",
              "UID": "UnableToTakePhotoStateMachineV2",
              "Parameters": {
                "stopId.$": "$.stopId",
                "trIds.$": "$.trIds",
                "scannableIds.$": "$.scannableIds",
                "workflowType.$": "$.workflowType",
                "unableToTakePhotoConfigType": "UNABLE_TO_TAKE_PHOTO",
                "photoId.$": "$.photoId.id",
                "photoMetadataId.$": "$.photoId.metadataId"
              },
              "Output": "$.helpMenu"
            }
          ]
        }
      ]
}
