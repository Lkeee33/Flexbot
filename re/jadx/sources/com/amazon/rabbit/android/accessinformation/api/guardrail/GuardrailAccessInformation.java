package com.amazon.rabbit.android.accessinformation.api.guardrail;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.api.deviceprecheck.DevicePreCheckStatus;
import com.amazon.rabbit.android.accessinformation.api.model.DetailedAccessLevel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuardrailAccessInformation.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/guardrail/GuardrailAccessInformation;", "", "detailedAccessLevel", "Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;", "allAccessPointsUnavailable", "", "preCheckStatus", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/DevicePreCheckStatus;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;ZLcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/DevicePreCheckStatus;)V", "getDetailedAccessLevel", "()Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;", "getAllAccessPointsUnavailable", "()Z", "getPreCheckStatus", "()Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/DevicePreCheckStatus;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GuardrailAccessInformation {
    private final boolean allAccessPointsUnavailable;
    private final DetailedAccessLevel detailedAccessLevel;
    private final DevicePreCheckStatus preCheckStatus;

    public GuardrailAccessInformation(DetailedAccessLevel detailedAccessLevel, boolean z2, DevicePreCheckStatus preCheckStatus) {
        Intrinsics.checkNotNullParameter(detailedAccessLevel, "detailedAccessLevel");
        Intrinsics.checkNotNullParameter(preCheckStatus, "preCheckStatus");
        this.detailedAccessLevel = detailedAccessLevel;
        this.allAccessPointsUnavailable = z2;
        this.preCheckStatus = preCheckStatus;
    }

    public static /* synthetic */ GuardrailAccessInformation copy$default(GuardrailAccessInformation guardrailAccessInformation, DetailedAccessLevel detailedAccessLevel, boolean z2, DevicePreCheckStatus devicePreCheckStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            detailedAccessLevel = guardrailAccessInformation.detailedAccessLevel;
        }
        if ((i2 & 2) != 0) {
            z2 = guardrailAccessInformation.allAccessPointsUnavailable;
        }
        if ((i2 & 4) != 0) {
            devicePreCheckStatus = guardrailAccessInformation.preCheckStatus;
        }
        return guardrailAccessInformation.copy(detailedAccessLevel, z2, devicePreCheckStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DetailedAccessLevel getDetailedAccessLevel() {
        return this.detailedAccessLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAllAccessPointsUnavailable() {
        return this.allAccessPointsUnavailable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DevicePreCheckStatus getPreCheckStatus() {
        return this.preCheckStatus;
    }

    public final GuardrailAccessInformation copy(DetailedAccessLevel detailedAccessLevel, boolean allAccessPointsUnavailable, DevicePreCheckStatus preCheckStatus) {
        Intrinsics.checkNotNullParameter(detailedAccessLevel, "detailedAccessLevel");
        Intrinsics.checkNotNullParameter(preCheckStatus, "preCheckStatus");
        return new GuardrailAccessInformation(detailedAccessLevel, allAccessPointsUnavailable, preCheckStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuardrailAccessInformation)) {
            return false;
        }
        GuardrailAccessInformation guardrailAccessInformation = (GuardrailAccessInformation) other;
        return Intrinsics.areEqual(this.detailedAccessLevel, guardrailAccessInformation.detailedAccessLevel) && this.allAccessPointsUnavailable == guardrailAccessInformation.allAccessPointsUnavailable && Intrinsics.areEqual(this.preCheckStatus, guardrailAccessInformation.preCheckStatus);
    }

    public final boolean getAllAccessPointsUnavailable() {
        return this.allAccessPointsUnavailable;
    }

    public final DetailedAccessLevel getDetailedAccessLevel() {
        return this.detailedAccessLevel;
    }

    public final DevicePreCheckStatus getPreCheckStatus() {
        return this.preCheckStatus;
    }

    public int hashCode() {
        return this.preCheckStatus.hashCode() + J$$ExternalSyntheticOutline0.m(this.detailedAccessLevel.hashCode() * 31, 31, this.allAccessPointsUnavailable);
    }

    public String toString() {
        return "GuardrailAccessInformation(detailedAccessLevel=" + this.detailedAccessLevel + ", allAccessPointsUnavailable=" + this.allAccessPointsUnavailable + ", preCheckStatus=" + this.preCheckStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
