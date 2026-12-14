package com.amazon.rabbit.blackbox.impl.internal;

import com.amazon.rabbit.android.data.deg.ItinerarySyncManager;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.sync.DataSyncFailedException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItinerarySyncManagerWrapper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/internal/ItinerarySyncManagerWrapper;", "Lcom/amazon/rabbit/blackbox/impl/internal/ItineraryRefreshTrigger;", "itinerarySyncManager", "Lcom/amazon/rabbit/android/data/deg/ItinerarySyncManager;", "<init>", "(Lcom/amazon/rabbit/android/data/deg/ItinerarySyncManager;)V", "triggerRefresh", "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItinerarySyncManagerWrapper implements ItineraryRefreshTrigger {
    private final ItinerarySyncManager itinerarySyncManager;

    @Inject
    public ItinerarySyncManagerWrapper(ItinerarySyncManager itinerarySyncManager) {
        Intrinsics.checkNotNullParameter(itinerarySyncManager, "itinerarySyncManager");
        this.itinerarySyncManager = itinerarySyncManager;
    }

    @Override // com.amazon.rabbit.blackbox.impl.internal.ItineraryRefreshTrigger
    public void triggerRefresh() throws NetworkFailureException, DataSyncFailedException {
        this.itinerarySyncManager.syncItinerary(false);
    }
}
