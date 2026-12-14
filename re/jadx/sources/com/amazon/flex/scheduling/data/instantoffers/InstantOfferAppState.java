package com.amazon.flex.scheduling.data.instantoffers;

import com.amazon.flex.scheduling.data.instantoffers.model.RealTimeAvailabilityStatus;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstantOfferAppState.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferAppState;", "", "broadcastUsersAvailability", "", "realTimeAvailabilityStatus", "Lcom/amazon/flex/scheduling/data/instantoffers/model/RealTimeAvailabilityStatus;", "broadcastGetAvailabilityError", "dataFailure", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "broadcastSetAvailabilityError", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstantOfferAppState {
    void broadcastGetAvailabilityError(DataFailure dataFailure);

    void broadcastSetAvailabilityError(DataFailure dataFailure);

    void broadcastUsersAvailability(RealTimeAvailabilityStatus realTimeAvailabilityStatus);
}
