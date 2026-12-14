package com.amazon.rabbit.pickup.nodemetadatasowinfo;

import a.F$$ExternalSyntheticOutline1;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: NodeMetadataSoWInfoContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/pickup/nodemetadatasowinfo/NodeMetadataSoWInfoContract;", "", "pickupStartTime", "", "pickupEndTime", "pickupTime", "", "routeId", "stagingArea", "numberOfCarts", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPickupStartTime", "()J", "getPickupEndTime", "getPickupTime", "()Ljava/lang/String;", "setPickupTime", "(Ljava/lang/String;)V", "getRouteId", "setRouteId", "getStagingArea", "setStagingArea", "getNumberOfCarts", "setNumberOfCarts", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NodeMetadataSoWInfoContract {
    private String numberOfCarts;
    private final long pickupEndTime;
    private final long pickupStartTime;
    private String pickupTime;
    private String routeId;
    private String stagingArea;

    public NodeMetadataSoWInfoContract(long j2, long j3, String str, String str2, String str3, String numberOfCarts) {
        Intrinsics.checkNotNullParameter(numberOfCarts, "numberOfCarts");
        this.pickupStartTime = j2;
        this.pickupEndTime = j3;
        this.pickupTime = str;
        this.routeId = str2;
        this.stagingArea = str3;
        this.numberOfCarts = numberOfCarts;
    }

    public /* synthetic */ NodeMetadataSoWInfoContract(long j2, long j3, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, str4);
    }

    public static /* synthetic */ NodeMetadataSoWInfoContract copy$default(NodeMetadataSoWInfoContract nodeMetadataSoWInfoContract, long j2, long j3, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = nodeMetadataSoWInfoContract.pickupStartTime;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            j3 = nodeMetadataSoWInfoContract.pickupEndTime;
        }
        long j5 = j3;
        if ((i2 & 4) != 0) {
            str = nodeMetadataSoWInfoContract.pickupTime;
        }
        String str5 = str;
        if ((i2 & 8) != 0) {
            str2 = nodeMetadataSoWInfoContract.routeId;
        }
        return nodeMetadataSoWInfoContract.copy(j4, j5, str5, str2, (i2 & 16) != 0 ? nodeMetadataSoWInfoContract.stagingArea : str3, (i2 & 32) != 0 ? nodeMetadataSoWInfoContract.numberOfCarts : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPickupStartTime() {
        return this.pickupStartTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPickupEndTime() {
        return this.pickupEndTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPickupTime() {
        return this.pickupTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStagingArea() {
        return this.stagingArea;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNumberOfCarts() {
        return this.numberOfCarts;
    }

    public final NodeMetadataSoWInfoContract copy(long pickupStartTime, long pickupEndTime, String pickupTime, String routeId, String stagingArea, String numberOfCarts) {
        Intrinsics.checkNotNullParameter(numberOfCarts, "numberOfCarts");
        return new NodeMetadataSoWInfoContract(pickupStartTime, pickupEndTime, pickupTime, routeId, stagingArea, numberOfCarts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NodeMetadataSoWInfoContract)) {
            return false;
        }
        NodeMetadataSoWInfoContract nodeMetadataSoWInfoContract = (NodeMetadataSoWInfoContract) other;
        return this.pickupStartTime == nodeMetadataSoWInfoContract.pickupStartTime && this.pickupEndTime == nodeMetadataSoWInfoContract.pickupEndTime && Intrinsics.areEqual(this.pickupTime, nodeMetadataSoWInfoContract.pickupTime) && Intrinsics.areEqual(this.routeId, nodeMetadataSoWInfoContract.routeId) && Intrinsics.areEqual(this.stagingArea, nodeMetadataSoWInfoContract.stagingArea) && Intrinsics.areEqual(this.numberOfCarts, nodeMetadataSoWInfoContract.numberOfCarts);
    }

    public final String getNumberOfCarts() {
        return this.numberOfCarts;
    }

    public final long getPickupEndTime() {
        return this.pickupEndTime;
    }

    public final long getPickupStartTime() {
        return this.pickupStartTime;
    }

    public final String getPickupTime() {
        return this.pickupTime;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getStagingArea() {
        return this.stagingArea;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(Long.hashCode(this.pickupStartTime) * 31, 31, this.pickupEndTime);
        String str = this.pickupTime;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.routeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stagingArea;
        return this.numberOfCarts.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final void setNumberOfCarts(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numberOfCarts = str;
    }

    public final void setPickupTime(String str) {
        this.pickupTime = str;
    }

    public final void setRouteId(String str) {
        this.routeId = str;
    }

    public final void setStagingArea(String str) {
        this.stagingArea = str;
    }

    public String toString() {
        long j2 = this.pickupStartTime;
        long j3 = this.pickupEndTime;
        String str = this.pickupTime;
        String str2 = this.routeId;
        String str3 = this.stagingArea;
        String str4 = this.numberOfCarts;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "NodeMetadataSoWInfoContract(pickupStartTime=", ", pickupEndTime=");
        CLElement$$ExternalSyntheticOutline0.m(j3, ", pickupTime=", str, sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", routeId=", str2, ", stagingArea=", str3);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", numberOfCarts=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
