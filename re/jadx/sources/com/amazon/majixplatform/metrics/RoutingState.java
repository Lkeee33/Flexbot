package com.amazon.majixplatform.metrics;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jh\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006+"}, d2 = {"Lcom/amazon/majixplatform/metrics/RoutingState;", "", "tripId", "", "requestId", "responseId", "currentSegmentId", "", "isUsingProvidedOriginSegment", "", "apiSource", "wayfindingMode", "addressId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTripId", "()Ljava/lang/String;", "getRequestId", "getResponseId", "getCurrentSegmentId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getApiSource", "getWayfindingMode", "getAddressId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/majixplatform/metrics/RoutingState;", "equals", "other", "hashCode", "", "toString", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutingState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FOLLOW_ME_NAV_DEFAULT_ID = "unguided";
    private final String addressId;
    private final String apiSource;
    private final Long currentSegmentId;
    private final Boolean isUsingProvidedOriginSegment;
    private final String requestId;
    private final String responseId;
    private final String tripId;
    private final String wayfindingMode;

    /* JADX INFO: compiled from: MetricsModels.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/majixplatform/metrics/RoutingState$Companion;", "", "<init>", "()V", "FOLLOW_ME_NAV_DEFAULT_ID", "", "makeDefaultFollowMeState", "Lcom/amazon/majixplatform/metrics/RoutingState;", "wayfindingMode", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoutingState makeDefaultFollowMeState(String wayfindingMode) {
            return new RoutingState(RoutingState.FOLLOW_ME_NAV_DEFAULT_ID, RoutingState.FOLLOW_ME_NAV_DEFAULT_ID, RoutingState.FOLLOW_ME_NAV_DEFAULT_ID, -1L, null, "", wayfindingMode, RoutingState.FOLLOW_ME_NAV_DEFAULT_ID);
        }
    }

    public RoutingState(String tripId, String requestId, String responseId, Long l2, Boolean bool, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        this.tripId = tripId;
        this.requestId = requestId;
        this.responseId = responseId;
        this.currentSegmentId = l2;
        this.isUsingProvidedOriginSegment = bool;
        this.apiSource = str;
        this.wayfindingMode = str2;
        this.addressId = str3;
    }

    public static /* synthetic */ RoutingState copy$default(RoutingState routingState, String str, String str2, String str3, Long l2, Boolean bool, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routingState.tripId;
        }
        if ((i2 & 2) != 0) {
            str2 = routingState.requestId;
        }
        if ((i2 & 4) != 0) {
            str3 = routingState.responseId;
        }
        if ((i2 & 8) != 0) {
            l2 = routingState.currentSegmentId;
        }
        if ((i2 & 16) != 0) {
            bool = routingState.isUsingProvidedOriginSegment;
        }
        if ((i2 & 32) != 0) {
            str4 = routingState.apiSource;
        }
        if ((i2 & 64) != 0) {
            str5 = routingState.wayfindingMode;
        }
        if ((i2 & 128) != 0) {
            str6 = routingState.addressId;
        }
        String str7 = str5;
        String str8 = str6;
        Boolean bool2 = bool;
        String str9 = str4;
        return routingState.copy(str, str2, str3, l2, bool2, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCurrentSegmentId() {
        return this.currentSegmentId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsUsingProvidedOriginSegment() {
        return this.isUsingProvidedOriginSegment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApiSource() {
        return this.apiSource;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWayfindingMode() {
        return this.wayfindingMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final RoutingState copy(String tripId, String requestId, String responseId, Long currentSegmentId, Boolean isUsingProvidedOriginSegment, String apiSource, String wayfindingMode, String addressId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        return new RoutingState(tripId, requestId, responseId, currentSegmentId, isUsingProvidedOriginSegment, apiSource, wayfindingMode, addressId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutingState)) {
            return false;
        }
        RoutingState routingState = (RoutingState) other;
        return Intrinsics.areEqual(this.tripId, routingState.tripId) && Intrinsics.areEqual(this.requestId, routingState.requestId) && Intrinsics.areEqual(this.responseId, routingState.responseId) && Intrinsics.areEqual(this.currentSegmentId, routingState.currentSegmentId) && Intrinsics.areEqual(this.isUsingProvidedOriginSegment, routingState.isUsingProvidedOriginSegment) && Intrinsics.areEqual(this.apiSource, routingState.apiSource) && Intrinsics.areEqual(this.wayfindingMode, routingState.wayfindingMode) && Intrinsics.areEqual(this.addressId, routingState.addressId);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getApiSource() {
        return this.apiSource;
    }

    public final Long getCurrentSegmentId() {
        return this.currentSegmentId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getResponseId() {
        return this.responseId;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final String getWayfindingMode() {
        return this.wayfindingMode;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.tripId.hashCode() * 31, 31, this.requestId), 31, this.responseId);
        Long l2 = this.currentSegmentId;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.isUsingProvidedOriginSegment;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.apiSource;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.wayfindingMode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final Boolean isUsingProvidedOriginSegment() {
        return this.isUsingProvidedOriginSegment;
    }

    public String toString() {
        String str = this.tripId;
        String str2 = this.requestId;
        String str3 = this.responseId;
        Long l2 = this.currentSegmentId;
        Boolean bool = this.isUsingProvidedOriginSegment;
        String str4 = this.apiSource;
        String str5 = this.wayfindingMode;
        String str6 = this.addressId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RoutingState(tripId=", str, ", requestId=", str2, ", responseId=");
        sbM.append(str3);
        sbM.append(", currentSegmentId=");
        sbM.append(l2);
        sbM.append(", isUsingProvidedOriginSegment=");
        CLElement$$ExternalSyntheticOutline0.m(bool, ", apiSource=", str4, ", wayfindingMode=", sbM);
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", addressId=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
