# Dog Hazard Feedback State Machine

Owner: Chihuly

Help menu option commonly available throughout stop execution, including LHY, reason selection, and stop summary. Selecting this help option triggers the Iris feedback flow. Within this flow, the driver can select a delivery stop in their itinerary and report a dog presence or injury for that address. If only dog presence is reported, a confirmation toast is displayed. If a dog injury is reported, or both injury and presence are reported, then the emergency modal is shown.

-----

## Screenshots

Contextual Menu | Dog Hazard Checklist | Confirmation Toast | Emergency Modal
----|----|----|----
![Contextual Menu](https://drive.corp.amazon.com/view/hamzasm@/Images/DogHazardFeedback/contextual_menu.png) | ![Dog Hazard Checklist](https://drive.corp.amazon.com/view/hamzasm@/Images/DogHazardFeedback/checklist.png) | ![Confirmation Toast](https://drive.corp.amazon.com/view/hamzasm@/Images/DogHazardFeedback/confirmation_toast.png) | ![Emergency Modal](https://drive.corp.amazon.com/view/hamzasm@/Images/DogHazardFeedback/emergency_modal.png)

-----

## Input

* **currentStopPrimaryKey** is the primary key for the current stop, and is used to fetch the current stop's address data

```
currentStopPrimaryKey: String?
```
-----

## Output

n/a

-----

## Sample Aspect
```
{
  "Type": "HelpMenu",
  "Items": [
    {
      "TitleKey": "help_options_report_dog_on_route",
      "Priority": 0.0,
      "RestartOnResume": false,
      "Resources": [
        {
          "ResourceType": "StateMachine",
          "UID": "RabbitDogHazardFeedbackStateMachine",
          "Parameters": {
            "currentStopPrimaryKey.$": "$.models.stop.stopId"
          }
        }
      ]
    }
  ]
}
```
