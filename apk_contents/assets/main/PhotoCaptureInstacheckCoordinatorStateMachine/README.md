# Photo Capture Instacheck Coordinator State Machine

Owner: DQ/Spyder

---

A parallel-state SM that launches `PhotoCaptureStateMachine` and
`InstacheckLoadModelStateMachine` in parallel. This is the RPC (Reusable
Photo Component) counterpart of `PODInstacheckCoordinatorStateMachine` and
lets any RPC caller opt in to Bodhi ML-based photo feedback.

The Instacheck model load runs in the background so the model is ready by
the time the user captures a photo. The coordinator forwards the
`PhotoCaptureStateMachine` result as its own output.

The model is released however the parallel state exits. Inference happens
inside `PhotoCaptureStateMachine` — i.e. inside the parallel state — so the
model is done being used once that state exits.

* **Success path**: the `CleanUpInstacheckModel` state, which runs
  `rabbit:instacheck:EgregiousDeliveryCleanUpModelTask` between the parallel
  state and `ForwardResult`. It catches `States.ALL` and continues to
  `ForwardResult`, so a failed release cannot fail the workflow and discard a
  photo the driver already captured. The `Catch` sets `ResultPath` to
  `$.cleanUpError` deliberately — a `Catch` with no `ResultPath` replaces the
  whole state input, which would wipe the `$.parallelStateResult` that
  `ForwardResult` reads.
* **Non-success paths**: `aspects.json` binds
  `rabbit:instacheck:CleanUpInstacheckModelAspect` to
  `LaunchPhotoCaptureAndLoadInstacheckModel` at `AfterError`. These cannot be
  covered by a state — a back press from a caller that leaves
  `emitBackPressResult` false raises a `StateMachineRedirectException`, which
  extends `CancellationException` and is rethrown before any ASL `Catch` is
  consulted.

Release is best-effort and the aspect swallows its own errors, so a failure to
release can never discard a captured photo.

Because this coordinator is the only thing that loads the model for RPC
callers, it also has to be the thing that releases it; otherwise the model
stays resident in `ModelDataHandlerCache` for the rest of the app lifecycle.
Note this means a caller that launches the coordinator once per photo reloads
the model per photo, which is intentional: the load is hidden behind the
camera UI, and bounded memory is preferred over a warm cache.

Using this coordinator is itself the opt-in to ML photo feedback — the
coordinator hardcodes `isMLPhotoFeedbackEnabled=true` into the input it
forwards to `PhotoCaptureStateMachine`, and hardcodes
`isBodhiModelEnabled=true` in the `InstacheckLoadModelStateMachine` input.
Callers that don't want ML feedback should launch
`PhotoCaptureStateMachine` directly.

-----

## Input

All inputs accepted by `PhotoCaptureStateMachine` are accepted and
forwarded to it as-is. See `PhotoCaptureStateMachine/README.md` for the
full set of inputs (capture configuration plus ML feedback inputs:
labels, thresholds, copy overrides, etc.). The coordinator additionally
reads:

* **stopId**: *String* used by `InstacheckLoadModelStateMachine` for
  metrics and model caching.

## Output

Identical to `PhotoCaptureStateMachine`'s output (the first branch of the
parallel state is forwarded).
