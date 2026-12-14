package com.amazon.rabbit.geostudio.models;

import androidx.autofill.HintConstants;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitGeoStudioLaunchMetadata.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010J\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0096\u0002\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010UJ\u0014\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Y\u001a\u00020ZHÖ\u0081\u0004J\n\u0010[\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b-\u0010*R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010!¨\u0006\\"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLaunchMetadata;", "", "transporterId", "", "transporterName", ShipperContainerMessagePayload.SERVICE_AREA_ID, EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "businessType", "vehicleVin", "transportationMode", "countryCode", "latitude", "", "longitude", "accuracyMeters", "locationTimestampMillis", "", RabbitGeoStudioLaunchContext.PARAM_USER_TYPE, "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioUserType;", "locale", "appVersion", "buildNumber", DeviceInformationInspector.OS_VERSION, "deviceModel", RabbitGeoStudioLaunchContext.PARAM_THEME, "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioTheme;", "routeId", "currentAddress", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioUserType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioTheme;Ljava/lang/String;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;Ljava/lang/String;)V", "getTransporterId", "()Ljava/lang/String;", "getTransporterName", "getServiceAreaId", "getStationCode", "getBusinessType", "getVehicleVin", "getTransportationMode", "getCountryCode", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getAccuracyMeters", "getLocationTimestampMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUserType", "()Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioUserType;", "getLocale", "getAppVersion", "getBuildNumber", "getOsVersion", "getDeviceModel", "getTheme", "()Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioTheme;", "getRouteId", "getCurrentAddress", "()Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;", "getPhoneNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioUserType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioTheme;Ljava/lang/String;Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;Ljava/lang/String;)Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLaunchMetadata;", "equals", "", "other", "hashCode", "", "toString", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitGeoStudioLaunchMetadata {
    private final Double accuracyMeters;
    private final String appVersion;
    private final String buildNumber;
    private final String businessType;
    private final String countryCode;
    private final RabbitGeoStudioAddress currentAddress;
    private final String deviceModel;
    private final Double latitude;
    private final String locale;
    private final Long locationTimestampMillis;
    private final Double longitude;
    private final String osVersion;
    private final String phoneNumber;
    private final String routeId;
    private final String serviceAreaId;
    private final String stationCode;
    private final RabbitGeoStudioTheme theme;
    private final String transportationMode;
    private final String transporterId;
    private final String transporterName;
    private final RabbitGeoStudioUserType userType;
    private final String vehicleVin;

    public RabbitGeoStudioLaunchMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    public RabbitGeoStudioLaunchMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Double d2, Double d3, Double d4, Long l2, RabbitGeoStudioUserType rabbitGeoStudioUserType, String str9, String str10, String str11, String str12, String str13, RabbitGeoStudioTheme rabbitGeoStudioTheme, String str14, RabbitGeoStudioAddress rabbitGeoStudioAddress, String str15) {
        this.transporterId = str;
        this.transporterName = str2;
        this.serviceAreaId = str3;
        this.stationCode = str4;
        this.businessType = str5;
        this.vehicleVin = str6;
        this.transportationMode = str7;
        this.countryCode = str8;
        this.latitude = d2;
        this.longitude = d3;
        this.accuracyMeters = d4;
        this.locationTimestampMillis = l2;
        this.userType = rabbitGeoStudioUserType;
        this.locale = str9;
        this.appVersion = str10;
        this.buildNumber = str11;
        this.osVersion = str12;
        this.deviceModel = str13;
        this.theme = rabbitGeoStudioTheme;
        this.routeId = str14;
        this.currentAddress = rabbitGeoStudioAddress;
        this.phoneNumber = str15;
    }

    public /* synthetic */ RabbitGeoStudioLaunchMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Double d2, Double d3, Double d4, Long l2, RabbitGeoStudioUserType rabbitGeoStudioUserType, String str9, String str10, String str11, String str12, String str13, RabbitGeoStudioTheme rabbitGeoStudioTheme, String str14, RabbitGeoStudioAddress rabbitGeoStudioAddress, String str15, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : d2, (i2 & 512) != 0 ? null : d3, (i2 & 1024) != 0 ? null : d4, (i2 & 2048) != 0 ? null : l2, (i2 & 4096) != 0 ? null : rabbitGeoStudioUserType, (i2 & 8192) != 0 ? null : str9, (i2 & 16384) != 0 ? null : str10, (i2 & 32768) != 0 ? null : str11, (i2 & 65536) != 0 ? null : str12, (i2 & 131072) != 0 ? null : str13, (i2 & 262144) != 0 ? null : rabbitGeoStudioTheme, (i2 & 524288) != 0 ? null : str14, (i2 & 1048576) != 0 ? null : rabbitGeoStudioAddress, (i2 & 2097152) != 0 ? null : str15);
    }

    public static /* synthetic */ RabbitGeoStudioLaunchMetadata copy$default(RabbitGeoStudioLaunchMetadata rabbitGeoStudioLaunchMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Double d2, Double d3, Double d4, Long l2, RabbitGeoStudioUserType rabbitGeoStudioUserType, String str9, String str10, String str11, String str12, String str13, RabbitGeoStudioTheme rabbitGeoStudioTheme, String str14, RabbitGeoStudioAddress rabbitGeoStudioAddress, String str15, int i2, Object obj) {
        String str16;
        RabbitGeoStudioAddress rabbitGeoStudioAddress2;
        String str17 = (i2 & 1) != 0 ? rabbitGeoStudioLaunchMetadata.transporterId : str;
        String str18 = (i2 & 2) != 0 ? rabbitGeoStudioLaunchMetadata.transporterName : str2;
        String str19 = (i2 & 4) != 0 ? rabbitGeoStudioLaunchMetadata.serviceAreaId : str3;
        String str20 = (i2 & 8) != 0 ? rabbitGeoStudioLaunchMetadata.stationCode : str4;
        String str21 = (i2 & 16) != 0 ? rabbitGeoStudioLaunchMetadata.businessType : str5;
        String str22 = (i2 & 32) != 0 ? rabbitGeoStudioLaunchMetadata.vehicleVin : str6;
        String str23 = (i2 & 64) != 0 ? rabbitGeoStudioLaunchMetadata.transportationMode : str7;
        String str24 = (i2 & 128) != 0 ? rabbitGeoStudioLaunchMetadata.countryCode : str8;
        Double d5 = (i2 & 256) != 0 ? rabbitGeoStudioLaunchMetadata.latitude : d2;
        Double d6 = (i2 & 512) != 0 ? rabbitGeoStudioLaunchMetadata.longitude : d3;
        Double d7 = (i2 & 1024) != 0 ? rabbitGeoStudioLaunchMetadata.accuracyMeters : d4;
        Long l3 = (i2 & 2048) != 0 ? rabbitGeoStudioLaunchMetadata.locationTimestampMillis : l2;
        RabbitGeoStudioUserType rabbitGeoStudioUserType2 = (i2 & 4096) != 0 ? rabbitGeoStudioLaunchMetadata.userType : rabbitGeoStudioUserType;
        String str25 = (i2 & 8192) != 0 ? rabbitGeoStudioLaunchMetadata.locale : str9;
        String str26 = str17;
        String str27 = (i2 & 16384) != 0 ? rabbitGeoStudioLaunchMetadata.appVersion : str10;
        String str28 = (i2 & 32768) != 0 ? rabbitGeoStudioLaunchMetadata.buildNumber : str11;
        String str29 = (i2 & 65536) != 0 ? rabbitGeoStudioLaunchMetadata.osVersion : str12;
        String str30 = (i2 & 131072) != 0 ? rabbitGeoStudioLaunchMetadata.deviceModel : str13;
        RabbitGeoStudioTheme rabbitGeoStudioTheme2 = (i2 & 262144) != 0 ? rabbitGeoStudioLaunchMetadata.theme : rabbitGeoStudioTheme;
        String str31 = (i2 & 524288) != 0 ? rabbitGeoStudioLaunchMetadata.routeId : str14;
        RabbitGeoStudioAddress rabbitGeoStudioAddress3 = (i2 & 1048576) != 0 ? rabbitGeoStudioLaunchMetadata.currentAddress : rabbitGeoStudioAddress;
        if ((i2 & 2097152) != 0) {
            rabbitGeoStudioAddress2 = rabbitGeoStudioAddress3;
            str16 = rabbitGeoStudioLaunchMetadata.phoneNumber;
        } else {
            str16 = str15;
            rabbitGeoStudioAddress2 = rabbitGeoStudioAddress3;
        }
        return rabbitGeoStudioLaunchMetadata.copy(str26, str18, str19, str20, str21, str22, str23, str24, d5, d6, d7, l3, rabbitGeoStudioUserType2, str25, str27, str28, str29, str30, rabbitGeoStudioTheme2, str31, rabbitGeoStudioAddress2, str16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getAccuracyMeters() {
        return this.accuracyMeters;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getLocationTimestampMillis() {
        return this.locationTimestampMillis;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final RabbitGeoStudioUserType getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final RabbitGeoStudioTheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterName() {
        return this.transporterName;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final RabbitGeoStudioAddress getCurrentAddress() {
        return this.currentAddress;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTransportationMode() {
        return this.transportationMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    public final RabbitGeoStudioLaunchMetadata copy(String transporterId, String transporterName, String serviceAreaId, String stationCode, String businessType, String vehicleVin, String transportationMode, String countryCode, Double latitude, Double longitude, Double accuracyMeters, Long locationTimestampMillis, RabbitGeoStudioUserType userType, String locale, String appVersion, String buildNumber, String osVersion, String deviceModel, RabbitGeoStudioTheme theme, String routeId, RabbitGeoStudioAddress currentAddress, String phoneNumber) {
        return new RabbitGeoStudioLaunchMetadata(transporterId, transporterName, serviceAreaId, stationCode, businessType, vehicleVin, transportationMode, countryCode, latitude, longitude, accuracyMeters, locationTimestampMillis, userType, locale, appVersion, buildNumber, osVersion, deviceModel, theme, routeId, currentAddress, phoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitGeoStudioLaunchMetadata)) {
            return false;
        }
        RabbitGeoStudioLaunchMetadata rabbitGeoStudioLaunchMetadata = (RabbitGeoStudioLaunchMetadata) other;
        return Intrinsics.areEqual(this.transporterId, rabbitGeoStudioLaunchMetadata.transporterId) && Intrinsics.areEqual(this.transporterName, rabbitGeoStudioLaunchMetadata.transporterName) && Intrinsics.areEqual(this.serviceAreaId, rabbitGeoStudioLaunchMetadata.serviceAreaId) && Intrinsics.areEqual(this.stationCode, rabbitGeoStudioLaunchMetadata.stationCode) && Intrinsics.areEqual(this.businessType, rabbitGeoStudioLaunchMetadata.businessType) && Intrinsics.areEqual(this.vehicleVin, rabbitGeoStudioLaunchMetadata.vehicleVin) && Intrinsics.areEqual(this.transportationMode, rabbitGeoStudioLaunchMetadata.transportationMode) && Intrinsics.areEqual(this.countryCode, rabbitGeoStudioLaunchMetadata.countryCode) && Intrinsics.areEqual((Object) this.latitude, (Object) rabbitGeoStudioLaunchMetadata.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) rabbitGeoStudioLaunchMetadata.longitude) && Intrinsics.areEqual((Object) this.accuracyMeters, (Object) rabbitGeoStudioLaunchMetadata.accuracyMeters) && Intrinsics.areEqual(this.locationTimestampMillis, rabbitGeoStudioLaunchMetadata.locationTimestampMillis) && this.userType == rabbitGeoStudioLaunchMetadata.userType && Intrinsics.areEqual(this.locale, rabbitGeoStudioLaunchMetadata.locale) && Intrinsics.areEqual(this.appVersion, rabbitGeoStudioLaunchMetadata.appVersion) && Intrinsics.areEqual(this.buildNumber, rabbitGeoStudioLaunchMetadata.buildNumber) && Intrinsics.areEqual(this.osVersion, rabbitGeoStudioLaunchMetadata.osVersion) && Intrinsics.areEqual(this.deviceModel, rabbitGeoStudioLaunchMetadata.deviceModel) && this.theme == rabbitGeoStudioLaunchMetadata.theme && Intrinsics.areEqual(this.routeId, rabbitGeoStudioLaunchMetadata.routeId) && Intrinsics.areEqual(this.currentAddress, rabbitGeoStudioLaunchMetadata.currentAddress) && Intrinsics.areEqual(this.phoneNumber, rabbitGeoStudioLaunchMetadata.phoneNumber);
    }

    public final Double getAccuracyMeters() {
        return this.accuracyMeters;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBuildNumber() {
        return this.buildNumber;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final RabbitGeoStudioAddress getCurrentAddress() {
        return this.currentAddress;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final Long getLocationTimestampMillis() {
        return this.locationTimestampMillis;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final RabbitGeoStudioTheme getTheme() {
        return this.theme;
    }

    public final String getTransportationMode() {
        return this.transportationMode;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterName() {
        return this.transporterName;
    }

    public final RabbitGeoStudioUserType getUserType() {
        return this.userType;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public int hashCode() {
        String str = this.transporterId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transporterName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceAreaId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stationCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.businessType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vehicleVin;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.transportationMode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.countryCode;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode9 = (iHashCode8 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iHashCode10 = (iHashCode9 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.accuracyMeters;
        int iHashCode11 = (iHashCode10 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Long l2 = this.locationTimestampMillis;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        RabbitGeoStudioUserType rabbitGeoStudioUserType = this.userType;
        int iHashCode13 = (iHashCode12 + (rabbitGeoStudioUserType == null ? 0 : rabbitGeoStudioUserType.hashCode())) * 31;
        String str9 = this.locale;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appVersion;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.buildNumber;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.osVersion;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.deviceModel;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        RabbitGeoStudioTheme rabbitGeoStudioTheme = this.theme;
        int iHashCode19 = (iHashCode18 + (rabbitGeoStudioTheme == null ? 0 : rabbitGeoStudioTheme.hashCode())) * 31;
        String str14 = this.routeId;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        RabbitGeoStudioAddress rabbitGeoStudioAddress = this.currentAddress;
        int iHashCode21 = (iHashCode20 + (rabbitGeoStudioAddress == null ? 0 : rabbitGeoStudioAddress.hashCode())) * 31;
        String str15 = this.phoneNumber;
        return iHashCode21 + (str15 != null ? str15.hashCode() : 0);
    }

    public String toString() {
        String str = this.transporterId;
        String str2 = this.transporterName;
        String str3 = this.serviceAreaId;
        String str4 = this.stationCode;
        String str5 = this.businessType;
        String str6 = this.vehicleVin;
        String str7 = this.transportationMode;
        String str8 = this.countryCode;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        Double d4 = this.accuracyMeters;
        Long l2 = this.locationTimestampMillis;
        RabbitGeoStudioUserType rabbitGeoStudioUserType = this.userType;
        String str9 = this.locale;
        String str10 = this.appVersion;
        String str11 = this.buildNumber;
        String str12 = this.osVersion;
        String str13 = this.deviceModel;
        RabbitGeoStudioTheme rabbitGeoStudioTheme = this.theme;
        String str14 = this.routeId;
        RabbitGeoStudioAddress rabbitGeoStudioAddress = this.currentAddress;
        String str15 = this.phoneNumber;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RabbitGeoStudioLaunchMetadata(transporterId=", str, ", transporterName=", str2, ", serviceAreaId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", stationCode=", str4, ", businessType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", vehicleVin=", str6, ", transportationMode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", countryCode=", str8, ", latitude=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", longitude=", d3, ", accuracyMeters=");
        sbM.append(d4);
        sbM.append(", locationTimestampMillis=");
        sbM.append(l2);
        sbM.append(", userType=");
        sbM.append(rabbitGeoStudioUserType);
        sbM.append(", locale=");
        sbM.append(str9);
        sbM.append(", appVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str10, ", buildNumber=", str11, ", osVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str12, ", deviceModel=", str13, ", theme=");
        sbM.append(rabbitGeoStudioTheme);
        sbM.append(", routeId=");
        sbM.append(str14);
        sbM.append(", currentAddress=");
        sbM.append(rabbitGeoStudioAddress);
        sbM.append(", phoneNumber=");
        sbM.append(str15);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
