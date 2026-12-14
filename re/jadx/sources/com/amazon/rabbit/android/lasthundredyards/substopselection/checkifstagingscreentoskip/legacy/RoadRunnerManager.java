package com.amazon.rabbit.android.lasthundredyards.substopselection.checkifstagingscreentoskip.legacy;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RoadRunnerManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/legacy/RoadRunnerManager;", "", "shouldSkipStagingScreen", "Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/legacy/StagingSkipResult;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/legacy/CheckIfStagingScreenToSkipInput;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "shouldShowAutoReasonSelection", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RoadRunnerManager {

    /* JADX INFO: compiled from: RoadRunnerManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ StagingSkipResult shouldSkipStagingScreen$default(RoadRunnerManager roadRunnerManager, CheckIfStagingScreenToSkipInput checkIfStagingScreenToSkipInput, CoroutineScope coroutineScope, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldSkipStagingScreen");
        }
        if ((i2 & 2) != 0) {
            coroutineScope = null;
        }
        return roadRunnerManager.shouldSkipStagingScreen(checkIfStagingScreenToSkipInput, coroutineScope);
    }

    boolean shouldShowAutoReasonSelection(Stop stop);

    StagingSkipResult shouldSkipStagingScreen(CheckIfStagingScreenToSkipInput input, CoroutineScope coroutineScope);
}
