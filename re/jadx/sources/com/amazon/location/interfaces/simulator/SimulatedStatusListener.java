package com.amazon.location.interfaces.simulator;

import com.amazon.location.interfaces.mock.MockStatusListener;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: SimulatedStatusListener.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/simulator/SimulatedStatusListener;", "Lcom/amazon/location/interfaces/mock/MockStatusListener;", "onSimulatedLocationStatusChanged", "", "isSimulatingEnabled", "", "onMockLocationStatusChanged", "isMockingEnabled", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SimulatedStatusListener extends MockStatusListener {
    @Override // com.amazon.location.interfaces.mock.MockStatusListener
    @Deprecated
    default void onMockLocationStatusChanged(boolean isMockingEnabled) {
    }

    void onSimulatedLocationStatusChanged(boolean isSimulatingEnabled);
}
