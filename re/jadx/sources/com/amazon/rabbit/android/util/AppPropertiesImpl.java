package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.rabbit.BuildConfig;
import com.amazon.rabbit.platform.properties.AppProperties;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppPropertiesImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/util/AppPropertiesImpl;", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "()V", "isDebug", "", "()Z", "supportsDebugOptions", "getSupportsDebugOptions", "isTraining", MetricsConfiguration.BUILD_TYPE, "", "getBuildType", "()Ljava/lang/String;", "flavor", "getFlavor", "applicationID", "getApplicationID", "versionCode", "", "getVersionCode", "()I", "versionName", "getVersionName", "flavorDimApp", "getFlavorDimApp", "flavorDimPermission", "getFlavorDimPermission", "flavorDimMode", "getFlavorDimMode", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppPropertiesImpl implements AppProperties {
    public static final int $stable = 0;

    @Inject
    public AppPropertiesImpl() {
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getApplicationID() {
        return BuildConfig.APPLICATION_ID;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getBuildType() {
        return "release";
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getFlavor() {
        return BuildConfig.FLAVOR;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getFlavorDimApp() {
        return BuildConfig.FLAVOR_app;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getFlavorDimMode() {
        return "Prod";
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getFlavorDimPermission() {
        return BuildConfig.FLAVOR_permission;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public boolean getSupportsDebugOptions() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public int getVersionCode() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public String getVersionName() {
        return "3.145.2.46.0";
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public boolean isDebug() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.AppProperties
    public boolean isTraining() {
        return false;
    }
}
