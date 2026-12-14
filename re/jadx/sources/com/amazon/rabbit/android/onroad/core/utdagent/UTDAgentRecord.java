package com.amazon.rabbit.android.onroad.core.utdagent;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDAgentRecord.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0012HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0015HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010D\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÜ\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010HJ\u0014\u0010I\u001a\u00020\u00122\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010K\u001a\u00020LHÖ\u0081\u0004J\n\u0010M\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001d¨\u0006N"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecord;", "", "requestId", "", "stopId", "substopId", "transporterId", "routeId", "addressId", "contactStatus", "Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactStatus;", "contactType", "Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactType;", "responseType", "Lcom/amazon/rabbit/android/onroad/core/utdagent/ResponseType;", "event", "agentMessage", "isSuccess", "", "failureReason", "requestTimestamp", "", "responseTimestamp", "expiryTimestamp", "overrideDestination", "trHash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactStatus;Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactType;Lcom/amazon/rabbit/android/onroad/core/utdagent/ResponseType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getStopId", "getSubstopId", "getTransporterId", "getRouteId", "getAddressId", "getContactStatus", "()Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactStatus;", "getContactType", "()Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactType;", "getResponseType", "()Lcom/amazon/rabbit/android/onroad/core/utdagent/ResponseType;", "getEvent", "getAgentMessage", "()Z", "getFailureReason", "getRequestTimestamp", "()J", "getResponseTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpiryTimestamp", "getOverrideDestination", "getTrHash", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactStatus;Lcom/amazon/rabbit/android/onroad/core/utdagent/ContactType;Lcom/amazon/rabbit/android/onroad/core/utdagent/ResponseType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecord;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UTDAgentRecord {
    private final String addressId;
    private final String agentMessage;
    private final ContactStatus contactStatus;
    private final ContactType contactType;
    private final String event;
    private final Long expiryTimestamp;
    private final String failureReason;
    private final boolean isSuccess;
    private final String overrideDestination;
    private final String requestId;
    private final long requestTimestamp;
    private final Long responseTimestamp;
    private final ResponseType responseType;
    private final String routeId;
    private final String stopId;
    private final String substopId;
    private final String trHash;
    private final String transporterId;

    public UTDAgentRecord(String requestId, String stopId, String str, String str2, String str3, String str4, ContactStatus contactStatus, ContactType contactType, ResponseType responseType, String str5, String str6, boolean z2, String str7, long j2, Long l2, Long l3, String str8, String str9) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(contactStatus, "contactStatus");
        this.requestId = requestId;
        this.stopId = stopId;
        this.substopId = str;
        this.transporterId = str2;
        this.routeId = str3;
        this.addressId = str4;
        this.contactStatus = contactStatus;
        this.contactType = contactType;
        this.responseType = responseType;
        this.event = str5;
        this.agentMessage = str6;
        this.isSuccess = z2;
        this.failureReason = str7;
        this.requestTimestamp = j2;
        this.responseTimestamp = l2;
        this.expiryTimestamp = l3;
        this.overrideDestination = str8;
        this.trHash = str9;
    }

    public /* synthetic */ UTDAgentRecord(String str, String str2, String str3, String str4, String str5, String str6, ContactStatus contactStatus, ContactType contactType, ResponseType responseType, String str7, String str8, boolean z2, String str9, long j2, Long l2, Long l3, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, contactStatus, (i2 & 128) != 0 ? null : contactType, (i2 & 256) != 0 ? null : responseType, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : str8, (i2 & 2048) != 0 ? false : z2, (i2 & 4096) != 0 ? null : str9, j2, (i2 & 16384) != 0 ? null : l2, (32768 & i2) != 0 ? null : l3, (65536 & i2) != 0 ? null : str10, (i2 & 131072) != 0 ? null : str11);
    }

    public static /* synthetic */ UTDAgentRecord copy$default(UTDAgentRecord uTDAgentRecord, String str, String str2, String str3, String str4, String str5, String str6, ContactStatus contactStatus, ContactType contactType, ResponseType responseType, String str7, String str8, boolean z2, String str9, long j2, Long l2, Long l3, String str10, String str11, int i2, Object obj) {
        String str12;
        String str13;
        String str14 = (i2 & 1) != 0 ? uTDAgentRecord.requestId : str;
        String str15 = (i2 & 2) != 0 ? uTDAgentRecord.stopId : str2;
        String str16 = (i2 & 4) != 0 ? uTDAgentRecord.substopId : str3;
        String str17 = (i2 & 8) != 0 ? uTDAgentRecord.transporterId : str4;
        String str18 = (i2 & 16) != 0 ? uTDAgentRecord.routeId : str5;
        String str19 = (i2 & 32) != 0 ? uTDAgentRecord.addressId : str6;
        ContactStatus contactStatus2 = (i2 & 64) != 0 ? uTDAgentRecord.contactStatus : contactStatus;
        ContactType contactType2 = (i2 & 128) != 0 ? uTDAgentRecord.contactType : contactType;
        ResponseType responseType2 = (i2 & 256) != 0 ? uTDAgentRecord.responseType : responseType;
        String str20 = (i2 & 512) != 0 ? uTDAgentRecord.event : str7;
        String str21 = (i2 & 1024) != 0 ? uTDAgentRecord.agentMessage : str8;
        boolean z3 = (i2 & 2048) != 0 ? uTDAgentRecord.isSuccess : z2;
        String str22 = (i2 & 4096) != 0 ? uTDAgentRecord.failureReason : str9;
        String str23 = str14;
        String str24 = str15;
        long j3 = (i2 & 8192) != 0 ? uTDAgentRecord.requestTimestamp : j2;
        Long l4 = (i2 & 16384) != 0 ? uTDAgentRecord.responseTimestamp : l2;
        Long l5 = (i2 & 32768) != 0 ? uTDAgentRecord.expiryTimestamp : l3;
        String str25 = (i2 & 65536) != 0 ? uTDAgentRecord.overrideDestination : str10;
        if ((i2 & 131072) != 0) {
            str13 = str25;
            str12 = uTDAgentRecord.trHash;
        } else {
            str12 = str11;
            str13 = str25;
        }
        return uTDAgentRecord.copy(str23, str24, str16, str17, str18, str19, contactStatus2, contactType2, responseType2, str20, str21, z3, str22, j3, l4, l5, str13, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAgentMessage() {
        return this.agentMessage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getResponseTimestamp() {
        return this.responseTimestamp;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOverrideDestination() {
        return this.overrideDestination;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTrHash() {
        return this.trHash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ContactStatus getContactStatus() {
        return this.contactStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ContactType getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ResponseType getResponseType() {
        return this.responseType;
    }

    public final UTDAgentRecord copy(String requestId, String stopId, String substopId, String transporterId, String routeId, String addressId, ContactStatus contactStatus, ContactType contactType, ResponseType responseType, String event, String agentMessage, boolean isSuccess, String failureReason, long requestTimestamp, Long responseTimestamp, Long expiryTimestamp, String overrideDestination, String trHash) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(contactStatus, "contactStatus");
        return new UTDAgentRecord(requestId, stopId, substopId, transporterId, routeId, addressId, contactStatus, contactType, responseType, event, agentMessage, isSuccess, failureReason, requestTimestamp, responseTimestamp, expiryTimestamp, overrideDestination, trHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UTDAgentRecord)) {
            return false;
        }
        UTDAgentRecord uTDAgentRecord = (UTDAgentRecord) other;
        return Intrinsics.areEqual(this.requestId, uTDAgentRecord.requestId) && Intrinsics.areEqual(this.stopId, uTDAgentRecord.stopId) && Intrinsics.areEqual(this.substopId, uTDAgentRecord.substopId) && Intrinsics.areEqual(this.transporterId, uTDAgentRecord.transporterId) && Intrinsics.areEqual(this.routeId, uTDAgentRecord.routeId) && Intrinsics.areEqual(this.addressId, uTDAgentRecord.addressId) && this.contactStatus == uTDAgentRecord.contactStatus && this.contactType == uTDAgentRecord.contactType && this.responseType == uTDAgentRecord.responseType && Intrinsics.areEqual(this.event, uTDAgentRecord.event) && Intrinsics.areEqual(this.agentMessage, uTDAgentRecord.agentMessage) && this.isSuccess == uTDAgentRecord.isSuccess && Intrinsics.areEqual(this.failureReason, uTDAgentRecord.failureReason) && this.requestTimestamp == uTDAgentRecord.requestTimestamp && Intrinsics.areEqual(this.responseTimestamp, uTDAgentRecord.responseTimestamp) && Intrinsics.areEqual(this.expiryTimestamp, uTDAgentRecord.expiryTimestamp) && Intrinsics.areEqual(this.overrideDestination, uTDAgentRecord.overrideDestination) && Intrinsics.areEqual(this.trHash, uTDAgentRecord.trHash);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getAgentMessage() {
        return this.agentMessage;
    }

    public final ContactStatus getContactStatus() {
        return this.contactStatus;
    }

    public final ContactType getContactType() {
        return this.contactType;
    }

    public final String getEvent() {
        return this.event;
    }

    public final Long getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final String getOverrideDestination() {
        return this.overrideDestination;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    public final Long getResponseTimestamp() {
        return this.responseTimestamp;
    }

    public final ResponseType getResponseType() {
        return this.responseType;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public final String getTrHash() {
        return this.trHash;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.stopId);
        String str = this.substopId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transporterId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.routeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressId;
        int iHashCode4 = (this.contactStatus.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        ContactType contactType = this.contactType;
        int iHashCode5 = (iHashCode4 + (contactType == null ? 0 : contactType.hashCode())) * 31;
        ResponseType responseType = this.responseType;
        int iHashCode6 = (iHashCode5 + (responseType == null ? 0 : responseType.hashCode())) * 31;
        String str5 = this.event;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.agentMessage;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.isSuccess);
        String str7 = this.failureReason;
        int iM3 = F$$ExternalSyntheticOutline1.m((iM2 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.requestTimestamp);
        Long l2 = this.responseTimestamp;
        int iHashCode8 = (iM3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.expiryTimestamp;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str8 = this.overrideDestination;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.trHash;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.stopId;
        String str3 = this.substopId;
        String str4 = this.transporterId;
        String str5 = this.routeId;
        String str6 = this.addressId;
        ContactStatus contactStatus = this.contactStatus;
        ContactType contactType = this.contactType;
        ResponseType responseType = this.responseType;
        String str7 = this.event;
        String str8 = this.agentMessage;
        boolean z2 = this.isSuccess;
        String str9 = this.failureReason;
        long j2 = this.requestTimestamp;
        Long l2 = this.responseTimestamp;
        Long l3 = this.expiryTimestamp;
        String str10 = this.overrideDestination;
        String str11 = this.trHash;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UTDAgentRecord(requestId=", str, ", stopId=", str2, ", substopId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", transporterId=", str4, ", routeId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", addressId=", str6, ", contactStatus=");
        sbM.append(contactStatus);
        sbM.append(", contactType=");
        sbM.append(contactType);
        sbM.append(", responseType=");
        sbM.append(responseType);
        sbM.append(", event=");
        sbM.append(str7);
        sbM.append(", agentMessage=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str8, ", isSuccess=", ", failureReason=", sbM, z2);
        Z$$ExternalSyntheticOutline0.m(j2, str9, ", requestTimestamp=", sbM);
        sbM.append(", responseTimestamp=");
        sbM.append(l2);
        sbM.append(", expiryTimestamp=");
        sbM.append(l3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", overrideDestination=", str10, ", trHash=", str11);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
