package com.amazon.geospatial;

import com.amazon.geo.client.navigation.TargetEnvironment;
import com.amazon.majixplatform.featureflag.FeatureFlaggingImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeospatialSDKEnvironmentSettings.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/amazon/geospatial/GeospatialSDKEnvironmentSettings;", "", "<init>", "()V", "getElCaminoEnvironment", "Lcom/amazon/geo/client/navigation/TargetEnvironment;", "getOfflineTestingSetting", "", "getGavStylesheetConfigUrl", "", "getGavZenrinTokenUrl", "getGavMetricEnvironment", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeospatialSDKEnvironmentSettings {
    public static final GeospatialSDKEnvironmentSettings INSTANCE = new GeospatialSDKEnvironmentSettings();

    private GeospatialSDKEnvironmentSettings() {
    }

    public final TargetEnvironment getElCaminoEnvironment() {
        return TargetEnvironment.PRODUCTION;
    }

    public final String getGavMetricEnvironment() {
        return FeatureFlaggingImpl.PRODUCTION_ENVIRONMENT;
    }

    public final String getGavStylesheetConfigUrl() {
        return "https://config.gav.prod.client.geospatial.amazon.dev/";
    }

    public final String getGavZenrinTokenUrl() {
        return "https://zenrin-token.gav.prod.client.geospatial.amazon.dev/zenrin-token";
    }

    public final boolean getOfflineTestingSetting() {
        return false;
    }
}
