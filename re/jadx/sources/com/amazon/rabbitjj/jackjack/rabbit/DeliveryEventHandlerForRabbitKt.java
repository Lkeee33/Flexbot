package com.amazon.rabbitjj.jackjack.rabbit;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopExecutionStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeliveryEventHandlerForRabbit.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"isAvailableOrInProgress", "", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DeliveryEventHandlerForRabbitKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailableOrInProgress(Stop stop) {
        return stop.getStopExecutionStatus() == StopExecutionStatus.AVAILABLE || stop.getStopExecutionStatus() == StopExecutionStatus.IN_PROGRESS;
    }
}
