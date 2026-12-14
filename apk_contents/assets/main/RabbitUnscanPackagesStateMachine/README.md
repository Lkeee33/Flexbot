# Unscan Package State Machine

 - This statemachine allows the user to unscan packages during the lasthundredyards scan flow. This state machine is launched as result of selecting `Unscan packages` from the help menu options.
 - TODO DREXOR-6925 Create TaskHandler 
 - TODO DREXOR 6925 Add Screenshots
 
 Owner: Oreo
 
 ## Input
 ```
 {
     stop: StopBundle // Current stop being executed
 }
 
 ## Output
 ```
 {
     scannableId: Set<String> // Scannable ids of packages that were unscanned
 }
