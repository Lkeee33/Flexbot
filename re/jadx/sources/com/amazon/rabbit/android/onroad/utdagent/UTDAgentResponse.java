package com.amazon.rabbit.android.onroad.utdagent;

import com.amazon.feedback.models.LoopConstants;
import com.amazon.lastmile.iot.beacon.detection.BeaconDetection;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDAgentModels.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/UTDAgentResponse;", "", "action", "", "reason", "message", "stopId", "substopId", "addressId", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "alternateDeliveryLocation", "Lcom/amazon/rabbit/android/onroad/utdagent/AlternateDeliveryLocation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/utdagent/AlternateDeliveryLocation;)V", "getAction", "()Ljava/lang/String;", "getReason", "getMessage", "getStopId", "getSubstopId", "getAddressId", "getTimestamp", "getAlternateDeliveryLocation", "()Lcom/amazon/rabbit/android/onroad/utdagent/AlternateDeliveryLocation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UTDAgentResponse {
    private final String action;

    @SerializedName(BeaconDetection.ADDRESS_ID)
    private final String addressId;

    @SerializedName("alternate_delivery_location")
    private final AlternateDeliveryLocation alternateDeliveryLocation;
    private final String message;
    private final String reason;

    @SerializedName("stop_id")
    private final String stopId;

    @SerializedName(LoopConstants.SUBSTOP_ID)
    private final String substopId;
    private final String timestamp;

    public UTDAgentResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, AlternateDeliveryLocation alternateDeliveryLocation) {
        this.action = str;
        this.reason = str2;
        this.message = str3;
        this.stopId = str4;
        this.substopId = str5;
        this.addressId = str6;
        this.timestamp = str7;
        this.alternateDeliveryLocation = alternateDeliveryLocation;
    }

    public static /* synthetic */ UTDAgentResponse copy$default(UTDAgentResponse uTDAgentResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, AlternateDeliveryLocation alternateDeliveryLocation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uTDAgentResponse.action;
        }
        if ((i2 & 2) != 0) {
            str2 = uTDAgentResponse.reason;
        }
        if ((i2 & 4) != 0) {
            str3 = uTDAgentResponse.message;
        }
        if ((i2 & 8) != 0) {
            str4 = uTDAgentResponse.stopId;
        }
        if ((i2 & 16) != 0) {
            str5 = uTDAgentResponse.substopId;
        }
        if ((i2 & 32) != 0) {
            str6 = uTDAgentResponse.addressId;
        }
        if ((i2 & 64) != 0) {
            str7 = uTDAgentResponse.timestamp;
        }
        if ((i2 & 128) != 0) {
            alternateDeliveryLocation = uTDAgentResponse.alternateDeliveryLocation;
        }
        String str8 = str7;
        AlternateDeliveryLocation alternateDeliveryLocation2 = alternateDeliveryLocation;
        String str9 = str5;
        String str10 = str6;
        return uTDAgentResponse.copy(str, str2, str3, str4, str9, str10, str8, alternateDeliveryLocation2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AlternateDeliveryLocation getAlternateDeliveryLocation() {
        return this.alternateDeliveryLocation;
    }

    public final UTDAgentResponse copy(String action, String reason, String message, String stopId, String substopId, String addressId, String timestamp, AlternateDeliveryLocation alternateDeliveryLocation) {
        return new UTDAgentResponse(action, reason, message, stopId, substopId, addressId, timestamp, alternateDeliveryLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UTDAgentResponse)) {
            return false;
        }
        UTDAgentResponse uTDAgentResponse = (UTDAgentResponse) other;
        return Intrinsics.areEqual(this.action, uTDAgentResponse.action) && Intrinsics.areEqual(this.reason, uTDAgentResponse.reason) && Intrinsics.areEqual(this.message, uTDAgentResponse.message) && Intrinsics.areEqual(this.stopId, uTDAgentResponse.stopId) && Intrinsics.areEqual(this.substopId, uTDAgentResponse.substopId) && Intrinsics.areEqual(this.addressId, uTDAgentResponse.addressId) && Intrinsics.areEqual(this.timestamp, uTDAgentResponse.timestamp) && Intrinsics.areEqual(this.alternateDeliveryLocation, uTDAgentResponse.alternateDeliveryLocation);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final AlternateDeliveryLocation getAlternateDeliveryLocation() {
        return this.alternateDeliveryLocation;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reason;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stopId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.substopId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.addressId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timestamp;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        AlternateDeliveryLocation alternateDeliveryLocation = this.alternateDeliveryLocation;
        return iHashCode7 + (alternateDeliveryLocation != null ? alternateDeliveryLocation.hashCode() : 0);
    }

    public String toString() {
        String str = this.action;
        String str2 = this.reason;
        String str3 = this.message;
        String str4 = this.stopId;
        String str5 = this.substopId;
        String str6 = this.addressId;
        String str7 = this.timestamp;
        AlternateDeliveryLocation alternateDeliveryLocation = this.alternateDeliveryLocation;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UTDAgentResponse(action=", str, ", reason=", str2, ", message=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", stopId=", str4, ", substopId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", addressId=", str6, ", timestamp=");
        sbM.append(str7);
        sbM.append(", alternateDeliveryLocation=");
        sbM.append(alternateDeliveryLocation);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
