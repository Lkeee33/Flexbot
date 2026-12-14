package com.amazon.accesspointdxcore.dagger.modules;

import android.content.Context;
import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import com.amazon.accesspointdxcore.AccessPointDXCoreConfig;
import com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor;
import com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider;
import com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Module(library = true)
public class AccessPointDXCoreConfigModule {
    private final AccessPointDXCoreConfig accessPointDXCoreConfig;

    public AccessPointDXCoreConfigModule(AccessPointDXCoreConfig accessPointDXCoreConfig) {
        this.accessPointDXCoreConfig = accessPointDXCoreConfig;
    }

    @Provides
    @Singleton
    public Context provideApplicationContext() {
        return this.accessPointDXCoreConfig.getApplicationContext();
    }

    @Provides
    @Singleton
    public DatabaseAccessor provideDatabaseAccessor() {
        return this.accessPointDXCoreConfig.getDatabaseAccessor();
    }

    @Provides
    @Singleton
    public LoggingProvider provideLoggingProvider() {
        return this.accessPointDXCoreConfig.getLoggingProvider();
    }

    @Provides
    @Singleton
    public MetricsProvider provideMetricsProvider() {
        return this.accessPointDXCoreConfig.getMetricsProvider();
    }

    @Provides
    @Singleton
    public WeblabProvider provideWeblabProvider() {
        return this.accessPointDXCoreConfig.getWeblabProvider();
    }
}
