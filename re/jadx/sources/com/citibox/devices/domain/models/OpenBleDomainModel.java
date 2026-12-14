package com.citibox.devices.domain.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenBleDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006'"}, d2 = {"Lcom/citibox/devices/domain/models/OpenBleDomainModel;", "", MadsConstants.JSON_DEVICE_TOKEN, "", Constants.URL_ENCODING, "mac", "serviceUUID", "characteristicWriteUUID", "characteristicReadUUID", "otaServiceUUID", "otaControlUUID", "otaDataUUID", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCharacteristicReadUUID", "()Ljava/lang/String;", "getCharacteristicWriteUUID", "getDeviceToken", "getMac", "getOtaControlUUID", "getOtaDataUUID", "getOtaServiceUUID", "getServiceUUID", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class OpenBleDomainModel {
    public final String characteristicReadUUID;
    public final String characteristicWriteUUID;
    public final String deviceToken;
    public final String mac;
    public final String otaControlUUID;
    public final String otaDataUUID;
    public final String otaServiceUUID;
    public final String serviceUUID;
    public final String url;

    public OpenBleDomainModel(String deviceToken, String url, String mac, String serviceUUID, String characteristicWriteUUID, String characteristicReadUUID, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(serviceUUID, "serviceUUID");
        Intrinsics.checkNotNullParameter(characteristicWriteUUID, "characteristicWriteUUID");
        Intrinsics.checkNotNullParameter(characteristicReadUUID, "characteristicReadUUID");
        this.deviceToken = deviceToken;
        this.url = url;
        this.mac = mac;
        this.serviceUUID = serviceUUID;
        this.characteristicWriteUUID = characteristicWriteUUID;
        this.characteristicReadUUID = characteristicReadUUID;
        this.otaServiceUUID = str;
        this.otaControlUUID = str2;
        this.otaDataUUID = str3;
    }

    public static /* synthetic */ OpenBleDomainModel copy$default(OpenBleDomainModel openBleDomainModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = openBleDomainModel.deviceToken;
        }
        if ((i2 & 2) != 0) {
            str2 = openBleDomainModel.url;
        }
        if ((i2 & 4) != 0) {
            str3 = openBleDomainModel.mac;
        }
        if ((i2 & 8) != 0) {
            str4 = openBleDomainModel.serviceUUID;
        }
        if ((i2 & 16) != 0) {
            str5 = openBleDomainModel.characteristicWriteUUID;
        }
        if ((i2 & 32) != 0) {
            str6 = openBleDomainModel.characteristicReadUUID;
        }
        if ((i2 & 64) != 0) {
            str7 = openBleDomainModel.otaServiceUUID;
        }
        if ((i2 & 128) != 0) {
            str8 = openBleDomainModel.otaControlUUID;
        }
        if ((i2 & 256) != 0) {
            str9 = openBleDomainModel.otaDataUUID;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return openBleDomainModel.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServiceUUID() {
        return this.serviceUUID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCharacteristicWriteUUID() {
        return this.characteristicWriteUUID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCharacteristicReadUUID() {
        return this.characteristicReadUUID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOtaServiceUUID() {
        return this.otaServiceUUID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOtaControlUUID() {
        return this.otaControlUUID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOtaDataUUID() {
        return this.otaDataUUID;
    }

    public final OpenBleDomainModel copy(String deviceToken, String url, String mac, String serviceUUID, String characteristicWriteUUID, String characteristicReadUUID, String otaServiceUUID, String otaControlUUID, String otaDataUUID) {
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(serviceUUID, "serviceUUID");
        Intrinsics.checkNotNullParameter(characteristicWriteUUID, "characteristicWriteUUID");
        Intrinsics.checkNotNullParameter(characteristicReadUUID, "characteristicReadUUID");
        return new OpenBleDomainModel(deviceToken, url, mac, serviceUUID, characteristicWriteUUID, characteristicReadUUID, otaServiceUUID, otaControlUUID, otaDataUUID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenBleDomainModel)) {
            return false;
        }
        OpenBleDomainModel openBleDomainModel = (OpenBleDomainModel) other;
        return Intrinsics.areEqual(this.deviceToken, openBleDomainModel.deviceToken) && Intrinsics.areEqual(this.url, openBleDomainModel.url) && Intrinsics.areEqual(this.mac, openBleDomainModel.mac) && Intrinsics.areEqual(this.serviceUUID, openBleDomainModel.serviceUUID) && Intrinsics.areEqual(this.characteristicWriteUUID, openBleDomainModel.characteristicWriteUUID) && Intrinsics.areEqual(this.characteristicReadUUID, openBleDomainModel.characteristicReadUUID) && Intrinsics.areEqual(this.otaServiceUUID, openBleDomainModel.otaServiceUUID) && Intrinsics.areEqual(this.otaControlUUID, openBleDomainModel.otaControlUUID) && Intrinsics.areEqual(this.otaDataUUID, openBleDomainModel.otaDataUUID);
    }

    public final String getCharacteristicReadUUID() {
        return this.characteristicReadUUID;
    }

    public final String getCharacteristicWriteUUID() {
        return this.characteristicWriteUUID;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getOtaControlUUID() {
        return this.otaControlUUID;
    }

    public final String getOtaDataUUID() {
        return this.otaDataUUID;
    }

    public final String getOtaServiceUUID() {
        return this.otaServiceUUID;
    }

    public final String getServiceUUID() {
        return this.serviceUUID;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.deviceToken.hashCode() * 31, 31, this.url), 31, this.mac), 31, this.serviceUUID), 31, this.characteristicWriteUUID), 31, this.characteristicReadUUID);
        String str = this.otaServiceUUID;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.otaControlUUID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otaDataUUID;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("OpenBleDomainModel(deviceToken=", this.deviceToken, ", url=", this.url, ", mac=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.mac, ", serviceUUID=", this.serviceUUID, ", characteristicWriteUUID=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.characteristicWriteUUID, ", characteristicReadUUID=", this.characteristicReadUUID, ", otaServiceUUID=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.otaServiceUUID, ", otaControlUUID=", this.otaControlUUID, ", otaDataUUID=");
        return G$$ExternalSyntheticOutline0.m(sbM, this.otaDataUUID, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
