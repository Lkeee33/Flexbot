package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: LocalRoutePauseStateMachineBundles.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/LocalRoutePauseStateMachineBundles;", "Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/BaseLocalStopExecutionStateMachineBundle;", "<init>", "()V", "getLocalStateMachineBundles", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRoutePauseStateMachineBundles extends BaseLocalStopExecutionStateMachineBundle {
    public static final String REFRESH_ITINERARY_SM_V3_ROUTE_PAUSE = "RabbitStopExecutionRefreshItineraryStateMachineV3RoutePause";
    public static final String ROUTE_PAUSE_LAUNCH_PARALLEL_STATE_MACHINE = "RabbitRoutePauseLaunchParallelStateMachine";

    @Inject
    public LocalRoutePauseStateMachineBundles() {
    }

    @Override // com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle
    public List<LocalStateMachineBundle> getLocalStateMachineBundles() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(ROUTE_PAUSE_LAUNCH_PARALLEL_STATE_MACHINE, getStateMachinePath$RabbitAndroidOnRoad_release(ROUTE_PAUSE_LAUNCH_PARALLEL_STATE_MACHINE), null, null, 12, null), new LocalStateMachineBundle(REFRESH_ITINERARY_SM_V3_ROUTE_PAUSE, getStateMachinePath$RabbitAndroidOnRoad_release(REFRESH_ITINERARY_SM_V3_ROUTE_PAUSE), getAspectsFilePath$RabbitAndroidOnRoad_release(REFRESH_ITINERARY_SM_V3_ROUTE_PAUSE), null, 8, null)});
    }
}
