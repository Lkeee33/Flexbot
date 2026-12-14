package com.citibox.devices.domain.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleConnectionDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/citibox/devices/domain/models/BleConnectionDomainModel;", "", "mac", "", "serviceUuid", "characteristicWriteUuid", "characteristicNotificationUuid", "otaServiceUuid", "otaControlUuid", "otaDataUuid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCharacteristicNotificationUuid", "()Ljava/lang/String;", "getCharacteristicWriteUuid", "getMac", "getOtaControlUuid", "getOtaDataUuid", "getOtaServiceUuid", "getServiceUuid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BleConnectionDomainModel {
    public final String characteristicNotificationUuid;
    public final String characteristicWriteUuid;
    public final String mac;
    public final String otaControlUuid;
    public final String otaDataUuid;
    public final String otaServiceUuid;
    public final String serviceUuid;

    public BleConnectionDomainModel(String mac, String serviceUuid, String characteristicWriteUuid, String characteristicNotificationUuid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        Intrinsics.checkNotNullParameter(characteristicWriteUuid, "characteristicWriteUuid");
        Intrinsics.checkNotNullParameter(characteristicNotificationUuid, "characteristicNotificationUuid");
        this.mac = mac;
        this.serviceUuid = serviceUuid;
        this.characteristicWriteUuid = characteristicWriteUuid;
        this.characteristicNotificationUuid = characteristicNotificationUuid;
        this.otaServiceUuid = str;
        this.otaControlUuid = str2;
        this.otaDataUuid = str3;
    }

    public /* synthetic */ BleConnectionDomainModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7);
    }

    public static /* synthetic */ BleConnectionDomainModel copy$default(BleConnectionDomainModel bleConnectionDomainModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bleConnectionDomainModel.mac;
        }
        if ((i2 & 2) != 0) {
            str2 = bleConnectionDomainModel.serviceUuid;
        }
        if ((i2 & 4) != 0) {
            str3 = bleConnectionDomainModel.characteristicWriteUuid;
        }
        if ((i2 & 8) != 0) {
            str4 = bleConnectionDomainModel.characteristicNotificationUuid;
        }
        if ((i2 & 16) != 0) {
            str5 = bleConnectionDomainModel.otaServiceUuid;
        }
        if ((i2 & 32) != 0) {
            str6 = bleConnectionDomainModel.otaControlUuid;
        }
        if ((i2 & 64) != 0) {
            str7 = bleConnectionDomainModel.otaDataUuid;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return bleConnectionDomainModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceUuid() {
        return this.serviceUuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCharacteristicWriteUuid() {
        return this.characteristicWriteUuid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCharacteristicNotificationUuid() {
        return this.characteristicNotificationUuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOtaServiceUuid() {
        return this.otaServiceUuid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOtaControlUuid() {
        return this.otaControlUuid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOtaDataUuid() {
        return this.otaDataUuid;
    }

    public final BleConnectionDomainModel copy(String mac, String serviceUuid, String characteristicWriteUuid, String characteristicNotificationUuid, String otaServiceUuid, String otaControlUuid, String otaDataUuid) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        Intrinsics.checkNotNullParameter(characteristicWriteUuid, "characteristicWriteUuid");
        Intrinsics.checkNotNullParameter(characteristicNotificationUuid, "characteristicNotificationUuid");
        return new BleConnectionDomainModel(mac, serviceUuid, characteristicWriteUuid, characteristicNotificationUuid, otaServiceUuid, otaControlUuid, otaDataUuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BleConnectionDomainModel)) {
            return false;
        }
        BleConnectionDomainModel bleConnectionDomainModel = (BleConnectionDomainModel) other;
        return Intrinsics.areEqual(this.mac, bleConnectionDomainModel.mac) && Intrinsics.areEqual(this.serviceUuid, bleConnectionDomainModel.serviceUuid) && Intrinsics.areEqual(this.characteristicWriteUuid, bleConnectionDomainModel.characteristicWriteUuid) && Intrinsics.areEqual(this.characteristicNotificationUuid, bleConnectionDomainModel.characteristicNotificationUuid) && Intrinsics.areEqual(this.otaServiceUuid, bleConnectionDomainModel.otaServiceUuid) && Intrinsics.areEqual(this.otaControlUuid, bleConnectionDomainModel.otaControlUuid) && Intrinsics.areEqual(this.otaDataUuid, bleConnectionDomainModel.otaDataUuid);
    }

    public final String getCharacteristicNotificationUuid() {
        return this.characteristicNotificationUuid;
    }

    public final String getCharacteristicWriteUuid() {
        return this.characteristicWriteUuid;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getOtaControlUuid() {
        return this.otaControlUuid;
    }

    public final String getOtaDataUuid() {
        return this.otaDataUuid;
    }

    public final String getOtaServiceUuid() {
        return this.otaServiceUuid;
    }

    public final String getServiceUuid() {
        return this.serviceUuid;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.mac.hashCode() * 31, 31, this.serviceUuid), 31, this.characteristicWriteUuid), 31, this.characteristicNotificationUuid);
        String str = this.otaServiceUuid;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.otaControlUuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otaDataUuid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BleConnectionDomainModel(mac=", this.mac, ", serviceUuid=", this.serviceUuid, ", characteristicWriteUuid=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.characteristicWriteUuid, ", characteristicNotificationUuid=", this.characteristicNotificationUuid, ", otaServiceUuid=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.otaServiceUuid, ", otaControlUuid=", this.otaControlUuid, ", otaDataUuid=");
        return G$$ExternalSyntheticOutline0.m(sbM, this.otaDataUuid, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
