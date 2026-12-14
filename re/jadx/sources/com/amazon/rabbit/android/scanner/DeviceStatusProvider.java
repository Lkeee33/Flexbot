package com.amazon.rabbit.android.scanner;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceStatusProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\r\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\r\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/scanner/DeviceStatusProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "powerManager", "Landroid/os/PowerManager;", "getThermalStatus", "Lcom/amazon/rabbit/android/scanner/ThermalStatus;", "getBatteryPercentage", "", "()Ljava/lang/Float;", "getBatteryHealth", "Lcom/amazon/rabbit/android/scanner/BatteryHealth;", "getBatteryCycleCount", "", "()Ljava/lang/Integer;", "getManufacturer", "", "getSmartphoneModel", "getOsVersion", "getBatteryStatusIntent", "Landroid/content/Intent;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceStatusProvider {
    private final Context context;
    private final PowerManager powerManager;

    public DeviceStatusProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.powerManager = (PowerManager) ContextCompat.getSystemService(context, PowerManager.class);
    }

    private final Intent getBatteryStatusIntent() {
        return this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public final Integer getBatteryCycleCount() {
        if (Build.VERSION.SDK_INT < 34) {
            return null;
        }
        Intent batteryStatusIntent = getBatteryStatusIntent();
        Integer numValueOf = batteryStatusIntent != null ? Integer.valueOf(batteryStatusIntent.getIntExtra("android.os.extra.CYCLE_COUNT", -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            return null;
        }
        return numValueOf;
    }

    public final BatteryHealth getBatteryHealth() {
        BatteryHealth batteryHealth;
        Intent batteryStatusIntent = getBatteryStatusIntent();
        return (batteryStatusIntent == null || (batteryHealth = DeviceStatusProviderKt.toBatteryHealth(batteryStatusIntent.getIntExtra("health", -1))) == null) ? BatteryHealth.Unknown : batteryHealth;
    }

    public final Float getBatteryPercentage() {
        Intent batteryStatusIntent = getBatteryStatusIntent();
        Integer numValueOf = batteryStatusIntent != null ? Integer.valueOf(batteryStatusIntent.getIntExtra("level", -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        Integer numValueOf2 = batteryStatusIntent != null ? Integer.valueOf(batteryStatusIntent.getIntExtra("scale", -1)) : null;
        if (numValueOf2 != null && numValueOf2.intValue() == -1) {
            numValueOf2 = null;
        }
        if (numValueOf == null || numValueOf2 == null) {
            return null;
        }
        return Float.valueOf(numValueOf.intValue() / numValueOf2.intValue());
    }

    public final String getManufacturer() {
        String str = Build.MANUFACTURER;
        return str == null ? "Unknown" : str;
    }

    public final String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "Unknown" : str;
    }

    public final String getSmartphoneModel() {
        String str = Build.MODEL;
        return str == null ? "Unknown" : str;
    }

    public final ThermalStatus getThermalStatus() {
        PowerManager powerManager = this.powerManager;
        ThermalStatus thermalStatus = powerManager != null ? DeviceStatusProviderKt.toThermalStatus(powerManager.getCurrentThermalStatus()) : null;
        return thermalStatus == null ? ThermalStatus.Unknown : thermalStatus;
    }
}
