package com.amazon.majixplatform.external;

import com.amazon.majixplatform.log.LoggingVerbosityLevel;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: MajixEnvironmentProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001!J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/MajixEnvironmentProperties;", "", "setClientId", "", BaseTexMexInfoProvider.CLIENT_ID, "", "setCountryCode", "countryCode", "setDeviceId", "deviceId", "setMarketplaceId", "marketplaceId", "setOperatingArea", BaseTexMexInfoProvider.OPERATING_AREA, "setRouteId", "routeId", "setSubRouteId", BaseTexMexInfoProvider.SUB_ROUTE_ID, "setTransporterId", "transporterId", "setTransporterType", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "setVehicleIdentificationNumber", "vehicleIdentificationNumber", "setVehicleServiceTier", "vehicleServiceTier", "addMajixEnvironmentPropertiesObserver", "observer", "Lcom/amazon/majixplatform/external/MajixEnvironmentProperties$MajixEnvironmentPropertiesObserver;", "removeMajixEnvironmentPropertiesObserver", "setLoggingVerbosityLevel", "level", "Lcom/amazon/majixplatform/log/LoggingVerbosityLevel;", "MajixEnvironmentPropertiesObserver", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MajixEnvironmentProperties {

    /* JADX INFO: compiled from: MajixEnvironmentProperties.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/MajixEnvironmentProperties$MajixEnvironmentPropertiesObserver;", "", "onOperatingAreaUpdated", "", "operatingAreaId", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface MajixEnvironmentPropertiesObserver {
        void onOperatingAreaUpdated(String operatingAreaId);
    }

    void addMajixEnvironmentPropertiesObserver(MajixEnvironmentPropertiesObserver observer);

    void removeMajixEnvironmentPropertiesObserver(MajixEnvironmentPropertiesObserver observer);

    void setClientId(String clientId);

    void setCountryCode(String countryCode);

    void setDeviceId(String deviceId);

    void setLoggingVerbosityLevel(LoggingVerbosityLevel level);

    void setMarketplaceId(String marketplaceId);

    void setOperatingArea(String operatingArea);

    void setRouteId(String routeId);

    void setSubRouteId(String subRouteId);

    void setTransporterId(String transporterId);

    void setTransporterType(String transporterType);

    void setVehicleIdentificationNumber(String vehicleIdentificationNumber);

    void setVehicleServiceTier(String vehicleServiceTier);
}
