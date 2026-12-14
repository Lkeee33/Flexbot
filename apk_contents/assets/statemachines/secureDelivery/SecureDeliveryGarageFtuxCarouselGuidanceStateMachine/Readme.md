# SecureDeliveryGarageFtuxCarouselGuidanceStateMachine

The StateMachine is used to present Carousel based Guidance for Garage Delivery.

This state machine currently invokes **rabbit:securedelivery:GetSecureDeliveryGarageCarouselGuidanceLaunchRequestTask** to construct the carousel guidance request. It utilizes **NaviGuidanceIngress** to display the Carousel for secure delivery. For secure pickup it uses a locally stored preference count to determine if FTUX needs to be shown.

-----

## Input
* **stopId** is used for metrics.
* **addressId** is used for metrics.
* **workflowType** used to determine type of FTUX to be shown

```
stopId: String,
addressId: String,
workflowType: String,
```

-----
