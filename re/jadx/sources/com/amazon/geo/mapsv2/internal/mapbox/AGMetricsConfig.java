package com.amazon.geo.mapsv2.internal.mapbox;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.internal.SharedPreferenceConstants;
import com.amazon.majixplatform.log.MLog;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AGMetricsConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\u001c\u001a\u00020\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\b\u0010\t\u001a\u00020\u0005H\u0007J\u0010\u0010\u001d\u001a\u00020\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\b\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u001e\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010 \u001a\u00020\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\b\u0010\r\u001a\u00020\u0005H\u0007J\u0010\u0010!\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\"\u001a\u00020\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010#\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0010\u0010%\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u0010\u0010&\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\n\u0010(\u001a\u00020\u0005H\u0096\u0080\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/AGMetricsConfig;", "", "<init>", "()V", "UNKNOWN_METRIC", "", BaseTexMexInfoProvider.CLIENT_ID, "deviceId", "marketplaceId", "countryCode", BaseTexMexInfoProvider.OPERATING_AREA, "routeId", BaseTexMexInfoProvider.SUB_ROUTE_ID, BaseTexMexInfoProvider.TRANSPORTER_TYPE, "transporterId", BaseTexMexInfoProvider.CLIENT_VERSION, "addressId", "addressString", "vehicleServiceTier", "vehicleIdentificationNumber", "isReroute", "", "()Z", "setReroute", "(Z)V", "setClientId", "", "setDeviceId", "setMarketplaceId", "setCountryCode", "setOperatingArea", "setRouteId", "setSubRouteId", "setTransporterType", "setTransporterId", "setClientVersion", "setAddressId", "setAddressString", "setVehicleServiceTier", "setVehicleIdentificationNumber", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AGMetricsConfig {
    private static final String UNKNOWN_METRIC = "UNKNOWN";
    private static boolean isReroute;
    public static final AGMetricsConfig INSTANCE = new AGMetricsConfig();
    private static String clientId = "UNKNOWN";
    private static String deviceId = "UNKNOWN";
    private static String marketplaceId = "UNKNOWN";
    private static String countryCode = "UNKNOWN";
    private static String operatingArea = "UNKNOWN";
    private static String routeId = "UNKNOWN";
    private static String subRouteId = "UNKNOWN";
    private static String transporterType = "UNKNOWN";
    private static String transporterId = "UNKNOWN";
    private static String clientVersion = "UNKNOWN";
    private static String addressId = "UNKNOWN";
    private static String addressString = "UNKNOWN";
    private static String vehicleServiceTier = "UNKNOWN";
    private static String vehicleIdentificationNumber = "UNKNOWN";

    private AGMetricsConfig() {
    }

    @JvmStatic
    public static final String countryCode() {
        if (Intrinsics.areEqual("UNKNOWN", countryCode)) {
            String lastKnownCountry = SharedPreferenceConstants.INSTANCE.getLastKnownCountry();
            if (lastKnownCountry == null) {
                lastKnownCountry = Locale.getDefault().getCountry();
                Intrinsics.checkNotNullExpressionValue(lastKnownCountry, "getCountry(...)");
            }
            countryCode = lastKnownCountry;
        }
        return countryCode;
    }

    @JvmStatic
    public static final String operatingArea() {
        return operatingArea;
    }

    @JvmStatic
    public static final String transporterType() {
        return transporterType;
    }

    public final String addressId() {
        return addressId;
    }

    public final String addressString() {
        return addressString;
    }

    public final String clientId() {
        return clientId;
    }

    public final String clientVersion() {
        return clientVersion;
    }

    public final String deviceId() {
        return deviceId;
    }

    public final boolean isReroute() {
        return isReroute;
    }

    public final String marketplaceId() {
        return marketplaceId;
    }

    public final String routeId() {
        return routeId;
    }

    public final void setAddressId(String addressId2) {
        if (addressId2 == null || addressId2.length() == 0) {
            addressId = "UNKNOWN";
        } else {
            addressId = addressId2;
        }
    }

    public final void setAddressString(String addressString2) {
        if (addressString2 == null || addressString2.length() == 0) {
            addressString = "UNKNOWN";
        } else {
            addressString = addressString2;
        }
    }

    public final void setClientId(String clientId2) {
        if (clientId2 == null || clientId2.length() == 0) {
            clientId = "UNKNOWN";
        } else {
            clientId = clientId2;
        }
    }

    public final void setClientVersion(String clientVersion2) {
        if (clientVersion2 == null || clientVersion2.length() == 0) {
            clientVersion = "UNKNOWN";
        } else {
            clientVersion = clientVersion2;
        }
    }

    public final void setCountryCode(String countryCode2) {
        if (countryCode2 == null || countryCode2.length() == 0) {
            countryCode = "UNKNOWN";
            SharedPreferenceConstants.INSTANCE.setLastKnownCountry(null);
        } else {
            countryCode = countryCode2;
            SharedPreferenceConstants.INSTANCE.setLastKnownCountry(countryCode);
        }
    }

    public final void setDeviceId(String deviceId2) {
        if (deviceId2 == null || deviceId2.length() == 0) {
            deviceId = "UNKNOWN";
        } else {
            deviceId = deviceId2;
        }
    }

    public final void setMarketplaceId(String marketplaceId2) {
        if (marketplaceId2 == null || marketplaceId2.length() == 0) {
            marketplaceId = "UNKNOWN";
        } else {
            marketplaceId = marketplaceId2;
        }
    }

    public final void setOperatingArea(String operatingArea2) {
        if (operatingArea2 == null || operatingArea2.length() == 0) {
            operatingArea = "UNKNOWN";
        } else {
            operatingArea = operatingArea2;
        }
    }

    public final void setReroute(boolean z2) {
        isReroute = z2;
    }

    public final void setRouteId(String routeId2) {
        if (routeId2 == null || routeId2.length() == 0) {
            routeId = "UNKNOWN";
        } else {
            routeId = routeId2;
        }
    }

    public final void setSubRouteId(String subRouteId2) {
        if (subRouteId2 == null || subRouteId2.length() == 0) {
            subRouteId = "UNKNOWN";
        } else {
            subRouteId = subRouteId2;
        }
    }

    public final void setTransporterId(String transporterId2) {
        if (transporterId2 == null || transporterId2.length() == 0) {
            transporterId = "UNKNOWN";
        } else {
            transporterId = transporterId2;
        }
    }

    public final void setTransporterType(String transporterType2) {
        if (transporterType2 == null || transporterType2.length() == 0) {
            transporterType = "UNKNOWN";
        } else {
            transporterType = transporterType2;
        }
    }

    public final void setVehicleIdentificationNumber(String vehicleIdentificationNumber2) {
        if (vehicleIdentificationNumber2 == null) {
            vehicleIdentificationNumber2 = "UNKNOWN";
        }
        vehicleIdentificationNumber = vehicleIdentificationNumber2;
    }

    public final void setVehicleServiceTier(String vehicleServiceTier2) {
        if (!AGVehicleServiceTierValidator.isValidInput(vehicleServiceTier2, transporterType)) {
            MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), Camera2CameraImpl$$ExternalSyntheticOutline1.m("Invalid input - vehicleServiceTier: ", vehicleServiceTier2, ", transporterType: ", transporterType), null, null, 12, null);
            vehicleServiceTier = "UNKNOWN";
        } else {
            if (vehicleServiceTier2 == null) {
                vehicleServiceTier2 = "UNKNOWN";
            }
            vehicleServiceTier = vehicleServiceTier2;
        }
    }

    public final String subRouteId() {
        return subRouteId;
    }

    public String toString() {
        String str = clientId;
        String str2 = deviceId;
        String str3 = marketplaceId;
        String str4 = countryCode;
        String str5 = operatingArea;
        String str6 = routeId;
        String str7 = subRouteId;
        String str8 = transporterId;
        String str9 = transporterType;
        String str10 = clientVersion;
        String str11 = addressId;
        String str12 = addressString;
        String str13 = vehicleServiceTier;
        String str14 = vehicleIdentificationNumber;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ClientID: ", str, ", DeviceID: ", str2, ", MarketplaceId: ");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", CountryCode: ", str4, ", Operating Area: ");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", RouteId: ", str6, ", SubRouteId: ");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", TransporterId: ", str8, ", TransporterType: ");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", ClientVersion: ", str10, ", AddressId: ");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str11, ", AddressString: ", str12, ", VehicleServiceTier: ");
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, str13, ", VehicleIdentificationNumber: ", str14);
    }

    public final String transporterId() {
        return transporterId;
    }

    public final String vehicleIdentificationNumber() {
        return vehicleIdentificationNumber;
    }

    public final String vehicleServiceTier() {
        return vehicleServiceTier;
    }
}
