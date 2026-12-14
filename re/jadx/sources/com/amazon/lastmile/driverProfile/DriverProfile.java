package com.amazon.lastmile.driverProfile;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.getlocationattributes.GetLocationAttributesTask;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverProfile.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008f\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00063"}, d2 = {"Lcom/amazon/lastmile/driverProfile/DriverProfile;", "", "token", "", "sessionStartTimestamp", "", "sessionId", "directedId", GetLocationAttributesTask.TRANSPORTER_COUNTRY, BaseTexMexInfoProvider.TRANSPORTER_TYPE, ShipperContainerMessagePayload.SERVICE_AREA_ID, "rabbitAppVersion", "rabbitAppFlavor", "phoneMake", "phoneModel", "phoneOs", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getSessionStartTimestamp", "()J", "getSessionId", "getDirectedId", "getTransporterCountry", "getTransporterType", "getServiceAreaId", "getRabbitAppVersion", "getRabbitAppFlavor", "getPhoneMake", "getPhoneModel", "getPhoneOs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "driver-profile-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverProfile {
    private final String directedId;
    private final String phoneMake;
    private final String phoneModel;
    private final String phoneOs;
    private final String rabbitAppFlavor;
    private final String rabbitAppVersion;
    private final String serviceAreaId;
    private final String sessionId;
    private final long sessionStartTimestamp;
    private final String token;
    private final String transporterCountry;
    private final String transporterType;

    public DriverProfile(String token, long j2, String sessionId, String directedId, String transporterCountry, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(directedId, "directedId");
        Intrinsics.checkNotNullParameter(transporterCountry, "transporterCountry");
        this.token = token;
        this.sessionStartTimestamp = j2;
        this.sessionId = sessionId;
        this.directedId = directedId;
        this.transporterCountry = transporterCountry;
        this.transporterType = str;
        this.serviceAreaId = str2;
        this.rabbitAppVersion = str3;
        this.rabbitAppFlavor = str4;
        this.phoneMake = str5;
        this.phoneModel = str6;
        this.phoneOs = str7;
        if (j2 <= 0) {
            throw new IllegalArgumentException("Session start timestamp must be positive");
        }
        if (sessionId.length() <= 0) {
            throw new IllegalArgumentException("Session id cannot be null or empty");
        }
        if (directedId.length() <= 0) {
            throw new IllegalArgumentException("directed id cannot be null or empty");
        }
        if (transporterCountry.length() <= 0) {
            throw new IllegalArgumentException("transporterCountry cannot be null or empty");
        }
    }

    public /* synthetic */ DriverProfile(String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j2, str2, str3, str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : str10, (i2 & 2048) != 0 ? null : str11);
    }

    public static /* synthetic */ DriverProfile copy$default(DriverProfile driverProfile, String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = driverProfile.token;
        }
        return driverProfile.copy(str, (i2 & 2) != 0 ? driverProfile.sessionStartTimestamp : j2, (i2 & 4) != 0 ? driverProfile.sessionId : str2, (i2 & 8) != 0 ? driverProfile.directedId : str3, (i2 & 16) != 0 ? driverProfile.transporterCountry : str4, (i2 & 32) != 0 ? driverProfile.transporterType : str5, (i2 & 64) != 0 ? driverProfile.serviceAreaId : str6, (i2 & 128) != 0 ? driverProfile.rabbitAppVersion : str7, (i2 & 256) != 0 ? driverProfile.rabbitAppFlavor : str8, (i2 & 512) != 0 ? driverProfile.phoneMake : str9, (i2 & 1024) != 0 ? driverProfile.phoneModel : str10, (i2 & 2048) != 0 ? driverProfile.phoneOs : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPhoneMake() {
        return this.phoneMake;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPhoneModel() {
        return this.phoneModel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPhoneOs() {
        return this.phoneOs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSessionStartTimestamp() {
        return this.sessionStartTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDirectedId() {
        return this.directedId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTransporterCountry() {
        return this.transporterCountry;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRabbitAppVersion() {
        return this.rabbitAppVersion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRabbitAppFlavor() {
        return this.rabbitAppFlavor;
    }

    public final DriverProfile copy(String token, long sessionStartTimestamp, String sessionId, String directedId, String transporterCountry, String transporterType, String serviceAreaId, String rabbitAppVersion, String rabbitAppFlavor, String phoneMake, String phoneModel, String phoneOs) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(directedId, "directedId");
        Intrinsics.checkNotNullParameter(transporterCountry, "transporterCountry");
        return new DriverProfile(token, sessionStartTimestamp, sessionId, directedId, transporterCountry, transporterType, serviceAreaId, rabbitAppVersion, rabbitAppFlavor, phoneMake, phoneModel, phoneOs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverProfile)) {
            return false;
        }
        DriverProfile driverProfile = (DriverProfile) other;
        return Intrinsics.areEqual(this.token, driverProfile.token) && this.sessionStartTimestamp == driverProfile.sessionStartTimestamp && Intrinsics.areEqual(this.sessionId, driverProfile.sessionId) && Intrinsics.areEqual(this.directedId, driverProfile.directedId) && Intrinsics.areEqual(this.transporterCountry, driverProfile.transporterCountry) && Intrinsics.areEqual(this.transporterType, driverProfile.transporterType) && Intrinsics.areEqual(this.serviceAreaId, driverProfile.serviceAreaId) && Intrinsics.areEqual(this.rabbitAppVersion, driverProfile.rabbitAppVersion) && Intrinsics.areEqual(this.rabbitAppFlavor, driverProfile.rabbitAppFlavor) && Intrinsics.areEqual(this.phoneMake, driverProfile.phoneMake) && Intrinsics.areEqual(this.phoneModel, driverProfile.phoneModel) && Intrinsics.areEqual(this.phoneOs, driverProfile.phoneOs);
    }

    public final String getDirectedId() {
        return this.directedId;
    }

    public final String getPhoneMake() {
        return this.phoneMake;
    }

    public final String getPhoneModel() {
        return this.phoneModel;
    }

    public final String getPhoneOs() {
        return this.phoneOs;
    }

    public final String getRabbitAppFlavor() {
        return this.rabbitAppFlavor;
    }

    public final String getRabbitAppVersion() {
        return this.rabbitAppVersion;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getSessionStartTimestamp() {
        return this.sessionStartTimestamp;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTransporterCountry() {
        return this.transporterCountry;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(this.token.hashCode() * 31, 31, this.sessionStartTimestamp), 31, this.sessionId), 31, this.directedId), 31, this.transporterCountry);
        String str = this.transporterType;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.serviceAreaId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rabbitAppVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rabbitAppFlavor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phoneMake;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.phoneModel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.phoneOs;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.token;
        long j2 = this.sessionStartTimestamp;
        String str2 = this.sessionId;
        String str3 = this.directedId;
        String str4 = this.transporterCountry;
        String str5 = this.transporterType;
        String str6 = this.serviceAreaId;
        String str7 = this.rabbitAppVersion;
        String str8 = this.rabbitAppFlavor;
        String str9 = this.phoneMake;
        String str10 = this.phoneModel;
        String str11 = this.phoneOs;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "DriverProfile(token=", str, ", sessionStartTimestamp=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", sessionId=", str2, ", directedId=", str3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", transporterCountry=", str4, ", transporterType=", str5);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", serviceAreaId=", str6, ", rabbitAppVersion=", str7);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", rabbitAppFlavor=", str8, ", phoneMake=", str9);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", phoneModel=", str10, ", phoneOs=", str11);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
