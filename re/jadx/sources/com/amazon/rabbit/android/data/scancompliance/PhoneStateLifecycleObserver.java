package com.amazon.rabbit.android.data.scancompliance;

import android.telephony.TelephonyManager;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver;
import com.amazon.rabbit.android.data.sync.MemoryPressureEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneStateLifecycleObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/scancompliance/PhoneStateLifecycleObserver;", "Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventObserver;", "telephonyManager", "Landroid/telephony/TelephonyManager;", "phoneStateListener", "Lcom/amazon/rabbit/android/data/scancompliance/RabbitPhoneStateDispatcher;", "<init>", "(Landroid/telephony/TelephonyManager;Lcom/amazon/rabbit/android/data/scancompliance/RabbitPhoneStateDispatcher;)V", "onLogin", "", "onLogout", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneStateLifecycleObserver implements DataLifecycleEventObserver {
    public static final int $stable = 8;
    private final RabbitPhoneStateDispatcher phoneStateListener;
    private final TelephonyManager telephonyManager;

    @Inject
    public PhoneStateLifecycleObserver(TelephonyManager telephonyManager, RabbitPhoneStateDispatcher phoneStateListener) {
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(phoneStateListener, "phoneStateListener");
        this.telephonyManager = telephonyManager;
        this.phoneStateListener = phoneStateListener;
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
    public void onLogin() {
        this.telephonyManager.listen(this.phoneStateListener, 32);
    }

    @Override // com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver
    public void onLogout() {
        this.telephonyManager.listen(this.phoneStateListener, 0);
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
    public /* bridge */ void onOnDuty() {
        super.onOnDuty();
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
