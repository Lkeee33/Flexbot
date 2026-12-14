package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageEntity.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PackageEntity;", "", "trackingId", "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "(Ljava/lang/String;Ljava/lang/String;)V", "getTrackingId", "()Ljava/lang/String;", "getTransportRequestId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PackageEntity {
    private final String trackingId;
    private final String transportRequestId;

    public PackageEntity(String trackingId, String transportRequestId) {
        Intrinsics.checkParameterIsNotNull(trackingId, "trackingId");
        Intrinsics.checkParameterIsNotNull(transportRequestId, "transportRequestId");
        this.trackingId = trackingId;
        this.transportRequestId = transportRequestId;
    }

    public static /* synthetic */ PackageEntity copy$default(PackageEntity packageEntity, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packageEntity.trackingId;
        }
        if ((i2 & 2) != 0) {
            str2 = packageEntity.transportRequestId;
        }
        return packageEntity.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public final PackageEntity copy(String trackingId, String transportRequestId) {
        Intrinsics.checkParameterIsNotNull(trackingId, "trackingId");
        Intrinsics.checkParameterIsNotNull(transportRequestId, "transportRequestId");
        return new PackageEntity(trackingId, transportRequestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageEntity)) {
            return false;
        }
        PackageEntity packageEntity = (PackageEntity) other;
        return Intrinsics.areEqual(this.trackingId, packageEntity.trackingId) && Intrinsics.areEqual(this.transportRequestId, packageEntity.transportRequestId);
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        String str = this.trackingId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.transportRequestId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PackageEntity(trackingId=");
        sb.append(this.trackingId);
        sb.append(", transportRequestId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.transportRequestId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
