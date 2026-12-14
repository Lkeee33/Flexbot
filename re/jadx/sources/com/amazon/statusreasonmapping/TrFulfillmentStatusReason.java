package com.amazon.statusreasonmapping;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrFulfillmentStatusReason.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReason;", "", EnrichmentsDaoConstants.COL_SHIPPERPACKAGETROBJECTSTATE, "", "transportObjectReason", "fulfillmentStatus", "fulfillmentCompletionStatus", "fulfillmentReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransportObjectState", "()Ljava/lang/String;", "getTransportObjectReason", "getFulfillmentStatus", "getFulfillmentCompletionStatus", "getFulfillmentReason", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrFulfillmentStatusReason {
    private final String fulfillmentCompletionStatus;
    private final String fulfillmentReason;
    private final String fulfillmentStatus;
    private final String transportObjectReason;
    private final String transportObjectState;

    public TrFulfillmentStatusReason(String transportObjectState, String transportObjectReason, String fulfillmentStatus, String str, String fulfillmentReason) {
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        Intrinsics.checkNotNullParameter(fulfillmentStatus, "fulfillmentStatus");
        Intrinsics.checkNotNullParameter(fulfillmentReason, "fulfillmentReason");
        this.transportObjectState = transportObjectState;
        this.transportObjectReason = transportObjectReason;
        this.fulfillmentStatus = fulfillmentStatus;
        this.fulfillmentCompletionStatus = str;
        this.fulfillmentReason = fulfillmentReason;
    }

    public static /* synthetic */ TrFulfillmentStatusReason copy$default(TrFulfillmentStatusReason trFulfillmentStatusReason, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trFulfillmentStatusReason.transportObjectState;
        }
        if ((i2 & 2) != 0) {
            str2 = trFulfillmentStatusReason.transportObjectReason;
        }
        if ((i2 & 4) != 0) {
            str3 = trFulfillmentStatusReason.fulfillmentStatus;
        }
        if ((i2 & 8) != 0) {
            str4 = trFulfillmentStatusReason.fulfillmentCompletionStatus;
        }
        if ((i2 & 16) != 0) {
            str5 = trFulfillmentStatusReason.fulfillmentReason;
        }
        String str6 = str5;
        String str7 = str3;
        return trFulfillmentStatusReason.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransportObjectState() {
        return this.transportObjectState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransportObjectReason() {
        return this.transportObjectReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFulfillmentStatus() {
        return this.fulfillmentStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFulfillmentCompletionStatus() {
        return this.fulfillmentCompletionStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFulfillmentReason() {
        return this.fulfillmentReason;
    }

    public final TrFulfillmentStatusReason copy(String transportObjectState, String transportObjectReason, String fulfillmentStatus, String fulfillmentCompletionStatus, String fulfillmentReason) {
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        Intrinsics.checkNotNullParameter(fulfillmentStatus, "fulfillmentStatus");
        Intrinsics.checkNotNullParameter(fulfillmentReason, "fulfillmentReason");
        return new TrFulfillmentStatusReason(transportObjectState, transportObjectReason, fulfillmentStatus, fulfillmentCompletionStatus, fulfillmentReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrFulfillmentStatusReason)) {
            return false;
        }
        TrFulfillmentStatusReason trFulfillmentStatusReason = (TrFulfillmentStatusReason) other;
        return Intrinsics.areEqual(this.transportObjectState, trFulfillmentStatusReason.transportObjectState) && Intrinsics.areEqual(this.transportObjectReason, trFulfillmentStatusReason.transportObjectReason) && Intrinsics.areEqual(this.fulfillmentStatus, trFulfillmentStatusReason.fulfillmentStatus) && Intrinsics.areEqual(this.fulfillmentCompletionStatus, trFulfillmentStatusReason.fulfillmentCompletionStatus) && Intrinsics.areEqual(this.fulfillmentReason, trFulfillmentStatusReason.fulfillmentReason);
    }

    public final String getFulfillmentCompletionStatus() {
        return this.fulfillmentCompletionStatus;
    }

    public final String getFulfillmentReason() {
        return this.fulfillmentReason;
    }

    public final String getFulfillmentStatus() {
        return this.fulfillmentStatus;
    }

    public final String getTransportObjectReason() {
        return this.transportObjectReason;
    }

    public final String getTransportObjectState() {
        return this.transportObjectState;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.transportObjectState.hashCode() * 31, 31, this.transportObjectReason), 31, this.fulfillmentStatus);
        String str = this.fulfillmentCompletionStatus;
        return this.fulfillmentReason.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.transportObjectState;
        String str2 = this.transportObjectReason;
        String str3 = this.fulfillmentStatus;
        String str4 = this.fulfillmentCompletionStatus;
        String str5 = this.fulfillmentReason;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TrFulfillmentStatusReason(transportObjectState=", str, ", transportObjectReason=", str2, ", fulfillmentStatus=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", fulfillmentCompletionStatus=", str4, ", fulfillmentReason=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
