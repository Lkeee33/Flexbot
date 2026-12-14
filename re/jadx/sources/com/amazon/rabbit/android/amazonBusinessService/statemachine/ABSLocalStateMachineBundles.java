package com.amazon.rabbit.android.amazonBusinessService.statemachine;

import com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine.GetNextFulfillmentStateMachineInteractorKt;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: ABSLocalStateMachineBundles.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/amazonBusinessService/statemachine/ABSLocalStateMachineBundles;", "", "<init>", "()V", "ABS_LOCAL_STATE_MACHINE_BUNDLES", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ABSLocalStateMachineBundles {
    public static final ABSLocalStateMachineBundles INSTANCE = new ABSLocalStateMachineBundles();
    public static final List<LocalStateMachineBundle> ABS_LOCAL_STATE_MACHINE_BUNDLES = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(GetNextFulfillmentStateMachineInteractorKt.INVENTORY_REPLENISHMENT_STATE_MACHINE_NAME, "statemachines/amazonBusinessService/replenishmentServiceWorkflowSubstopSelectionStateMachine/statemachine.json", "statemachines/amazonBusinessService/replenishmentServiceWorkflowSubstopSelectionStateMachine/aspects.json", null, 8, null), new LocalStateMachineBundle("ReplenishmentServiceWorkflowStateMachine", "statemachines/amazonBusinessService/replenishmentServiceWorkflowStateMachine/statemachine.json", "statemachines/amazonBusinessService/replenishmentServiceWorkflowStateMachine/aspects.json", null, 8, null), new LocalStateMachineBundle("ReplenishmentServiceCancelAppointmentStateMachine", "statemachines/amazonBusinessService/replenishmentServiceCancelAppointmentStateMachine/statemachine.json", "statemachines/amazonBusinessService/replenishmentServiceCancelAppointmentStateMachine/aspects.json", null, 8, null)});

    private ABSLocalStateMachineBundles() {
    }
}
