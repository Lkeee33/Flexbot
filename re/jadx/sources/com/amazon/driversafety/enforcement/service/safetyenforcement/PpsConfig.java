package com.amazon.driversafety.enforcement.service.safetyenforcement;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/PpsConfig;", "", "overrideDurationSeconds", "", "parkingBrakeOverrideThreshold", "breachDetectionWindowSeconds", "breachTypesShown", "", "", "isParkingBrakeReportingEnabled", "", "<init>", "(IIILjava/util/Set;Z)V", "getOverrideDurationSeconds", "()I", "getParkingBrakeOverrideThreshold", "getBreachDetectionWindowSeconds", "getBreachTypesShown", "()Ljava/util/Set;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PpsConfig {
    private final int breachDetectionWindowSeconds;
    private final Set<String> breachTypesShown;
    private final boolean isParkingBrakeReportingEnabled;
    private final int overrideDurationSeconds;
    private final int parkingBrakeOverrideThreshold;

    public PpsConfig(int i2, int i3, int i4, Set<String> breachTypesShown, boolean z2) {
        Intrinsics.checkNotNullParameter(breachTypesShown, "breachTypesShown");
        this.overrideDurationSeconds = i2;
        this.parkingBrakeOverrideThreshold = i3;
        this.breachDetectionWindowSeconds = i4;
        this.breachTypesShown = breachTypesShown;
        this.isParkingBrakeReportingEnabled = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PpsConfig copy$default(PpsConfig ppsConfig, int i2, int i3, int i4, Set set, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = ppsConfig.overrideDurationSeconds;
        }
        if ((i5 & 2) != 0) {
            i3 = ppsConfig.parkingBrakeOverrideThreshold;
        }
        if ((i5 & 4) != 0) {
            i4 = ppsConfig.breachDetectionWindowSeconds;
        }
        if ((i5 & 8) != 0) {
            set = ppsConfig.breachTypesShown;
        }
        if ((i5 & 16) != 0) {
            z2 = ppsConfig.isParkingBrakeReportingEnabled;
        }
        boolean z3 = z2;
        int i6 = i4;
        return ppsConfig.copy(i2, i3, i6, set, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOverrideDurationSeconds() {
        return this.overrideDurationSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getParkingBrakeOverrideThreshold() {
        return this.parkingBrakeOverrideThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBreachDetectionWindowSeconds() {
        return this.breachDetectionWindowSeconds;
    }

    public final Set<String> component4() {
        return this.breachTypesShown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsParkingBrakeReportingEnabled() {
        return this.isParkingBrakeReportingEnabled;
    }

    public final PpsConfig copy(int overrideDurationSeconds, int parkingBrakeOverrideThreshold, int breachDetectionWindowSeconds, Set<String> breachTypesShown, boolean isParkingBrakeReportingEnabled) {
        Intrinsics.checkNotNullParameter(breachTypesShown, "breachTypesShown");
        return new PpsConfig(overrideDurationSeconds, parkingBrakeOverrideThreshold, breachDetectionWindowSeconds, breachTypesShown, isParkingBrakeReportingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PpsConfig)) {
            return false;
        }
        PpsConfig ppsConfig = (PpsConfig) other;
        return this.overrideDurationSeconds == ppsConfig.overrideDurationSeconds && this.parkingBrakeOverrideThreshold == ppsConfig.parkingBrakeOverrideThreshold && this.breachDetectionWindowSeconds == ppsConfig.breachDetectionWindowSeconds && Intrinsics.areEqual(this.breachTypesShown, ppsConfig.breachTypesShown) && this.isParkingBrakeReportingEnabled == ppsConfig.isParkingBrakeReportingEnabled;
    }

    public final int getBreachDetectionWindowSeconds() {
        return this.breachDetectionWindowSeconds;
    }

    public final Set<String> getBreachTypesShown() {
        return this.breachTypesShown;
    }

    public final int getOverrideDurationSeconds() {
        return this.overrideDurationSeconds;
    }

    public final int getParkingBrakeOverrideThreshold() {
        return this.parkingBrakeOverrideThreshold;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isParkingBrakeReportingEnabled) + FtsTableInfo$$ExternalSyntheticOutline0.m(this.breachTypesShown, F$$ExternalSyntheticOutline0.m(this.breachDetectionWindowSeconds, F$$ExternalSyntheticOutline0.m(this.parkingBrakeOverrideThreshold, Integer.hashCode(this.overrideDurationSeconds) * 31, 31), 31), 31);
    }

    public final boolean isParkingBrakeReportingEnabled() {
        return this.isParkingBrakeReportingEnabled;
    }

    public String toString() {
        int i2 = this.overrideDurationSeconds;
        int i3 = this.parkingBrakeOverrideThreshold;
        int i4 = this.breachDetectionWindowSeconds;
        Set<String> set = this.breachTypesShown;
        boolean z2 = this.isParkingBrakeReportingEnabled;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("PpsConfig(overrideDurationSeconds=", i2, ", parkingBrakeOverrideThreshold=", i3, ", breachDetectionWindowSeconds=");
        sbM.append(i4);
        sbM.append(", breachTypesShown=");
        sbM.append(set);
        sbM.append(", isParkingBrakeReportingEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
