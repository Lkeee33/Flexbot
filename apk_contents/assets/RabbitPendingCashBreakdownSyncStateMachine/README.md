# RabbitPendingCashBreakdownSyncStateMachine

This is a copy of RabbitPendingCashSyncStateMachine, with the MessageBus topic replaced to be the breakdown topic.

As the original Sync state machine might still be running when the user requests the breakdown, we will need a new state machine for it, as two instances of the same state machine cannot be running at the same time.
