package com.amazon.flex.scheduling.ui.alerts;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingAlert.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/ui/alerts/ResponseAlertHandler;", ExifInterface.GPS_DIRECTION_TRUE, "", "onInfo", "Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", "onSuccess", "onFailure", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "(Ljava/lang/Object;)Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResponseAlertHandler<T> {

    /* JADX INFO: compiled from: SchedulingAlert.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T> SchedulingAlert onInfo(ResponseAlertHandler<T> responseAlertHandler) {
            return ResponseAlertHandler.super.onInfo();
        }
    }

    SchedulingAlert onFailure(T failure);

    default SchedulingAlert onInfo() {
        return null;
    }

    SchedulingAlert onSuccess();
}
