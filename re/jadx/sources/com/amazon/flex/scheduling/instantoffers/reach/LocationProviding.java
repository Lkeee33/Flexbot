package com.amazon.flex.scheduling.instantoffers.reach;

import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: LocationProviding.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u000fH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationProviding;", "", "lastFix", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationFix;", "getLastFix", "()Lkotlinx/coroutines/flow/StateFlow;", "accessChanges", "Lkotlinx/coroutines/flow/Flow;", "", "getAccessChanges", "()Lkotlinx/coroutines/flow/Flow;", "startUpdates", "stopUpdates", "readAccess", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationAccessState;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationProviding {
    Flow<Unit> getAccessChanges();

    StateFlow<LocationFix> getLastFix();

    LocationAccessState readAccess();

    void startUpdates();

    void stopUpdates();
}
