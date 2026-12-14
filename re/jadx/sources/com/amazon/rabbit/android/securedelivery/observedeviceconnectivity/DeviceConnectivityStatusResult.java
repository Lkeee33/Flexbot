package com.amazon.rabbit.android.securedelivery.observedeviceconnectivity;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DeviceConnectivityStatusContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/DeviceConnectivityStatusResult;", "", "isGuardrailEnabled", "", "isFeatureEnabled", "<init>", "(ZZ)V", "isGuardrailEnabled$RabbitAndroidSecureDelivery_release", "()Z", "isFeatureEnabled$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceConnectivityStatusResult {
    private final boolean isFeatureEnabled;
    private final boolean isGuardrailEnabled;

    public DeviceConnectivityStatusResult(boolean z2, boolean z3) {
        this.isGuardrailEnabled = z2;
        this.isFeatureEnabled = z3;
    }

    public static /* synthetic */ DeviceConnectivityStatusResult copy$default(DeviceConnectivityStatusResult deviceConnectivityStatusResult, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = deviceConnectivityStatusResult.isGuardrailEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = deviceConnectivityStatusResult.isFeatureEnabled;
        }
        return deviceConnectivityStatusResult.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsGuardrailEnabled() {
        return this.isGuardrailEnabled;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsFeatureEnabled() {
        return this.isFeatureEnabled;
    }

    public final DeviceConnectivityStatusResult copy(boolean isGuardrailEnabled, boolean isFeatureEnabled) {
        return new DeviceConnectivityStatusResult(isGuardrailEnabled, isFeatureEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceConnectivityStatusResult)) {
            return false;
        }
        DeviceConnectivityStatusResult deviceConnectivityStatusResult = (DeviceConnectivityStatusResult) other;
        return this.isGuardrailEnabled == deviceConnectivityStatusResult.isGuardrailEnabled && this.isFeatureEnabled == deviceConnectivityStatusResult.isFeatureEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFeatureEnabled) + (Boolean.hashCode(this.isGuardrailEnabled) * 31);
    }

    public final boolean isFeatureEnabled$RabbitAndroidSecureDelivery_release() {
        return this.isFeatureEnabled;
    }

    public final boolean isGuardrailEnabled$RabbitAndroidSecureDelivery_release() {
        return this.isGuardrailEnabled;
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("DeviceConnectivityStatusResult(isGuardrailEnabled=", ", isFeatureEnabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isGuardrailEnabled, this.isFeatureEnabled);
    }
}
