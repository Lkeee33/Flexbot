package com.scandit.datacapture.core.internal.sdk.battery;

import android.content.IntentFilter;
import android.os.PowerManager;
import com.scandit.datacapture.core.source.BatterySavingMode;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements BatterySavingHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BatterySavingManager f6976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BatterySavingMode f6977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f6978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f6979d;

    public b(BatterySavingManager batterySavingManager) {
        Intrinsics.checkNotNullParameter(batterySavingManager, "batterySavingManager");
        this.f6976a = batterySavingManager;
        this.f6977b = BatterySavingMode.OFF;
        this.f6979d = new a(this);
    }

    public final boolean getShouldSaveBattery() {
        int i2 = BatterySavingHandlerImpl$WhenMappings.$EnumSwitchMapping$0[this.f6977b.ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        BatterySavingManagerImpl batterySavingManagerImpl = (BatterySavingManagerImpl) this.f6976a;
        return batterySavingManagerImpl.f6964c.getValue(batterySavingManagerImpl, BatterySavingManagerImpl.f6961j[0]).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void setBatterySavingMode(BatterySavingMode batterySavingMode) {
        PowerManager powerManager;
        Intrinsics.checkNotNullParameter(batterySavingMode, "batterySavingMode");
        this.f6977b = batterySavingMode;
        int i2 = BatterySavingHandlerImpl$WhenMappings.$EnumSwitchMapping$0[batterySavingMode.ordinal()];
        if (i2 == 1) {
            BatterySavingManager batterySavingManager = this.f6976a;
            a listener = this.f6979d;
            BatterySavingManagerImpl batterySavingManagerImpl = (BatterySavingManagerImpl) batterySavingManager;
            batterySavingManagerImpl.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            Set set = batterySavingManagerImpl.f6967f;
            if (set.remove(listener) && set.isEmpty()) {
                batterySavingManagerImpl.deregisterContextListeners();
            }
            ?? r8 = this.f6978c;
            if (r8 != 0) {
                r8.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i2 == 2) {
            BatterySavingManager batterySavingManager2 = this.f6976a;
            a listener2 = this.f6979d;
            BatterySavingManagerImpl batterySavingManagerImpl2 = (BatterySavingManagerImpl) batterySavingManager2;
            batterySavingManagerImpl2.getClass();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            Set set2 = batterySavingManagerImpl2.f6967f;
            if (set2.remove(listener2) && set2.isEmpty()) {
                batterySavingManagerImpl2.deregisterContextListeners();
            }
            ?? r9 = this.f6978c;
            if (r9 != 0) {
                r9.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (i2 != 3) {
            return;
        }
        BatterySavingManager batterySavingManager3 = this.f6976a;
        a listener3 = this.f6979d;
        BatterySavingManagerImpl batterySavingManagerImpl3 = (BatterySavingManagerImpl) batterySavingManager3;
        batterySavingManagerImpl3.getClass();
        Intrinsics.checkNotNullParameter(listener3, "listener");
        if (batterySavingManagerImpl3.f6967f.add(listener3)) {
            if (batterySavingManagerImpl3.f6967f.size() == 1) {
                synchronized (batterySavingManagerImpl3) {
                    try {
                        if (!batterySavingManagerImpl3.f6963b) {
                            PowerManager powerManager2 = batterySavingManagerImpl3.f6968g;
                            boolean zIsPowerSaveMode = powerManager2 != null ? powerManager2.isPowerSaveMode() : false;
                            BatterySavingManagerImpl$special$$inlined$distinctObservable$2 batterySavingManagerImpl$special$$inlined$distinctObservable$2 = batterySavingManagerImpl3.f6965d;
                            KProperty<?>[] kPropertyArr = BatterySavingManagerImpl.f6961j;
                            batterySavingManagerImpl$special$$inlined$distinctObservable$2.setValue(batterySavingManagerImpl3, kPropertyArr[1], Boolean.valueOf(zIsPowerSaveMode));
                            PowerManager powerManager3 = batterySavingManagerImpl3.f6968g;
                            if (powerManager3 != null) {
                                batterySavingManagerImpl3.f6966e.setValue(batterySavingManagerImpl3, kPropertyArr[2], Boolean.valueOf(powerManager3.getCurrentThermalStatus() >= 3));
                            }
                            batterySavingManagerImpl3.f6962a.registerReceiver(batterySavingManagerImpl3.f6969h, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"), 2);
                            BatterySavingManagerImpl$$ExternalSyntheticLambda0 batterySavingManagerImpl$$ExternalSyntheticLambda0 = batterySavingManagerImpl3.f6970i;
                            if (batterySavingManagerImpl$$ExternalSyntheticLambda0 != null && (powerManager = batterySavingManagerImpl3.f6968g) != null) {
                                powerManager.addThermalStatusListener(batterySavingManagerImpl$$ExternalSyntheticLambda0);
                            }
                            batterySavingManagerImpl3.f6963b = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Boolean value = batterySavingManagerImpl3.f6964c.getValue(batterySavingManagerImpl3, BatterySavingManagerImpl.f6961j[0]);
            value.booleanValue();
            listener3.invoke(value);
        }
    }
}
