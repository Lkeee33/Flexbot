package com.amazon.geospatial.offline.discovery;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0014\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "", "marketplaceId", "", BaseTexMexInfoProvider.CLIENT_ID, BaseTexMexInfoProvider.CLIENT_VERSION, DeviceInformationInspector.OS_VERSION, "deviceId", "countryCode", BaseTexMexInfoProvider.OPERATING_AREA, "transporterContext", "Lcom/amazon/geospatial/offline/discovery/TransporterContext;", "userPreferences", "Lcom/amazon/geospatial/offline/discovery/UserPreferences;", "deviceModel", "deviceManufacturer", "useLatestVersion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/TransporterContext;Lcom/amazon/geospatial/offline/discovery/UserPreferences;Ljava/lang/String;Ljava/lang/String;Z)V", "getMarketplaceId", "()Ljava/lang/String;", "getClientId", "getClientVersion", "getOsVersion", "getDeviceId", "getCountryCode", "getOperatingArea", "getTransporterContext", "()Lcom/amazon/geospatial/offline/discovery/TransporterContext;", "getUserPreferences", "()Lcom/amazon/geospatial/offline/discovery/UserPreferences;", "getDeviceModel", "getDeviceManufacturer", "getUseLatestVersion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManifestMetadata {
    private final String clientId;
    private final String clientVersion;
    private final String countryCode;
    private final String deviceId;
    private final String deviceManufacturer;
    private final String deviceModel;
    private final String marketplaceId;
    private final String operatingArea;
    private final String osVersion;
    private final TransporterContext transporterContext;
    private final boolean useLatestVersion;
    private final UserPreferences userPreferences;

    public ManifestMetadata(String marketplaceId, String clientId, String clientVersion, String osVersion, String deviceId, String countryCode, String operatingArea, TransporterContext transporterContext, UserPreferences userPreferences, String deviceModel, String deviceManufacturer, boolean z2) {
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
        Intrinsics.checkNotNullParameter(userPreferences, "userPreferences");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        this.marketplaceId = marketplaceId;
        this.clientId = clientId;
        this.clientVersion = clientVersion;
        this.osVersion = osVersion;
        this.deviceId = deviceId;
        this.countryCode = countryCode;
        this.operatingArea = operatingArea;
        this.transporterContext = transporterContext;
        this.userPreferences = userPreferences;
        this.deviceModel = deviceModel;
        this.deviceManufacturer = deviceManufacturer;
        this.useLatestVersion = z2;
    }

    public static /* synthetic */ ManifestMetadata copy$default(ManifestMetadata manifestMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, TransporterContext transporterContext, UserPreferences userPreferences, String str8, String str9, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manifestMetadata.marketplaceId;
        }
        if ((i2 & 2) != 0) {
            str2 = manifestMetadata.clientId;
        }
        if ((i2 & 4) != 0) {
            str3 = manifestMetadata.clientVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = manifestMetadata.osVersion;
        }
        if ((i2 & 16) != 0) {
            str5 = manifestMetadata.deviceId;
        }
        if ((i2 & 32) != 0) {
            str6 = manifestMetadata.countryCode;
        }
        if ((i2 & 64) != 0) {
            str7 = manifestMetadata.operatingArea;
        }
        if ((i2 & 128) != 0) {
            transporterContext = manifestMetadata.transporterContext;
        }
        if ((i2 & 256) != 0) {
            userPreferences = manifestMetadata.userPreferences;
        }
        if ((i2 & 512) != 0) {
            str8 = manifestMetadata.deviceModel;
        }
        if ((i2 & 1024) != 0) {
            str9 = manifestMetadata.deviceManufacturer;
        }
        if ((i2 & 2048) != 0) {
            z2 = manifestMetadata.useLatestVersion;
        }
        String str10 = str9;
        boolean z3 = z2;
        UserPreferences userPreferences2 = userPreferences;
        String str11 = str8;
        String str12 = str7;
        TransporterContext transporterContext2 = transporterContext;
        String str13 = str5;
        String str14 = str6;
        return manifestMetadata.copy(str, str2, str3, str4, str13, str14, str12, transporterContext2, userPreferences2, str11, str10, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getUseLatestVersion() {
        return this.useLatestVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOperatingArea() {
        return this.operatingArea;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TransporterContext getTransporterContext() {
        return this.transporterContext;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final UserPreferences getUserPreferences() {
        return this.userPreferences;
    }

    public final ManifestMetadata copy(String marketplaceId, String clientId, String clientVersion, String osVersion, String deviceId, String countryCode, String operatingArea, TransporterContext transporterContext, UserPreferences userPreferences, String deviceModel, String deviceManufacturer, boolean useLatestVersion) {
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
        Intrinsics.checkNotNullParameter(userPreferences, "userPreferences");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        return new ManifestMetadata(marketplaceId, clientId, clientVersion, osVersion, deviceId, countryCode, operatingArea, transporterContext, userPreferences, deviceModel, deviceManufacturer, useLatestVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestMetadata)) {
            return false;
        }
        ManifestMetadata manifestMetadata = (ManifestMetadata) other;
        return Intrinsics.areEqual(this.marketplaceId, manifestMetadata.marketplaceId) && Intrinsics.areEqual(this.clientId, manifestMetadata.clientId) && Intrinsics.areEqual(this.clientVersion, manifestMetadata.clientVersion) && Intrinsics.areEqual(this.osVersion, manifestMetadata.osVersion) && Intrinsics.areEqual(this.deviceId, manifestMetadata.deviceId) && Intrinsics.areEqual(this.countryCode, manifestMetadata.countryCode) && Intrinsics.areEqual(this.operatingArea, manifestMetadata.operatingArea) && Intrinsics.areEqual(this.transporterContext, manifestMetadata.transporterContext) && Intrinsics.areEqual(this.userPreferences, manifestMetadata.userPreferences) && Intrinsics.areEqual(this.deviceModel, manifestMetadata.deviceModel) && Intrinsics.areEqual(this.deviceManufacturer, manifestMetadata.deviceManufacturer) && this.useLatestVersion == manifestMetadata.useLatestVersion;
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

    public final UserPreferences getUserPreferences() {
        return this.userPreferences;
    }

    public int hashCode() {
        return Boolean.hashCode(this.useLatestVersion) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.userPreferences.hashCode() + ((this.transporterContext.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.marketplaceId.hashCode() * 31, 31, this.clientId), 31, this.clientVersion), 31, this.osVersion), 31, this.deviceId), 31, this.countryCode), 31, this.operatingArea)) * 31)) * 31, 31, this.deviceModel), 31, this.deviceManufacturer);
    }

    public String toString() {
        String str = this.marketplaceId;
        String str2 = this.clientId;
        String str3 = this.clientVersion;
        String str4 = this.osVersion;
        String str5 = this.deviceId;
        String str6 = this.countryCode;
        String str7 = this.operatingArea;
        TransporterContext transporterContext = this.transporterContext;
        UserPreferences userPreferences = this.userPreferences;
        String str8 = this.deviceModel;
        String str9 = this.deviceManufacturer;
        boolean z2 = this.useLatestVersion;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ManifestMetadata(marketplaceId=", str, ", clientId=", str2, ", clientVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", osVersion=", str4, ", deviceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", countryCode=", str6, ", operatingArea=");
        sbM.append(str7);
        sbM.append(", transporterContext=");
        sbM.append(transporterContext);
        sbM.append(", userPreferences=");
        sbM.append(userPreferences);
        sbM.append(", deviceModel=");
        sbM.append(str8);
        sbM.append(", deviceManufacturer=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str9, ", useLatestVersion=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z2);
    }
}
