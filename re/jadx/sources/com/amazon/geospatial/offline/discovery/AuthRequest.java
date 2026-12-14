package com.amazon.geospatial.offline.discovery;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/AuthRequest;", "", "marketplaceId", "", BaseTexMexInfoProvider.CLIENT_ID, BaseTexMexInfoProvider.CLIENT_VERSION, DeviceInformationInspector.OS_VERSION, "deviceId", "countryCode", BaseTexMexInfoProvider.OPERATING_AREA, "transporterContext", "Lcom/amazon/geospatial/offline/discovery/TransporterContext;", "deviceModel", "deviceManufacturer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/TransporterContext;Ljava/lang/String;Ljava/lang/String;)V", "getMarketplaceId", "()Ljava/lang/String;", "getClientId", "getClientVersion", "getOsVersion", "getDeviceId", "getCountryCode", "getOperatingArea", "getTransporterContext", "()Lcom/amazon/geospatial/offline/discovery/TransporterContext;", "getDeviceModel", "getDeviceManufacturer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AuthRequest {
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

    public AuthRequest(String marketplaceId, String clientId, String clientVersion, String osVersion, String deviceId, String countryCode, String operatingArea, TransporterContext transporterContext, String deviceModel, String deviceManufacturer) {
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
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
        this.deviceModel = deviceModel;
        this.deviceManufacturer = deviceManufacturer;
    }

    public static /* synthetic */ AuthRequest copy$default(AuthRequest authRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, TransporterContext transporterContext, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = authRequest.marketplaceId;
        }
        if ((i2 & 2) != 0) {
            str2 = authRequest.clientId;
        }
        if ((i2 & 4) != 0) {
            str3 = authRequest.clientVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = authRequest.osVersion;
        }
        if ((i2 & 16) != 0) {
            str5 = authRequest.deviceId;
        }
        if ((i2 & 32) != 0) {
            str6 = authRequest.countryCode;
        }
        if ((i2 & 64) != 0) {
            str7 = authRequest.operatingArea;
        }
        if ((i2 & 128) != 0) {
            transporterContext = authRequest.transporterContext;
        }
        if ((i2 & 256) != 0) {
            str8 = authRequest.deviceModel;
        }
        if ((i2 & 512) != 0) {
            str9 = authRequest.deviceManufacturer;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str7;
        TransporterContext transporterContext2 = transporterContext;
        String str13 = str5;
        String str14 = str6;
        return authRequest.copy(str, str2, str3, str4, str13, str14, str12, transporterContext2, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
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
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final AuthRequest copy(String marketplaceId, String clientId, String clientVersion, String osVersion, String deviceId, String countryCode, String operatingArea, TransporterContext transporterContext, String deviceModel, String deviceManufacturer) {
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(operatingArea, "operatingArea");
        Intrinsics.checkNotNullParameter(transporterContext, "transporterContext");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        return new AuthRequest(marketplaceId, clientId, clientVersion, osVersion, deviceId, countryCode, operatingArea, transporterContext, deviceModel, deviceManufacturer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthRequest)) {
            return false;
        }
        AuthRequest authRequest = (AuthRequest) other;
        return Intrinsics.areEqual(this.marketplaceId, authRequest.marketplaceId) && Intrinsics.areEqual(this.clientId, authRequest.clientId) && Intrinsics.areEqual(this.clientVersion, authRequest.clientVersion) && Intrinsics.areEqual(this.osVersion, authRequest.osVersion) && Intrinsics.areEqual(this.deviceId, authRequest.deviceId) && Intrinsics.areEqual(this.countryCode, authRequest.countryCode) && Intrinsics.areEqual(this.operatingArea, authRequest.operatingArea) && Intrinsics.areEqual(this.transporterContext, authRequest.transporterContext) && Intrinsics.areEqual(this.deviceModel, authRequest.deviceModel) && Intrinsics.areEqual(this.deviceManufacturer, authRequest.deviceManufacturer);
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

    public int hashCode() {
        return this.deviceManufacturer.hashCode() + c$$ExternalSyntheticOutline0.m((this.transporterContext.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.marketplaceId.hashCode() * 31, 31, this.clientId), 31, this.clientVersion), 31, this.osVersion), 31, this.deviceId), 31, this.countryCode), 31, this.operatingArea)) * 31, 31, this.deviceModel);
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
        String str8 = this.deviceModel;
        String str9 = this.deviceManufacturer;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AuthRequest(marketplaceId=", str, ", clientId=", str2, ", clientVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", osVersion=", str4, ", deviceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", countryCode=", str6, ", operatingArea=");
        sbM.append(str7);
        sbM.append(", transporterContext=");
        sbM.append(transporterContext);
        sbM.append(", deviceModel=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str8, ", deviceManufacturer=", str9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
