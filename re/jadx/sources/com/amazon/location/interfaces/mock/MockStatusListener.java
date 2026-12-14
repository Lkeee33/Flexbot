package com.amazon.location.interfaces.mock;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MockStatusListener.kt */
/* JADX INFO: loaded from: classes25.dex */
@Deprecated
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/mock/MockStatusListener;", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusListener;", "onMockLocationStatusChanged", "", "isMockingEnabled", "", "mockStatus", "Lcom/amazon/location/interfaces/mock/MockStatus;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MockStatusListener extends LocationSystemStatusListener {
    @Override // com.amazon.location.interfaces.mock.LocationSystemStatusListener
    default void onMockLocationStatusChanged(MockStatus mockStatus) {
        Intrinsics.checkNotNullParameter(mockStatus, "mockStatus");
        onMockLocationStatusChanged(mockStatus == MockStatus.MOCKED);
    }

    void onMockLocationStatusChanged(boolean isMockingEnabled);
}
