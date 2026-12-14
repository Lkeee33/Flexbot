package com.amazon.rabbit.android.accessinformation.api.navigation;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonArray;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessGuidanceInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceInput;", "", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "stopId", "addressId", "substopKey", "substopKeysList", "Lcom/google/gson/JsonArray;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonArray;)V", "getGuidanceId", "()Ljava/lang/String;", "getTransportRequestId", "getAccessPointId", "getStopId", "getAddressId", "getSubstopKey", "getSubstopKeysList", "()Lcom/google/gson/JsonArray;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureAccessGuidanceInput {
    private final String accessPointId;
    private final String addressId;
    private final String guidanceId;
    private final String stopId;
    private final String substopKey;
    private final JsonArray substopKeysList;
    private final String transportRequestId;

    public SecureAccessGuidanceInput(String guidanceId, String transportRequestId, String accessPointId, String stopId, String addressId, String substopKey, JsonArray substopKeysList) {
        Intrinsics.checkNotNullParameter(guidanceId, "guidanceId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopKeysList, "substopKeysList");
        this.guidanceId = guidanceId;
        this.transportRequestId = transportRequestId;
        this.accessPointId = accessPointId;
        this.stopId = stopId;
        this.addressId = addressId;
        this.substopKey = substopKey;
        this.substopKeysList = substopKeysList;
    }

    public static /* synthetic */ SecureAccessGuidanceInput copy$default(SecureAccessGuidanceInput secureAccessGuidanceInput, String str, String str2, String str3, String str4, String str5, String str6, JsonArray jsonArray, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secureAccessGuidanceInput.guidanceId;
        }
        if ((i2 & 2) != 0) {
            str2 = secureAccessGuidanceInput.transportRequestId;
        }
        if ((i2 & 4) != 0) {
            str3 = secureAccessGuidanceInput.accessPointId;
        }
        if ((i2 & 8) != 0) {
            str4 = secureAccessGuidanceInput.stopId;
        }
        if ((i2 & 16) != 0) {
            str5 = secureAccessGuidanceInput.addressId;
        }
        if ((i2 & 32) != 0) {
            str6 = secureAccessGuidanceInput.substopKey;
        }
        if ((i2 & 64) != 0) {
            jsonArray = secureAccessGuidanceInput.substopKeysList;
        }
        String str7 = str6;
        JsonArray jsonArray2 = jsonArray;
        String str8 = str5;
        String str9 = str3;
        return secureAccessGuidanceInput.copy(str, str2, str9, str4, str8, str7, jsonArray2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuidanceId() {
        return this.guidanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final JsonArray getSubstopKeysList() {
        return this.substopKeysList;
    }

    public final SecureAccessGuidanceInput copy(String guidanceId, String transportRequestId, String accessPointId, String stopId, String addressId, String substopKey, JsonArray substopKeysList) {
        Intrinsics.checkNotNullParameter(guidanceId, "guidanceId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopKeysList, "substopKeysList");
        return new SecureAccessGuidanceInput(guidanceId, transportRequestId, accessPointId, stopId, addressId, substopKey, substopKeysList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureAccessGuidanceInput)) {
            return false;
        }
        SecureAccessGuidanceInput secureAccessGuidanceInput = (SecureAccessGuidanceInput) other;
        return Intrinsics.areEqual(this.guidanceId, secureAccessGuidanceInput.guidanceId) && Intrinsics.areEqual(this.transportRequestId, secureAccessGuidanceInput.transportRequestId) && Intrinsics.areEqual(this.accessPointId, secureAccessGuidanceInput.accessPointId) && Intrinsics.areEqual(this.stopId, secureAccessGuidanceInput.stopId) && Intrinsics.areEqual(this.addressId, secureAccessGuidanceInput.addressId) && Intrinsics.areEqual(this.substopKey, secureAccessGuidanceInput.substopKey) && Intrinsics.areEqual(this.substopKeysList, secureAccessGuidanceInput.substopKeysList);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getGuidanceId() {
        return this.guidanceId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final JsonArray getSubstopKeysList() {
        return this.substopKeysList;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        return this.substopKeysList.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.transportRequestId), 31, this.accessPointId), 31, this.stopId), 31, this.addressId), 31, this.substopKey);
    }

    public String toString() {
        String str = this.guidanceId;
        String str2 = this.transportRequestId;
        String str3 = this.accessPointId;
        String str4 = this.stopId;
        String str5 = this.addressId;
        String str6 = this.substopKey;
        JsonArray jsonArray = this.substopKeysList;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SecureAccessGuidanceInput(guidanceId=", str, ", transportRequestId=", str2, ", accessPointId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", stopId=", str4, ", addressId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", substopKey=", str6, ", substopKeysList=");
        sbM.append(jsonArray);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
