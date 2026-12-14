package com.amazon.rabbit.platform.properties;

import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitBuildProperties.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0012\u0010\u0016\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0012\u0010\u0018\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0012\u0010\u001a\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0012\u0010\u001c\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0012\u0010\u001e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;", "", "crashOnWtf", "", "getCrashOnWtf", "()Z", "emulatorMode", "getEmulatorMode", "ignoreMaxVolume", "getIgnoreMaxVolume", "skipPhoneNumberVerification", "getSkipPhoneNumberVerification", "defaultEnvironment", "", "getDefaultEnvironment", "()Ljava/lang/String;", "weblabAppVersion", "getWeblabAppVersion", "useCrashReporting", "getUseCrashReporting", "brazilPackageNameVersion", "getBrazilPackageNameVersion", "brazilPackageVersion", "getBrazilPackageVersion", "madsAppBundleName", "getMadsAppBundleName", "madsRabbitAppName", "getMadsRabbitAppName", "madsRemoteConfigAppName", "getMadsRemoteConfigAppName", "messageBusConnection", "getMessageBusConnection", "RabbitAppProperties-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitBuildProperties {
    String getBrazilPackageNameVersion();

    String getBrazilPackageVersion();

    boolean getCrashOnWtf();

    String getDefaultEnvironment();

    boolean getEmulatorMode();

    boolean getIgnoreMaxVolume();

    String getMadsAppBundleName();

    String getMadsRabbitAppName();

    String getMadsRemoteConfigAppName();

    boolean getMessageBusConnection();

    boolean getSkipPhoneNumberVerification();

    boolean getUseCrashReporting();

    String getWeblabAppVersion();
}
