# Gallery State Machine
The Gallery State Machine provisions the UI workflow to display polaroid gallery views. The state machine will check the gallery mode to determine whether to display a single image view or a gallery view. If the gallery mode has a value of "SINGLE_IMAGE", this state machine will first transform the photo from gallery model to photo model and show a single image view first. Exit the state machine or go to gallery view based on the user's click action. If the gallery mode has some other value ("GALLERY"), it will display the gallery view. Exit the state machine or display the single image according to the click position from the gallery model based on the user's click action. At this time, the state machine:

* Display Single Image with Click Action
* Display Gallery with Click Action

This state machine currently does not launch a child state machine. 

-----

## Workflow Diagram
![Gallery State Machine Diagram](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/Gallery-StateMachine-Diagram.png)

## Screenshots

Polaroid Gallery Screens | Polaroid Gallery Ingress Points
----|----
![Polaroid Gallery Screens](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/GalleryScreen-1.jpeg) | ![Polaroid Gallery Ingress Points](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/GalleryIngressPoints-1.jpeg)|
![](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/GalleryScreen-2.jpeg) |![](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/GalleryIngressPoints-2.jpeg)|
|![](https://drive.corp.amazon.com/view/kkyingg@/GalleryStateMachine/GalleryIngressPoints-3.jpeg)

-----

## Input
* **addressId** is used for metrics.
* **stopId** is used for metrics.
* **galleryLoadedFrom:** is used for metrics and to indicate the source that the gallery loaded from.
* **photoAttributeType** is used for metircs and to indicate the photo type which can be used to categorize photos in gallery view.
* **galleryMode** is used as an identifier to determine whether it should display single image or gallery as the next state. 
* **position:** is used to indicate the index of the photoModel for photoList in the gallery Model.
* **galleryModels** is a model that store information about displayText, photoList and stopId.

```
addressId: String,
stopId: String,
galleryLoadedFrom: String,
photoAttributeType: String,
galleryMode: String,
position: Int,
galleryModels: List<GalleryModel>

```

-----

## Output

Not available

-----

## Sample Launch State
```
"LaunchGalleryStateMachine": {
  "Type": "Task",
  "Parameters": {
    "stateMachineName": "GalleryStateMachine",
    "stateMachineInput": {    
      addressId: "sample address id",
      stopId:  "sample stop id",
      galleryLoadedFrom: "sample gallery loaded from",
      photoAttributeType: "sample photo attribute type",
      galleryMode: "sample gallery mode",
      position: "sample position",
      galleryModels: ["sample gallery model"]
    }
  },
  "ResultPath": "$.galleryResult",
  "Resource": "rabbit:platform:StateMachineLaunchTask",
  "Next": "SomeNextState"
}
```
