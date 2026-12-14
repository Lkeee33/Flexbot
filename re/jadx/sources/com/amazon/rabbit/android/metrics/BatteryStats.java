package com.amazon.rabbit.android.metrics;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: BatteryStats.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0005H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/metrics/BatteryStats;", "Lcom/amazon/rabbit/android/metrics/Stat;", "percentage", "", "isCharging", "", "usbCharge", "acCharge", "wirelessCharge", "<init>", "(IZZZZ)V", "getPercentage", "()I", "()Z", "getUsbCharge", "getAcCharge", "getWirelessCharge", "isValid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BatteryStats implements Stat {
    public static final int $stable = 0;
    private final boolean acCharge;
    private final boolean isCharging;
    private final int percentage;
    private final boolean usbCharge;
    private final boolean wirelessCharge;

    public BatteryStats(int i2, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.percentage = i2;
        this.isCharging = z2;
        this.usbCharge = z3;
        this.acCharge = z4;
        this.wirelessCharge = z5;
    }

    public static /* synthetic */ BatteryStats copy$default(BatteryStats batteryStats, int i2, boolean z2, boolean z3, boolean z4, boolean z5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = batteryStats.percentage;
        }
        if ((i3 & 2) != 0) {
            z2 = batteryStats.isCharging;
        }
        if ((i3 & 4) != 0) {
            z3 = batteryStats.usbCharge;
        }
        if ((i3 & 8) != 0) {
            z4 = batteryStats.acCharge;
        }
        if ((i3 & 16) != 0) {
            z5 = batteryStats.wirelessCharge;
        }
        boolean z6 = z5;
        boolean z7 = z3;
        return batteryStats.copy(i2, z2, z7, z4, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCharging() {
        return this.isCharging;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUsbCharge() {
        return this.usbCharge;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAcCharge() {
        return this.acCharge;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWirelessCharge() {
        return this.wirelessCharge;
    }

    public final BatteryStats copy(int percentage, boolean isCharging, boolean usbCharge, boolean acCharge, boolean wirelessCharge) {
        return new BatteryStats(percentage, isCharging, usbCharge, acCharge, wirelessCharge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryStats)) {
            return false;
        }
        BatteryStats batteryStats = (BatteryStats) other;
        return this.percentage == batteryStats.percentage && this.isCharging == batteryStats.isCharging && this.usbCharge == batteryStats.usbCharge && this.acCharge == batteryStats.acCharge && this.wirelessCharge == batteryStats.wirelessCharge;
    }

    public final boolean getAcCharge() {
        return this.acCharge;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final boolean getUsbCharge() {
        return this.usbCharge;
    }

    public final boolean getWirelessCharge() {
        return this.wirelessCharge;
    }

    public int hashCode() {
        return Boolean.hashCode(this.wirelessCharge) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Integer.hashCode(this.percentage) * 31, 31, this.isCharging), 31, this.usbCharge), 31, this.acCharge);
    }

    public final boolean isCharging() {
        return this.isCharging;
    }

    @Override // com.amazon.rabbit.android.metrics.Stat
    public boolean isValid() {
        return this.percentage > 0;
    }

    public String toString() {
        int i2 = this.percentage;
        boolean z2 = this.isCharging;
        boolean z3 = this.usbCharge;
        boolean z4 = this.acCharge;
        boolean z5 = this.wirelessCharge;
        StringBuilder sb = new StringBuilder("BatteryStats(percentage=");
        sb.append(i2);
        sb.append(", isCharging=");
        sb.append(z2);
        sb.append(", usbCharge=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", acCharge=", z4, ", wirelessCharge=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
