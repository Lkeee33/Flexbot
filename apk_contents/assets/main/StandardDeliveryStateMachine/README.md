# Standard Delivery State Machine

Owner: DQ/Spyder

---
Standard delivery is a regular delivery with supplemental workflows common to all or most marketplaces; generally speaking, this includes age verified delivery, photo on delivery, recipient name, and signature. This state machine is a Fulfillment state machine that can be launched by the stop execution state machine and therefore cannot have its own customized inputs or outputs.

This state machine includes the following UI states:

* `SelectReason` state - The SelectReason screen is used to select the delivery reason during a standard delivery workflow. 
* `ReviewSummary` state - The screen represented in the standard delivery flow is meant to be a default or common screen to deliveries that do not have specialized workflows.

-----

## Screenshots

TODO

-----

## Input 

```
{
  "metadata": {
    "transporterInfo": {
      "directedId": "amzn.asdfjlkasdjf.ALKJDFLALKUEAFHLJDRFJLAKDJF"
    }
  },
  "models": {
    "substops": [ ... ],
    "addresses": [ ... ],
    "fulfillments": [ ... ],
    "packages": [ ... ],
    "constraints": [ ... ]
  }
}
```
-----

## Output

```
updatedFulfillments: Map<String, FulfillmentUpdate> 
```

-----