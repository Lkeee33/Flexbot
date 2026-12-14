package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "", "hdsDirectedId", "", "isCurrent", "", "shortSessionId", "transporterId", "workHourContext", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHdsDirectedId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShortSessionId", "getTransporterId", "getWorkHourContext", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "equals", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ProviderDetails {
    private final String hdsDirectedId;
    private final Boolean isCurrent;
    private final String shortSessionId;
    private final String transporterId;
    private final String workHourContext;

    public ProviderDetails() {
        this(null, null, null, null, null, 31, null);
    }

    public ProviderDetails(String str) {
        this(str, null, null, null, null, 30, null);
    }

    public ProviderDetails(String str, Boolean bool) {
        this(str, bool, null, null, null, 28, null);
    }

    public ProviderDetails(String str, Boolean bool, String str2) {
        this(str, bool, str2, null, null, 24, null);
    }

    public ProviderDetails(String str, Boolean bool, String str2, String str3) {
        this(str, bool, str2, str3, null, 16, null);
    }

    public ProviderDetails(String str, Boolean bool, String str2, String str3, String str4) {
        this.hdsDirectedId = str;
        this.isCurrent = bool;
        this.shortSessionId = str2;
        this.transporterId = str3;
        this.workHourContext = str4;
    }

    public /* synthetic */ ProviderDetails(String str, Boolean bool, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ ProviderDetails copy$default(ProviderDetails providerDetails, String str, Boolean bool, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = providerDetails.hdsDirectedId;
        }
        if ((i2 & 2) != 0) {
            bool = providerDetails.isCurrent;
        }
        if ((i2 & 4) != 0) {
            str2 = providerDetails.shortSessionId;
        }
        if ((i2 & 8) != 0) {
            str3 = providerDetails.transporterId;
        }
        if ((i2 & 16) != 0) {
            str4 = providerDetails.workHourContext;
        }
        String str5 = str4;
        String str6 = str2;
        return providerDetails.copy(str, bool, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHdsDirectedId() {
        return this.hdsDirectedId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsCurrent() {
        return this.isCurrent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShortSessionId() {
        return this.shortSessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWorkHourContext() {
        return this.workHourContext;
    }

    public final ProviderDetails copy(String hdsDirectedId, Boolean isCurrent, String shortSessionId, String transporterId, String workHourContext) {
        return new ProviderDetails(hdsDirectedId, isCurrent, shortSessionId, transporterId, workHourContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderDetails)) {
            return false;
        }
        ProviderDetails providerDetails = (ProviderDetails) other;
        return Intrinsics.areEqual(this.hdsDirectedId, providerDetails.hdsDirectedId) && Intrinsics.areEqual(this.isCurrent, providerDetails.isCurrent) && Intrinsics.areEqual(this.shortSessionId, providerDetails.shortSessionId) && Intrinsics.areEqual(this.transporterId, providerDetails.transporterId) && Intrinsics.areEqual(this.workHourContext, providerDetails.workHourContext);
    }

    public final String getHdsDirectedId() {
        return this.hdsDirectedId;
    }

    public final String getShortSessionId() {
        return this.shortSessionId;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getWorkHourContext() {
        return this.workHourContext;
    }

    public int hashCode() {
        String str = this.hdsDirectedId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.isCurrent;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        String str2 = this.shortSessionId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.transporterId;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.workHourContext;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean isCurrent() {
        return this.isCurrent;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProviderDetails(hdsDirectedId=");
        sb.append(this.hdsDirectedId);
        sb.append(", isCurrent=");
        sb.append(this.isCurrent);
        sb.append(", shortSessionId=");
        sb.append(this.shortSessionId);
        sb.append(", transporterId=");
        sb.append(this.transporterId);
        sb.append(", workHourContext=");
        return G$$ExternalSyntheticOutline0.m(sb, this.workHourContext, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
