package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: LocalRainierStateMachineBundles.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/LocalRainierStateMachineBundles;", "Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/BaseLocalStopExecutionStateMachineBundle;", "<init>", "()V", "rainierStateMachines", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "getLocalStateMachineBundles", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRainierStateMachineBundles extends BaseLocalStopExecutionStateMachineBundle {
    public static final String CASU_STATE_MACHINE_V5 = "RabbitStopExecutionConsolidateAndSaveUpdatesStateMachineV5";
    public static final String LHY_STATE_MACHINE_V5 = "RabbitLastHundredYardsStateMachineV5";
    public static final String LHY_STATE_MACHINE_V6 = "RabbitLastHundredYardsStateMachineV6";
    public static final String MANUAL_GROUPING_STATE_MACHINE = "RabbitManualGroupingStateMachine";
    public static final String NAVIGATION_STATE_MACHINE_V4 = "RabbitNavigationStateMachineV4";
    public static final String STOP_EXECUTION_FILTER_SELECTED_DATA_STATE_MACHINE_V3 = "RabbitStopExecutionFilterSelectedFulfillmentDataStateMachineV3";
    public static final String STOP_EXECUTION_REFRESH_LOCAL_ITINERARY_STATE_MACHINE = "RabbitStopExecutionRefreshLocalItineraryStateMachine";
    public static final String STOP_EXECUTION_STATE_MACHINE_V7 = "RabbitStopExecutionStateMachineV7";
    private final List<LocalStateMachineBundle> rainierStateMachines = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(LHY_STATE_MACHINE_V5, getStateMachinePath$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V5), getAspectsFilePath$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V5), getAspectFilesMap$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V5)), new LocalStateMachineBundle(LHY_STATE_MACHINE_V6, getStateMachinePath$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V6), getAspectsFilePath$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V6), getAspectFilesMap$RabbitAndroidOnRoad_release(LHY_STATE_MACHINE_V6)), new LocalStateMachineBundle(MANUAL_GROUPING_STATE_MACHINE, getStateMachinePath$RabbitAndroidOnRoad_release(MANUAL_GROUPING_STATE_MACHINE), getAspectsFilePath$RabbitAndroidOnRoad_release(MANUAL_GROUPING_STATE_MACHINE), null, 8, null), new LocalStateMachineBundle(CASU_STATE_MACHINE_V5, getStateMachinePath$RabbitAndroidOnRoad_release(CASU_STATE_MACHINE_V5), null, null, 12, null), new LocalStateMachineBundle(STOP_EXECUTION_FILTER_SELECTED_DATA_STATE_MACHINE_V3, getStateMachinePath$RabbitAndroidOnRoad_release(STOP_EXECUTION_FILTER_SELECTED_DATA_STATE_MACHINE_V3), null, null, 12, null), new LocalStateMachineBundle(STOP_EXECUTION_REFRESH_LOCAL_ITINERARY_STATE_MACHINE, getStateMachinePath$RabbitAndroidOnRoad_release(STOP_EXECUTION_REFRESH_LOCAL_ITINERARY_STATE_MACHINE), null, null, 12, null), new LocalStateMachineBundle(STOP_EXECUTION_STATE_MACHINE_V7, getStateMachinePath$RabbitAndroidOnRoad_release(STOP_EXECUTION_STATE_MACHINE_V7), getAspectsFilePath$RabbitAndroidOnRoad_release(STOP_EXECUTION_STATE_MACHINE_V7), getAspectFilesMap$RabbitAndroidOnRoad_release(STOP_EXECUTION_STATE_MACHINE_V7)), new LocalStateMachineBundle(NAVIGATION_STATE_MACHINE_V4, getStateMachinePath$RabbitAndroidOnRoad_release(NAVIGATION_STATE_MACHINE_V4), getAspectsFilePath$RabbitAndroidOnRoad_release(NAVIGATION_STATE_MACHINE_V4), getAspectFilesMap$RabbitAndroidOnRoad_release(NAVIGATION_STATE_MACHINE_V4))});

    @Inject
    public LocalRainierStateMachineBundles() {
    }

    @Override // com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle
    public List<LocalStateMachineBundle> getLocalStateMachineBundles() {
        return this.rainierStateMachines;
    }
}
