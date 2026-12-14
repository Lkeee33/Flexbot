package com.amazon.geospatial.offline.medas;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J\u008b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0014\u00106\u001a\u00020\u00132\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006;"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestMetadata;", "", BaseTexMexInfoProvider.CLIENT_ID, "", BaseTexMexInfoProvider.CLIENT_VERSION, "countryCode", "deviceId", BaseTexMexInfoProvider.OPERATING_AREA, DeviceInformationInspector.OS_VERSION, "deviceModel", "deviceManufacturer", "marketplaceId", "transporterContext", "Lcom/amazon/geospatial/offline/medas/TransporterContext;", "deviceStorage", "Lcom/amazon/geospatial/offline/medas/DeviceStorage;", "userPreferences", "Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestUserPreferences;", "useLatestVersion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/TransporterContext;Lcom/amazon/geospatial/offline/medas/DeviceStorage;Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestUserPreferences;Z)V", "getClientId", "()Ljava/lang/String;", "getClientVersion", "getCountryCode", "getDeviceId", "getOperatingArea", "getOsVersion", "getDeviceModel", "getDeviceManufacturer", "getMarketplaceId", "getTransporterContext", "()Lcom/amazon/geospatial/offline/medas/TransporterContext;", "getDeviceStorage", "()Lcom/amazon/geospatial/offline/medas/DeviceStorage;", "getUserPreferences", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestUserPreferences;", "getUseLatestVersion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasArtifactRequestMetadata {
    private final String clientId;
    private final String clientVersion;
    private final String countryCode;
    private final String deviceId;
    private final String deviceManufacturer;
    private final String deviceModel;
    private final DeviceStorage deviceStorage;
    private final String marketplaceId;
    private final String operatingArea;
    private final String osVersion;
    private final TransporterContext transporterContext;
    private final boolean useLatestVersion;
    private final MedasArtifactRequestUserPreferences userPreferences;

    public MedasArtifactRequestMetadata(String clientId, String clientVersion, String countryCode, String deviceId, String operatingArea, String osVersion, String deviceModel, String deviceManufacturer, String marketplaceId, TransporterContext transporterContext, DeviceStorage deviceStorage, MedasArtifactRequestUserPreferences userPreferences, boolean z2) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
        Intrinsics.checkNotNullParameter(deviceStorage, "deviceStorage");
        Intrinsics.checkNotNullParameter(userPreferences, "userPreferences");
        this.clientId = clientId;
        this.clientVersion = clientVersion;
        this.countryCode = countryCode;
        this.deviceId = deviceId;
        this.operatingArea = operatingArea;
        this.osVersion = osVersion;
        this.deviceModel = deviceModel;
        this.deviceManufacturer = deviceManufacturer;
        this.marketplaceId = marketplaceId;
        this.transporterContext = transporterContext;
        this.deviceStorage = deviceStorage;
        this.userPreferences = userPreferences;
        this.useLatestVersion = z2;
    }

    public /* synthetic */ MedasArtifactRequestMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, TransporterContext transporterContext, DeviceStorage deviceStorage, MedasArtifactRequestUserPreferences medasArtifactRequestUserPreferences, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, transporterContext, deviceStorage, medasArtifactRequestUserPreferences, (i2 & 4096) != 0 ? false : z2);
    }

    public static /* synthetic */ MedasArtifactRequestMetadata copy$default(MedasArtifactRequestMetadata medasArtifactRequestMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, TransporterContext transporterContext, DeviceStorage deviceStorage, MedasArtifactRequestUserPreferences medasArtifactRequestUserPreferences, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasArtifactRequestMetadata.clientId;
        }
        return medasArtifactRequestMetadata.copy(str, (i2 & 2) != 0 ? medasArtifactRequestMetadata.clientVersion : str2, (i2 & 4) != 0 ? medasArtifactRequestMetadata.countryCode : str3, (i2 & 8) != 0 ? medasArtifactRequestMetadata.deviceId : str4, (i2 & 16) != 0 ? medasArtifactRequestMetadata.operatingArea : str5, (i2 & 32) != 0 ? medasArtifactRequestMetadata.osVersion : str6, (i2 & 64) != 0 ? medasArtifactRequestMetadata.deviceModel : str7, (i2 & 128) != 0 ? medasArtifactRequestMetadata.deviceManufacturer : str8, (i2 & 256) != 0 ? medasArtifactRequestMetadata.marketplaceId : str9, (i2 & 512) != 0 ? medasArtifactRequestMetadata.transporterContext : transporterContext, (i2 & 1024) != 0 ? medasArtifactRequestMetadata.deviceStorage : deviceStorage, (i2 & 2048) != 0 ? medasArtifactRequestMetadata.userPreferences : medasArtifactRequestUserPreferences, (i2 & 4096) != 0 ? medasArtifactRequestMetadata.useLatestVersion : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TransporterContext getTransporterContext() {
        return this.transporterContext;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DeviceStorage getDeviceStorage() {
        return this.deviceStorage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MedasArtifactRequestUserPreferences getUserPreferences() {
        return this.userPreferences;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getUseLatestVersion() {
        return this.useLatestVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperatingArea() {
        return this.operatingArea;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final MedasArtifactRequestMetadata copy(String clientId, String clientVersion, String countryCode, String deviceId, String operatingArea, String osVersion, String deviceModel, String deviceManufacturer, String marketplaceId, TransporterContext transporterContext, DeviceStorage deviceStorage, MedasArtifactRequestUserPreferences userPreferences, boolean useLatestVersion) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
        Intrinsics.checkNotNullParameter(deviceStorage, "deviceStorage");
        Intrinsics.checkNotNullParameter(userPreferences, "userPreferences");
        return new MedasArtifactRequestMetadata(clientId, clientVersion, countryCode, deviceId, operatingArea, osVersion, deviceModel, deviceManufacturer, marketplaceId, transporterContext, deviceStorage, userPreferences, useLatestVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasArtifactRequestMetadata)) {
            return false;
        }
        MedasArtifactRequestMetadata medasArtifactRequestMetadata = (MedasArtifactRequestMetadata) other;
        return Intrinsics.areEqual(this.clientId, medasArtifactRequestMetadata.clientId) && Intrinsics.areEqual(this.clientVersion, medasArtifactRequestMetadata.clientVersion) && Intrinsics.areEqual(this.countryCode, medasArtifactRequestMetadata.countryCode) && Intrinsics.areEqual(this.deviceId, medasArtifactRequestMetadata.deviceId) && Intrinsics.areEqual(this.operatingArea, medasArtifactRequestMetadata.operatingArea) && Intrinsics.areEqual(this.osVersion, medasArtifactRequestMetadata.osVersion) && Intrinsics.areEqual(this.deviceModel, medasArtifactRequestMetadata.deviceModel) && Intrinsics.areEqual(this.deviceManufacturer, medasArtifactRequestMetadata.deviceManufacturer) && Intrinsics.areEqual(this.marketplaceId, medasArtifactRequestMetadata.marketplaceId) && Intrinsics.areEqual(this.transporterContext, medasArtifactRequestMetadata.transporterContext) && Intrinsics.areEqual(this.deviceStorage, medasArtifactRequestMetadata.deviceStorage) && Intrinsics.areEqual(this.userPreferences, medasArtifactRequestMetadata.userPreferences) && this.useLatestVersion == medasArtifactRequestMetadata.useLatestVersion;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final DeviceStorage getDeviceStorage() {
        return this.deviceStorage;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final String getOperatingArea() {
        return this.operatingArea;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final TransporterContext getTransporterContext() {
        return this.transporterContext;
    }

    public final boolean getUseLatestVersion() {
        return this.useLatestVersion;
    }

    public final MedasArtifactRequestUserPreferences getUserPreferences() {
        return this.userPreferences;
    }

    public int hashCode() {
        return Boolean.hashCode(this.useLatestVersion) + ((this.userPreferences.hashCode() + ((this.deviceStorage.hashCode() + ((this.transporterContext.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.clientId.hashCode() * 31, 31, this.clientVersion), 31, this.countryCode), 31, this.deviceId), 31, this.operatingArea), 31, this.osVersion), 31, this.deviceModel), 31, this.deviceManufacturer), 31, this.marketplaceId)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str = this.clientId;
        String str2 = this.clientVersion;
        String str3 = this.countryCode;
        String str4 = this.deviceId;
        String str5 = this.operatingArea;
        String str6 = this.osVersion;
        String str7 = this.deviceModel;
        String str8 = this.deviceManufacturer;
        String str9 = this.marketplaceId;
        TransporterContext transporterContext = this.transporterContext;
        DeviceStorage deviceStorage = this.deviceStorage;
        MedasArtifactRequestUserPreferences medasArtifactRequestUserPreferences = this.userPreferences;
        boolean z2 = this.useLatestVersion;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MedasArtifactRequestMetadata(clientId=", str, ", clientVersion=", str2, ", countryCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deviceId=", str4, ", operatingArea=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", osVersion=", str6, ", deviceModel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", deviceManufacturer=", str8, ", marketplaceId=");
        sbM.append(str9);
        sbM.append(", transporterContext=");
        sbM.append(transporterContext);
        sbM.append(", deviceStorage=");
        sbM.append(deviceStorage);
        sbM.append(", userPreferences=");
        sbM.append(medasArtifactRequestUserPreferences);
        sbM.append(", useLatestVersion=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
