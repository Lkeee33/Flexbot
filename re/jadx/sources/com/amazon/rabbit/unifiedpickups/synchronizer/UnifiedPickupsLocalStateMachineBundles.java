package com.amazon.rabbit.unifiedpickups.synchronizer;

import com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine.GetNextFulfillmentStateMachineInteractorKt;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: UnifiedPickupsLocalStateMachineBundles.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/synchronizer/UnifiedPickupsLocalStateMachineBundles;", "", "<init>", "()V", "UNIFIED_PICKUPS_SM_BUNDLES", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnifiedPickupsLocalStateMachineBundles {
    public static final UnifiedPickupsLocalStateMachineBundles INSTANCE = new UnifiedPickupsLocalStateMachineBundles();
    public static final List<LocalStateMachineBundle> UNIFIED_PICKUPS_SM_BUNDLES = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(GetNextFulfillmentStateMachineInteractorKt.UNIFIED_PICKUPS_V2_STATE_MACHINE_NAME, "UnifiedPickupStateMachines/CustomerReturn/statemachineV2.json", "UnifiedPickupStateMachines/CustomerReturn/aspects.json", null, 8, null), new LocalStateMachineBundle("UnifiedPickupCustomerReturnExceptionOptionStateMachine", "UnifiedPickupStateMachines/CustomerReturnExceptionOption/statemachine.json", "UnifiedPickupStateMachines/CustomerReturnExceptionOption/aspects.json", null, 8, null), new LocalStateMachineBundle("UnifiedPickupMarkUnscannedStateMachine", "UnifiedPickupStateMachines/MarkUnscanned/statemachine.json", null, null, 12, null), new LocalStateMachineBundle("GenericInstructionComposingStateMachine", "UnifiedPickupStateMachines/GenericInstructionComposing/statemachine.json", null, null, 12, null)});

    private UnifiedPickupsLocalStateMachineBundles() {
    }
}
