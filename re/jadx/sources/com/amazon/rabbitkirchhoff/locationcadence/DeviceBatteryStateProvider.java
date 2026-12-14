package com.amazon.rabbitkirchhoff.locationcadence;

import android.content.Context;
import android.os.BatteryManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceBatteryStateProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/DeviceBatteryStateProvider;", "Lcom/amazon/rabbitkirchhoff/locationcadence/BatteryStateProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "batteryManager", "Landroid/os/BatteryManager;", "batteryPercent", "", "()Ljava/lang/Integer;", "isCharging", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceBatteryStateProvider implements BatteryStateProvider {
    private final BatteryManager batteryManager;

    public DeviceBatteryStateProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("batterymanager");
        this.batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
    }

    @Override // com.amazon.rabbitkirchhoff.locationcadence.BatteryStateProvider
    public Integer batteryPercent() {
        Integer numValueOf;
        int iIntValue;
        BatteryManager batteryManager = this.batteryManager;
        if (batteryManager != null && (iIntValue = (numValueOf = Integer.valueOf(batteryManager.getIntProperty(4))).intValue()) >= 0 && iIntValue < 101) {
            return numValueOf;
        }
        return null;
    }

    @Override // com.amazon.rabbitkirchhoff.locationcadence.BatteryStateProvider
    public boolean isCharging() {
        BatteryManager batteryManager = this.batteryManager;
        if (batteryManager != null) {
            return batteryManager.isCharging();
        }
        return false;
    }
}
