package com.amazon.rabbit.android.presentation.itinerary.transparency;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver;
import com.amazon.rabbit.android.data.sync.MemoryPressureEvent;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeatureMetricLifecycleObserver.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/transparency/FeatureMetricLifecycleObserver;", "Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventObserver;", "<init>", "()V", "onOnDuty", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FeatureMetricLifecycleObserver implements DataLifecycleEventObserver {
    public static final int $stable = 0;

    @Inject
    public FeatureMetricLifecycleObserver() {
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onAppInitialized() {
        super.onAppInitialized();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onClearCache() {
        super.onClearCache();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onDeregister() {
        super.onDeregister();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onLogin() {
        super.onLogin();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onLogout() {
        super.onLogout();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onMemoryPressure(MemoryPressureEvent memoryPressureEvent) {
        super.onMemoryPressure(memoryPressureEvent);
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onOffDuty() {
        super.onOffDuty();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public void onOnDuty() {
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onSwitchDevices() {
        super.onSwitchDevices();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onTransporterIdChange() {
        super.onTransporterIdChange();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onUserInactive() {
        super.onUserInactive();
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public /* bridge */ void onWipe() {
        super.onWipe();
    }
}
