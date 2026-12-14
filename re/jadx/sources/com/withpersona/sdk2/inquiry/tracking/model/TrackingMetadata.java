package com.withpersona.sdk2.inquiry.tracking.model;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0003\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0080\u0002\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "", "", MetricsConstants.ATTR_SDK, "sdkVersion", "appVersion", "appNamespace", "deviceModel", "", "isSimulator", DeviceInformationInspector.OS_VERSION, "connectionType", "cellularTechnology", "thermalState", "", "systemAvailableMemoryMb", "batteryLevel", "isLowPowerMode", "", "appMemoryUsageMb", "isCharging", "isBackgrounded", "locale", "timezone", "", "featureFlags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrackingMetadata {
    public final Long appMemoryUsageMb;
    public final String appNamespace;
    public final String appVersion;
    public final Double batteryLevel;
    public final String cellularTechnology;
    public final String connectionType;
    public final String deviceModel;
    public final Map<String, Boolean> featureFlags;
    public final Boolean isBackgrounded;
    public final Boolean isCharging;
    public final Boolean isLowPowerMode;
    public final Boolean isSimulator;
    public final String locale;
    public final String osVersion;
    public final String sdk;
    public final String sdkVersion;
    public final Double systemAvailableMemoryMb;
    public final String thermalState;
    public final String timezone;

    public TrackingMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public TrackingMetadata(String str, @Json(name = "sdk_version") String str2, @Json(name = "app_version") String str3, @Json(name = "app_namespace") String str4, @Json(name = "device_model") String str5, @Json(name = "is_simulator") Boolean bool, @Json(name = "os_version") String str6, @Json(name = "connection_type") String str7, @Json(name = "cellular_technology") String str8, @Json(name = "thermal_state") String str9, @Json(name = "system_available_memory_mb") Double d2, @Json(name = "battery_level") Double d3, @Json(name = "is_low_power_mode") Boolean bool2, @Json(name = "app_memory_usage_mb") Long l2, @Json(name = "is_charging") Boolean bool3, @Json(name = "is_backgrounded") Boolean bool4, String str10, String str11, @Json(name = "feature_flags") Map<String, Boolean> map) {
        this.sdk = str;
        this.sdkVersion = str2;
        this.appVersion = str3;
        this.appNamespace = str4;
        this.deviceModel = str5;
        this.isSimulator = bool;
        this.osVersion = str6;
        this.connectionType = str7;
        this.cellularTechnology = str8;
        this.thermalState = str9;
        this.systemAvailableMemoryMb = d2;
        this.batteryLevel = d3;
        this.isLowPowerMode = bool2;
        this.appMemoryUsageMb = l2;
        this.isCharging = bool3;
        this.isBackgrounded = bool4;
        this.locale = str10;
        this.timezone = str11;
        this.featureFlags = map;
    }

    public /* synthetic */ TrackingMetadata(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, Double d2, Double d3, Boolean bool2, Long l2, Boolean bool3, Boolean bool4, String str10, String str11, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : bool, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : d2, (i2 & 2048) != 0 ? null : d3, (i2 & 4096) != 0 ? null : bool2, (i2 & 8192) != 0 ? null : l2, (i2 & 16384) != 0 ? null : bool3, (i2 & 32768) != 0 ? null : bool4, (i2 & 65536) != 0 ? null : str10, (i2 & 131072) != 0 ? null : str11, (i2 & 262144) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackingMetadata copy$default(TrackingMetadata trackingMetadata, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, Double d2, Double d3, Boolean bool2, Long l2, Boolean bool3, Boolean bool4, String str10, String str11, Map map, int i2, Object obj) {
        Map map2;
        String str12;
        String str13 = (i2 & 1) != 0 ? trackingMetadata.sdk : str;
        String str14 = (i2 & 2) != 0 ? trackingMetadata.sdkVersion : str2;
        String str15 = (i2 & 4) != 0 ? trackingMetadata.appVersion : str3;
        String str16 = (i2 & 8) != 0 ? trackingMetadata.appNamespace : str4;
        String str17 = (i2 & 16) != 0 ? trackingMetadata.deviceModel : str5;
        Boolean bool5 = (i2 & 32) != 0 ? trackingMetadata.isSimulator : bool;
        String str18 = (i2 & 64) != 0 ? trackingMetadata.osVersion : str6;
        String str19 = (i2 & 128) != 0 ? trackingMetadata.connectionType : str7;
        String str20 = (i2 & 256) != 0 ? trackingMetadata.cellularTechnology : str8;
        String str21 = (i2 & 512) != 0 ? trackingMetadata.thermalState : str9;
        Double d4 = (i2 & 1024) != 0 ? trackingMetadata.systemAvailableMemoryMb : d2;
        Double d5 = (i2 & 2048) != 0 ? trackingMetadata.batteryLevel : d3;
        Boolean bool6 = (i2 & 4096) != 0 ? trackingMetadata.isLowPowerMode : bool2;
        Long l3 = (i2 & 8192) != 0 ? trackingMetadata.appMemoryUsageMb : l2;
        String str22 = str13;
        Boolean bool7 = (i2 & 16384) != 0 ? trackingMetadata.isCharging : bool3;
        Boolean bool8 = (i2 & 32768) != 0 ? trackingMetadata.isBackgrounded : bool4;
        String str23 = (i2 & 65536) != 0 ? trackingMetadata.locale : str10;
        String str24 = (i2 & 131072) != 0 ? trackingMetadata.timezone : str11;
        if ((i2 & 262144) != 0) {
            str12 = str24;
            map2 = trackingMetadata.featureFlags;
        } else {
            map2 = map;
            str12 = str24;
        }
        return trackingMetadata.copy(str22, str14, str15, str16, str17, bool5, str18, str19, str20, str21, d4, d5, bool6, l3, bool7, bool8, str23, str12, map2);
    }

    public final TrackingMetadata copy(String sdk, @Json(name = "sdk_version") String sdkVersion, @Json(name = "app_version") String appVersion, @Json(name = "app_namespace") String appNamespace, @Json(name = "device_model") String deviceModel, @Json(name = "is_simulator") Boolean isSimulator, @Json(name = "os_version") String osVersion, @Json(name = "connection_type") String connectionType, @Json(name = "cellular_technology") String cellularTechnology, @Json(name = "thermal_state") String thermalState, @Json(name = "system_available_memory_mb") Double systemAvailableMemoryMb, @Json(name = "battery_level") Double batteryLevel, @Json(name = "is_low_power_mode") Boolean isLowPowerMode, @Json(name = "app_memory_usage_mb") Long appMemoryUsageMb, @Json(name = "is_charging") Boolean isCharging, @Json(name = "is_backgrounded") Boolean isBackgrounded, String locale, String timezone, @Json(name = "feature_flags") Map<String, Boolean> featureFlags) {
        return new TrackingMetadata(sdk, sdkVersion, appVersion, appNamespace, deviceModel, isSimulator, osVersion, connectionType, cellularTechnology, thermalState, systemAvailableMemoryMb, batteryLevel, isLowPowerMode, appMemoryUsageMb, isCharging, isBackgrounded, locale, timezone, featureFlags);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackingMetadata)) {
            return false;
        }
        TrackingMetadata trackingMetadata = (TrackingMetadata) obj;
        return Intrinsics.areEqual(this.sdk, trackingMetadata.sdk) && Intrinsics.areEqual(this.sdkVersion, trackingMetadata.sdkVersion) && Intrinsics.areEqual(this.appVersion, trackingMetadata.appVersion) && Intrinsics.areEqual(this.appNamespace, trackingMetadata.appNamespace) && Intrinsics.areEqual(this.deviceModel, trackingMetadata.deviceModel) && Intrinsics.areEqual(this.isSimulator, trackingMetadata.isSimulator) && Intrinsics.areEqual(this.osVersion, trackingMetadata.osVersion) && Intrinsics.areEqual(this.connectionType, trackingMetadata.connectionType) && Intrinsics.areEqual(this.cellularTechnology, trackingMetadata.cellularTechnology) && Intrinsics.areEqual(this.thermalState, trackingMetadata.thermalState) && Intrinsics.areEqual((Object) this.systemAvailableMemoryMb, (Object) trackingMetadata.systemAvailableMemoryMb) && Intrinsics.areEqual((Object) this.batteryLevel, (Object) trackingMetadata.batteryLevel) && Intrinsics.areEqual(this.isLowPowerMode, trackingMetadata.isLowPowerMode) && Intrinsics.areEqual(this.appMemoryUsageMb, trackingMetadata.appMemoryUsageMb) && Intrinsics.areEqual(this.isCharging, trackingMetadata.isCharging) && Intrinsics.areEqual(this.isBackgrounded, trackingMetadata.isBackgrounded) && Intrinsics.areEqual(this.locale, trackingMetadata.locale) && Intrinsics.areEqual(this.timezone, trackingMetadata.timezone) && Intrinsics.areEqual(this.featureFlags, trackingMetadata.featureFlags);
    }

    public final int hashCode() {
        String str = this.sdk;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sdkVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appNamespace;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceModel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isSimulator;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.osVersion;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.connectionType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cellularTechnology;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.thermalState;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Double d2 = this.systemAvailableMemoryMb;
        int iHashCode11 = (iHashCode10 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.batteryLevel;
        int iHashCode12 = (iHashCode11 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool2 = this.isLowPowerMode;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l2 = this.appMemoryUsageMb;
        int iHashCode14 = (iHashCode13 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool3 = this.isCharging;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isBackgrounded;
        int iHashCode16 = (iHashCode15 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str10 = this.locale;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.timezone;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Map<String, Boolean> map = this.featureFlags;
        return iHashCode18 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TrackingMetadata(sdk=", this.sdk, ", sdkVersion=", this.sdkVersion, ", appVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.appVersion, ", appNamespace=", this.appNamespace, ", deviceModel=");
        DoubleList$$ExternalSyntheticOutline0.m(this.isSimulator, this.deviceModel, ", isSimulator=", ", osVersion=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.osVersion, ", connectionType=", this.connectionType, ", cellularTechnology=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.cellularTechnology, ", thermalState=", this.thermalState, ", systemAvailableMemoryMb=");
        Event$$ExternalSyntheticOutline0.m(sbM, this.systemAvailableMemoryMb, ", batteryLevel=", this.batteryLevel, ", isLowPowerMode=");
        sbM.append(this.isLowPowerMode);
        sbM.append(", appMemoryUsageMb=");
        sbM.append(this.appMemoryUsageMb);
        sbM.append(", isCharging=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sbM, this.isCharging, ", isBackgrounded=", this.isBackgrounded, ", locale=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.locale, ", timezone=", this.timezone, ", featureFlags=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.featureFlags, sbM);
    }
}
