package com.amazon.rabbit.android.data.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupEnrichmentDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/model/ShipperEnrichmentDataBlobItem;", "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "", "scannableId", EnrichmentsDaoConstants.COL_SHIPPERPACKAGETRSTATE, EnrichmentsDaoConstants.COL_SHIPPERPACKAGETROBJECTSTATE, EnrichmentsDaoConstants.COL_SHIPPERPACKAGEASSIGNEDTRANSPORTERID, EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransportRequestId", "()Ljava/lang/String;", "getScannableId", "getTransportRequestState", "getTransportObjectState", "getAssignedTransporterId", "getStationCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperEnrichmentDataBlobItem {
    private final String assignedTransporterId;
    private final String scannableId;
    private final String stationCode;
    private final String transportObjectState;
    private final String transportRequestId;
    private final String transportRequestState;

    public ShipperEnrichmentDataBlobItem(String transportRequestId, String scannableId, String transportRequestState, String transportObjectState, String str, String stationCode) {
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(transportRequestState, "transportRequestState");
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        this.transportRequestId = transportRequestId;
        this.scannableId = scannableId;
        this.transportRequestState = transportRequestState;
        this.transportObjectState = transportObjectState;
        this.assignedTransporterId = str;
        this.stationCode = stationCode;
    }

    public static /* synthetic */ ShipperEnrichmentDataBlobItem copy$default(ShipperEnrichmentDataBlobItem shipperEnrichmentDataBlobItem, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shipperEnrichmentDataBlobItem.transportRequestId;
        }
        if ((i2 & 2) != 0) {
            str2 = shipperEnrichmentDataBlobItem.scannableId;
        }
        if ((i2 & 4) != 0) {
            str3 = shipperEnrichmentDataBlobItem.transportRequestState;
        }
        if ((i2 & 8) != 0) {
            str4 = shipperEnrichmentDataBlobItem.transportObjectState;
        }
        if ((i2 & 16) != 0) {
            str5 = shipperEnrichmentDataBlobItem.assignedTransporterId;
        }
        if ((i2 & 32) != 0) {
            str6 = shipperEnrichmentDataBlobItem.stationCode;
        }
        String str7 = str5;
        String str8 = str6;
        return shipperEnrichmentDataBlobItem.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransportRequestState() {
        return this.transportRequestState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransportObjectState() {
        return this.transportObjectState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAssignedTransporterId() {
        return this.assignedTransporterId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    public final ShipperEnrichmentDataBlobItem copy(String transportRequestId, String scannableId, String transportRequestState, String transportObjectState, String assignedTransporterId, String stationCode) {
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(transportRequestState, "transportRequestState");
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        return new ShipperEnrichmentDataBlobItem(transportRequestId, scannableId, transportRequestState, transportObjectState, assignedTransporterId, stationCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperEnrichmentDataBlobItem)) {
            return false;
        }
        ShipperEnrichmentDataBlobItem shipperEnrichmentDataBlobItem = (ShipperEnrichmentDataBlobItem) other;
        return Intrinsics.areEqual(this.transportRequestId, shipperEnrichmentDataBlobItem.transportRequestId) && Intrinsics.areEqual(this.scannableId, shipperEnrichmentDataBlobItem.scannableId) && Intrinsics.areEqual(this.transportRequestState, shipperEnrichmentDataBlobItem.transportRequestState) && Intrinsics.areEqual(this.transportObjectState, shipperEnrichmentDataBlobItem.transportObjectState) && Intrinsics.areEqual(this.assignedTransporterId, shipperEnrichmentDataBlobItem.assignedTransporterId) && Intrinsics.areEqual(this.stationCode, shipperEnrichmentDataBlobItem.stationCode);
    }

    public final String getAssignedTransporterId() {
        return this.assignedTransporterId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final String getTransportObjectState() {
        return this.transportObjectState;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public final String getTransportRequestState() {
        return this.transportRequestState;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.transportRequestId.hashCode() * 31, 31, this.scannableId), 31, this.transportRequestState), 31, this.transportObjectState);
        String str = this.assignedTransporterId;
        return this.stationCode.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.transportRequestId;
        String str2 = this.scannableId;
        String str3 = this.transportRequestState;
        String str4 = this.transportObjectState;
        String str5 = this.assignedTransporterId;
        String str6 = this.stationCode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ShipperEnrichmentDataBlobItem(transportRequestId=", str, ", scannableId=", str2, ", transportRequestState=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", transportObjectState=", str4, ", assignedTransporterId=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", stationCode=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
