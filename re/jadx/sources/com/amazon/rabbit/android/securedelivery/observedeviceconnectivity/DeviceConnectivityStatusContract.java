package com.amazon.rabbit.android.securedelivery.observedeviceconnectivity;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceConnectivityStatusContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/DeviceConnectivityStatusContract;", "", "featureEnabled", "", "Lcom/amazon/rabbit/android/securedelivery/observedeviceconnectivity/OfflineModeStatusContent;", "<init>", "(Ljava/util/List;)V", "getFeatureEnabled$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceConnectivityStatusContract {
    private final List<OfflineModeStatusContent> featureEnabled;

    public DeviceConnectivityStatusContract(List<OfflineModeStatusContent> featureEnabled) {
        Intrinsics.checkNotNullParameter(featureEnabled, "featureEnabled");
        this.featureEnabled = featureEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceConnectivityStatusContract copy$default(DeviceConnectivityStatusContract deviceConnectivityStatusContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = deviceConnectivityStatusContract.featureEnabled;
        }
        return deviceConnectivityStatusContract.copy(list);
    }

    public final List<OfflineModeStatusContent> component1$RabbitAndroidSecureDelivery_release() {
        return this.featureEnabled;
    }

    public final DeviceConnectivityStatusContract copy(List<OfflineModeStatusContent> featureEnabled) {
        Intrinsics.checkNotNullParameter(featureEnabled, "featureEnabled");
        return new DeviceConnectivityStatusContract(featureEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceConnectivityStatusContract) && Intrinsics.areEqual(this.featureEnabled, ((DeviceConnectivityStatusContract) other).featureEnabled);
    }

    public final List<OfflineModeStatusContent> getFeatureEnabled$RabbitAndroidSecureDelivery_release() {
        return this.featureEnabled;
    }

    public int hashCode() {
        return this.featureEnabled.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("DeviceConnectivityStatusContract(featureEnabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.featureEnabled);
    }
}
