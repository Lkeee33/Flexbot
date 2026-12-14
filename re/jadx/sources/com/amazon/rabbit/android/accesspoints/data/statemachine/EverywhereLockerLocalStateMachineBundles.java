package com.amazon.rabbit.android.accesspoints.data.statemachine;

import com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine.GetNextFulfillmentStateMachineInteractorKt;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: EverywhereLockerLocalStateMachineBundles.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/statemachine/EverywhereLockerLocalStateMachineBundles;", "", "<init>", "()V", "ELOCKER_LOCAL_SM_BUNDLES", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EverywhereLockerLocalStateMachineBundles {
    public static final EverywhereLockerLocalStateMachineBundles INSTANCE = new EverywhereLockerLocalStateMachineBundles();
    public static final List<LocalStateMachineBundle> ELOCKER_LOCAL_SM_BUNDLES = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(GetNextFulfillmentStateMachineInteractorKt.EVERYWHERE_LOCKER_STATE_MACHINE_NAME, "statemachines/elocker/workflow/statemachine.json", "statemachines/elocker/workflow/aspects.json", null, 8, null), new LocalStateMachineBundle("ELockerOpenSlotHandlerStateMachineV5", "statemachines/elocker/openslothandler/statemachine.json", "statemachines/elocker/openslothandler/aspects.json", null, 8, null), new LocalStateMachineBundle("ELockerReturnPackagesStateMachineV2", "statemachines/elocker/ELockerReturnPackagesStateMachineV2/statemachine.json", "statemachines/elocker/ELockerReturnPackagesStateMachineV2/aspects.json", null, 8, null)});

    private EverywhereLockerLocalStateMachineBundles() {
    }
}
