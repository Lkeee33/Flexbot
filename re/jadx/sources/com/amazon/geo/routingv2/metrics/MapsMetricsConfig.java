package com.amazon.geo.routingv2.metrics;

import com.amazon.geo.client.navigation.MetricsConfig;
import com.amazon.geo.mapsv2.internal.mapbox.AGMetricsConfig;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsMetricsConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\u0012\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\u0012\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\u0012\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010!\u001a\u00020\u0007H\u0016J\u0012\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010#\u001a\u00020\u0007H\u0016J\u0012\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J\u0012\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/amazon/geo/routingv2/metrics/MapsMetricsConfig;", "Lcom/amazon/geo/client/navigation/MetricsConfig;", "config", "Lcom/amazon/geo/mapsv2/internal/mapbox/AGMetricsConfig;", "<init>", "(Lcom/amazon/geo/mapsv2/internal/mapbox/AGMetricsConfig;)V", BaseTexMexInfoProvider.CLIENT_ID, "", "setClientId", "", "deviceId", "setDeviceId", "marketplaceId", "setMarketplaceId", "countryCode", "setCountryCode", BaseTexMexInfoProvider.OPERATING_AREA, "setOperatingArea", "routeId", "setRouteId", BaseTexMexInfoProvider.SUB_ROUTE_ID, "setSubRouteId", "isReroute", "", "setIsReroute", "transporterId", "setTransporterId", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "setTransporterType", "addressId", "setAddressId", "addressString", "setAddressString", BaseTexMexInfoProvider.CLIENT_VERSION, "setClientVersion", "vehicleServiceTier", "setVehicleServiceTier", "vehicleIdentificationNumber", "setVehicleIdentificationNumber", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsMetricsConfig extends MetricsConfig {
    private final AGMetricsConfig config;

    /* JADX WARN: Multi-variable type inference failed */
    public MapsMetricsConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MapsMetricsConfig(AGMetricsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    public /* synthetic */ MapsMetricsConfig(AGMetricsConfig aGMetricsConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AGMetricsConfig.INSTANCE : aGMetricsConfig);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String addressId() {
        return this.config.addressId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String addressString() {
        return this.config.addressString();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String clientId() {
        return this.config.clientId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String clientVersion() {
        return this.config.clientVersion();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String countryCode() {
        return AGMetricsConfig.countryCode();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String deviceId() {
        return this.config.deviceId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public boolean isReroute() {
        return this.config.isReroute();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String marketplaceId() {
        return this.config.marketplaceId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String operatingArea() {
        return AGMetricsConfig.operatingArea();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String routeId() {
        return this.config.routeId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setAddressId(String addressId) {
        this.config.setAddressId(addressId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setAddressString(String addressString) {
        this.config.setAddressString(addressString);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setClientId(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.config.setClientId(clientId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setClientVersion(String clientVersion) {
        this.config.setClientVersion(clientVersion);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setCountryCode(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.config.setCountryCode(countryCode);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setDeviceId(String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.config.setDeviceId(deviceId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setIsReroute(boolean isReroute) {
        this.config.setReroute(isReroute);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setMarketplaceId(String marketplaceId) {
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        this.config.setMarketplaceId(marketplaceId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setOperatingArea(String operatingArea) {
        this.config.setOperatingArea(operatingArea);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setRouteId(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.config.setRouteId(routeId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setSubRouteId(String subRouteId) {
        Intrinsics.checkNotNullParameter(subRouteId, "subRouteId");
        this.config.setSubRouteId(subRouteId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setTransporterId(String transporterId) {
        this.config.setTransporterId(transporterId);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setTransporterType(String transporterType) {
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        this.config.setTransporterType(transporterType);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setVehicleIdentificationNumber(String vehicleIdentificationNumber) {
        this.config.setVehicleIdentificationNumber(vehicleIdentificationNumber);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public void setVehicleServiceTier(String vehicleServiceTier) {
        this.config.setVehicleServiceTier(vehicleServiceTier);
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String subRouteId() {
        return this.config.subRouteId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String transporterId() {
        return this.config.transporterId();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String transporterType() {
        return AGMetricsConfig.transporterType();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String vehicleIdentificationNumber() {
        return this.config.vehicleIdentificationNumber();
    }

    @Override // com.amazon.geo.client.navigation.MetricsConfig
    public String vehicleServiceTier() {
        return this.config.vehicleServiceTier();
    }
}
