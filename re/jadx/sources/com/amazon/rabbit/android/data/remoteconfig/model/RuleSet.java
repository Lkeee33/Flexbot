package com.amazon.rabbit.android.data.remoteconfig.model;

import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuleSet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/model/RuleSet;", "", "isoCountryCode", "", "serviceRegionId", ShipperContainerMessagePayload.SERVICE_AREA_ID, "deviceModel", "deviceManufacturer", "minimumOSVersion", "minimumRAMSize", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getIsoCountryCode", "()Ljava/lang/String;", "getServiceRegionId", "getServiceAreaId", "getDeviceModel", "getDeviceManufacturer", "getMinimumOSVersion", "getMinimumRAMSize", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/amazon/rabbit/android/data/remoteconfig/model/RuleSet;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidRemoteConfig-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RuleSet {
    private final String deviceManufacturer;
    private final String deviceModel;
    private final String isoCountryCode;
    private final String minimumOSVersion;
    private final Double minimumRAMSize;
    private final String serviceAreaId;
    private final String serviceRegionId;

    public RuleSet(String str, String str2, String str3, String str4, String str5, String str6, Double d2) {
        this.isoCountryCode = str;
        this.serviceRegionId = str2;
        this.serviceAreaId = str3;
        this.deviceModel = str4;
        this.deviceManufacturer = str5;
        this.minimumOSVersion = str6;
        this.minimumRAMSize = d2;
    }

    public static /* synthetic */ RuleSet copy$default(RuleSet ruleSet, String str, String str2, String str3, String str4, String str5, String str6, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ruleSet.isoCountryCode;
        }
        if ((i2 & 2) != 0) {
            str2 = ruleSet.serviceRegionId;
        }
        if ((i2 & 4) != 0) {
            str3 = ruleSet.serviceAreaId;
        }
        if ((i2 & 8) != 0) {
            str4 = ruleSet.deviceModel;
        }
        if ((i2 & 16) != 0) {
            str5 = ruleSet.deviceManufacturer;
        }
        if ((i2 & 32) != 0) {
            str6 = ruleSet.minimumOSVersion;
        }
        if ((i2 & 64) != 0) {
            d2 = ruleSet.minimumRAMSize;
        }
        String str7 = str6;
        Double d3 = d2;
        String str8 = str5;
        String str9 = str3;
        return ruleSet.copy(str, str2, str9, str4, str8, str7, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceRegionId() {
        return this.serviceRegionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinimumOSVersion() {
        return this.minimumOSVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMinimumRAMSize() {
        return this.minimumRAMSize;
    }

    public final RuleSet copy(String isoCountryCode, String serviceRegionId, String serviceAreaId, String deviceModel, String deviceManufacturer, String minimumOSVersion, Double minimumRAMSize) {
        return new RuleSet(isoCountryCode, serviceRegionId, serviceAreaId, deviceModel, deviceManufacturer, minimumOSVersion, minimumRAMSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuleSet)) {
            return false;
        }
        RuleSet ruleSet = (RuleSet) other;
        return Intrinsics.areEqual(this.isoCountryCode, ruleSet.isoCountryCode) && Intrinsics.areEqual(this.serviceRegionId, ruleSet.serviceRegionId) && Intrinsics.areEqual(this.serviceAreaId, ruleSet.serviceAreaId) && Intrinsics.areEqual(this.deviceModel, ruleSet.deviceModel) && Intrinsics.areEqual(this.deviceManufacturer, ruleSet.deviceManufacturer) && Intrinsics.areEqual(this.minimumOSVersion, ruleSet.minimumOSVersion) && Intrinsics.areEqual((Object) this.minimumRAMSize, (Object) ruleSet.minimumRAMSize);
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    public final String getMinimumOSVersion() {
        return this.minimumOSVersion;
    }

    public final Double getMinimumRAMSize() {
        return this.minimumRAMSize;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getServiceRegionId() {
        return this.serviceRegionId;
    }

    public int hashCode() {
        String str = this.isoCountryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serviceRegionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceAreaId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceModel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceManufacturer;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.minimumOSVersion;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d2 = this.minimumRAMSize;
        return iHashCode6 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        String str = this.isoCountryCode;
        String str2 = this.serviceRegionId;
        String str3 = this.serviceAreaId;
        String str4 = this.deviceModel;
        String str5 = this.deviceManufacturer;
        String str6 = this.minimumOSVersion;
        Double d2 = this.minimumRAMSize;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RuleSet(isoCountryCode=", str, ", serviceRegionId=", str2, ", serviceAreaId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deviceModel=", str4, ", deviceManufacturer=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", minimumOSVersion=", str6, ", minimumRAMSize=");
        sbM.append(d2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
