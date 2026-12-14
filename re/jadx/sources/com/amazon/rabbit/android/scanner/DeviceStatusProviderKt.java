package com.amazon.rabbit.android.scanner;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceStatusProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0002¨\u0006\u0005"}, d2 = {"toBatteryHealth", "Lcom/amazon/rabbit/android/scanner/BatteryHealth;", "", "toThermalStatus", "Lcom/amazon/rabbit/android/scanner/ThermalStatus;", "RabbitAndroidScanner_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DeviceStatusProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final BatteryHealth toBatteryHealth(int i2) {
        switch (i2) {
            case 2:
                return BatteryHealth.Good;
            case 3:
                return BatteryHealth.Overheat;
            case 4:
                return BatteryHealth.Dead;
            case 5:
                return BatteryHealth.OverVoltage;
            case 6:
                return BatteryHealth.UnspecifiedFailure;
            case 7:
                return BatteryHealth.Cold;
            default:
                return BatteryHealth.Unknown;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThermalStatus toThermalStatus(int i2) {
        switch (i2) {
            case 0:
                return ThermalStatus.None;
            case 1:
                return ThermalStatus.Light;
            case 2:
                return ThermalStatus.Moderate;
            case 3:
                return ThermalStatus.Severe;
            case 4:
                return ThermalStatus.Critical;
            case 5:
                return ThermalStatus.Emergency;
            case 6:
                return ThermalStatus.Shutdown;
            default:
                return ThermalStatus.Unknown;
        }
    }
}
