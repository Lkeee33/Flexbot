package com.amazon.rabbit.pickup.statemachine;

import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ShouldLaunchPickupWorkflowStateMachine.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/statemachine/ShouldLaunchPickupWorkflowStateMachine;", "", "evaluatePickupStop", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "shouldLaunchPickupWorkflow", "", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ShouldLaunchPickupWorkflowStateMachine {
    void evaluatePickupStop(Stop stop);

    Object shouldLaunchPickupWorkflow(Stop stop, Continuation<? super Boolean> continuation);
}
