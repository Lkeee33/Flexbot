package com.amazon.rabbit.android.returns.revy;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RtsReturnCompletion.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RtsUnreturnedItem;", "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "", "scanStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTransportRequestId", "()Ljava/lang/String;", "getScanStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RtsUnreturnedItem {
    public static final int $stable = 0;
    private final String scanStatus;
    private final String transportRequestId;

    public RtsUnreturnedItem(String transportRequestId, String scanStatus) {
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(scanStatus, "scanStatus");
        this.transportRequestId = transportRequestId;
        this.scanStatus = scanStatus;
    }

    public /* synthetic */ RtsUnreturnedItem(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ RtsUnreturnedItem copy$default(RtsUnreturnedItem rtsUnreturnedItem, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rtsUnreturnedItem.transportRequestId;
        }
        if ((i2 & 2) != 0) {
            str2 = rtsUnreturnedItem.scanStatus;
        }
        return rtsUnreturnedItem.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScanStatus() {
        return this.scanStatus;
    }

    public final RtsUnreturnedItem copy(String transportRequestId, String scanStatus) {
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(scanStatus, "scanStatus");
        return new RtsUnreturnedItem(transportRequestId, scanStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RtsUnreturnedItem)) {
            return false;
        }
        RtsUnreturnedItem rtsUnreturnedItem = (RtsUnreturnedItem) other;
        return Intrinsics.areEqual(this.transportRequestId, rtsUnreturnedItem.transportRequestId) && Intrinsics.areEqual(this.scanStatus, rtsUnreturnedItem.scanStatus);
    }

    public final String getScanStatus() {
        return this.scanStatus;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        return this.scanStatus.hashCode() + (this.transportRequestId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("RtsUnreturnedItem(transportRequestId=", this.transportRequestId, ", scanStatus=", this.scanStatus, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
