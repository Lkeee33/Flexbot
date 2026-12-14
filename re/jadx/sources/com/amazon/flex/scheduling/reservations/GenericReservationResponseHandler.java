package com.amazon.flex.scheduling.reservations;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.data.schedule.failures.ReservationFailure;
import com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler;
import com.amazon.flex.scheduling.ui.alerts.SchedulingAlert;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericReservationResponseHandler.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/GenericReservationResponseHandler;", "Lcom/amazon/flex/scheduling/ui/alerts/ResponseAlertHandler;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "onSuccess", "Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", "onFailure", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class GenericReservationResponseHandler implements ResponseAlertHandler<ReservationFailure> {
    public static final int $stable = 0;

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public SchedulingAlert onFailure(ReservationFailure failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failure instanceof ReservationFailure.ConnectivityError) {
            return new SchedulingAlert(Integer.valueOf(R.string.scheduling_notification_no_network_title), R.string.scheduling_notification_no_network, null, null, 12, null);
        }
        if (failure instanceof ReservationFailure.BadRequest) {
            return new SchedulingAlert(Integer.valueOf(R.string.scheduling_notification_bad_request_title), R.string.scheduling_notification_bad_request, null, null, 12, null);
        }
        return failure instanceof ReservationFailure.ServiceError ? new SchedulingAlert(Integer.valueOf(R.string.scheduling_notification_service_error_generic_title), R.string.scheduling_notification_service_error_generic_label, null, null, 12, null) : new SchedulingAlert(null, R.string.scheduling_notification_generic_error, null, null, 13, null);
    }

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public /* bridge */ SchedulingAlert onInfo() {
        return super.onInfo();
    }

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public SchedulingAlert onSuccess() {
        return null;
    }
}
