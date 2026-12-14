package com.amazon.rabbit.android.returntostation;

import android.content.Context;
import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnsStateMachineCompletionManager.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/returntostation/ReturnsStateMachineCompletionManager;", "", "executeCompletionForStop", "", "context", "Landroid/content/Context;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnsStateMachineCompletionManager {
    void executeCompletionForStop(Context context, Stop stop);
}
