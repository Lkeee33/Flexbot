package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAccessPointData;", "", "packagePlacementMedia", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "accessPointMedia", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;)V", "getPackagePlacementMedia$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "getAccessPointMedia$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionAccessPointData {
    private final SecureDeliveryMedia accessPointMedia;
    private final SecureDeliveryMedia packagePlacementMedia;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionAccessPointData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LockActionAccessPointData(SecureDeliveryMedia secureDeliveryMedia, SecureDeliveryMedia secureDeliveryMedia2) {
        this.packagePlacementMedia = secureDeliveryMedia;
        this.accessPointMedia = secureDeliveryMedia2;
    }

    public /* synthetic */ LockActionAccessPointData(SecureDeliveryMedia secureDeliveryMedia, SecureDeliveryMedia secureDeliveryMedia2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : secureDeliveryMedia, (i2 & 2) != 0 ? null : secureDeliveryMedia2);
    }

    public static /* synthetic */ LockActionAccessPointData copy$default(LockActionAccessPointData lockActionAccessPointData, SecureDeliveryMedia secureDeliveryMedia, SecureDeliveryMedia secureDeliveryMedia2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            secureDeliveryMedia = lockActionAccessPointData.packagePlacementMedia;
        }
        if ((i2 & 2) != 0) {
            secureDeliveryMedia2 = lockActionAccessPointData.accessPointMedia;
        }
        return lockActionAccessPointData.copy(secureDeliveryMedia, secureDeliveryMedia2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryMedia getPackagePlacementMedia() {
        return this.packagePlacementMedia;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryMedia getAccessPointMedia() {
        return this.accessPointMedia;
    }

    public final LockActionAccessPointData copy(SecureDeliveryMedia packagePlacementMedia, SecureDeliveryMedia accessPointMedia) {
        return new LockActionAccessPointData(packagePlacementMedia, accessPointMedia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionAccessPointData)) {
            return false;
        }
        LockActionAccessPointData lockActionAccessPointData = (LockActionAccessPointData) other;
        return Intrinsics.areEqual(this.packagePlacementMedia, lockActionAccessPointData.packagePlacementMedia) && Intrinsics.areEqual(this.accessPointMedia, lockActionAccessPointData.accessPointMedia);
    }

    public final SecureDeliveryMedia getAccessPointMedia$RabbitAndroidSecureDelivery_release() {
        return this.accessPointMedia;
    }

    public final SecureDeliveryMedia getPackagePlacementMedia$RabbitAndroidSecureDelivery_release() {
        return this.packagePlacementMedia;
    }

    public int hashCode() {
        SecureDeliveryMedia secureDeliveryMedia = this.packagePlacementMedia;
        int iHashCode = (secureDeliveryMedia == null ? 0 : secureDeliveryMedia.hashCode()) * 31;
        SecureDeliveryMedia secureDeliveryMedia2 = this.accessPointMedia;
        return iHashCode + (secureDeliveryMedia2 != null ? secureDeliveryMedia2.hashCode() : 0);
    }

    public String toString() {
        return "LockActionAccessPointData(packagePlacementMedia=" + this.packagePlacementMedia + ", accessPointMedia=" + this.accessPointMedia + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
