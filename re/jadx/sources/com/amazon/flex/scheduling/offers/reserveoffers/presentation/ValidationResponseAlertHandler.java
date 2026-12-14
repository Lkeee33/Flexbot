package com.amazon.flex.scheduling.offers.reserveoffers.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler;
import com.amazon.flex.scheduling.ui.alerts.SchedulingAlert;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationResponseAlertHandler.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/presentation/ValidationResponseAlertHandler;", "Lcom/amazon/flex/scheduling/ui/alerts/ResponseAlertHandler;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "<init>", "()V", "onFailure", "Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "onSuccess", "onInfo", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationResponseAlertHandler implements ResponseAlertHandler<DataFailure> {
    public static final int $stable = 0;

    @Inject
    public ValidationResponseAlertHandler() {
    }

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public SchedulingAlert onFailure(DataFailure failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        return new SchedulingAlert(Integer.valueOf(R.string.fsk_validation_failed_title_message), R.string.fsk_validation_failed_generic_description_message, null, null, 12, null);
    }

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public SchedulingAlert onInfo() {
        return new SchedulingAlert(Integer.valueOf(R.string.fsk_validation_success_title_message), R.string.fsk_validation_success_description_message, null, null, 12, null);
    }

    @Override // com.amazon.flex.scheduling.ui.alerts.ResponseAlertHandler
    public SchedulingAlert onSuccess() {
        return null;
    }
}
