package com.amazon.rabbit.platform.properties;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppProperties.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0012\u0010\u0007\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0012\u0010\u0016\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0012\u0010\u0018\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0012\u0010\u001a\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/properties/AppProperties;", "", "isDebug", "", "()Z", "supportsDebugOptions", "getSupportsDebugOptions", "isTraining", MetricsConfiguration.BUILD_TYPE, "", "getBuildType", "()Ljava/lang/String;", "flavor", "getFlavor", "applicationID", "getApplicationID", "versionCode", "", "getVersionCode", "()I", "versionName", "getVersionName", "flavorDimApp", "getFlavorDimApp", "flavorDimPermission", "getFlavorDimPermission", "flavorDimMode", "getFlavorDimMode", "RabbitAppProperties-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AppProperties {
    String getApplicationID();

    String getBuildType();

    String getFlavor();

    String getFlavorDimApp();

    String getFlavorDimMode();

    String getFlavorDimPermission();

    boolean getSupportsDebugOptions();

    int getVersionCode();

    String getVersionName();

    boolean isDebug();

    boolean isTraining();
}
