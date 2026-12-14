package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.BuildConfig;
import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitBuildPropertiesImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0014\u0010 \u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0007¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/util/RabbitBuildPropertiesImpl;", "Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;", "<init>", "()V", "crashOnWtf", "", "getCrashOnWtf", "()Z", "emulatorMode", "getEmulatorMode", "ignoreMaxVolume", "getIgnoreMaxVolume", "skipPhoneNumberVerification", "getSkipPhoneNumberVerification", "defaultEnvironment", "", "getDefaultEnvironment", "()Ljava/lang/String;", "weblabAppVersion", "getWeblabAppVersion", "useCrashReporting", "getUseCrashReporting", "brazilPackageNameVersion", "getBrazilPackageNameVersion", "brazilPackageVersion", "getBrazilPackageVersion", "madsAppBundleName", "getMadsAppBundleName", "madsRabbitAppName", "getMadsRabbitAppName", "madsRemoteConfigAppName", "getMadsRemoteConfigAppName", "messageBusConnection", "getMessageBusConnection", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitBuildPropertiesImpl implements RabbitBuildProperties {
    public static final int $stable = 0;

    @Inject
    public RabbitBuildPropertiesImpl() {
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getBrazilPackageNameVersion() {
        return "3.145.2.46.0";
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getBrazilPackageVersion() {
        return "3.145.2.46.0";
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getCrashOnWtf() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getDefaultEnvironment() {
        return "prod";
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getEmulatorMode() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getIgnoreMaxVolume() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getMadsAppBundleName() {
        return BuildConfig.MADS_APP_BUNDLE_NAME;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getMadsRabbitAppName() {
        return "RabbitApp";
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getMadsRemoteConfigAppName() {
        return BuildConfig.MADS_REMOTE_CONFIG_APP_NAME;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getMessageBusConnection() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getSkipPhoneNumberVerification() {
        return false;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public boolean getUseCrashReporting() {
        return true;
    }

    @Override // com.amazon.rabbit.platform.properties.RabbitBuildProperties
    public String getWeblabAppVersion() {
        return "3.145.2.46.0";
    }
}
