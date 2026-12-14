package com.amazon.accesspointdxcore.dagger.modules.odin;

import android.content.Context;
import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import com.amazon.accesspointdx.common.interfaces.MetricsProvider;
import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import com.amazon.accesspointdxcore.OdinInitializationException;
import com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinEnrichedMetricsProvider;
import com.amazon.accesspointdxcore.interfaces.odin.OdinModule;
import com.amazon.accesspointdxcore.modules.odin.OdinModuleImpl;
import com.amazon.camel.droid.CamelCore;
import com.amazon.camel.droid.CamelCoreConfig;
import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Module(includes = {PackageManagerModule.class, SessionManagerModule.class, SlotManagerModule.class, OdinRecommenderModule.class, ModuleManagerModule.class}, injects = {OdinModule.class}, library = true)
public class OdinDaggerModule {
    private void initializeCamel(LoggingProvider loggingProvider, MetricsProvider metricsProvider, WeblabProvider weblabProvider, Context context) {
        try {
            CamelCore.configure(new CamelCoreConfig(loggingProvider, metricsProvider, weblabProvider, context));
        } catch (CamelCoreException unused) {
            throw new OdinInitializationException("Unable to initialize CamelCore.");
        }
    }

    @Provides
    @Singleton
    @Named(OdinEnrichedMetricsProvider.NAME)
    public MetricsProvider provideOdinEnrichedMetricsProvider(OdinEnrichedMetricsProvider odinEnrichedMetricsProvider) {
        if (odinEnrichedMetricsProvider != null) {
            return odinEnrichedMetricsProvider;
        }
        throw new NullPointerException("odinEnrichedMetricsProvider is marked non-null but is null");
    }

    @Provides
    @Singleton
    public OdinModule provideOdinModule(OdinModuleImpl odinModuleImpl, LoggingProvider loggingProvider, @Named(OdinEnrichedMetricsProvider.NAME) MetricsProvider metricsProvider, WeblabProvider weblabProvider, Context context) {
        if (odinModuleImpl == null) {
            throw new NullPointerException("odinModule is marked non-null but is null");
        }
        if (loggingProvider == null) {
            throw new NullPointerException("loggingProvider is marked non-null but is null");
        }
        if (metricsProvider == null) {
            throw new NullPointerException("metricsProvider is marked non-null but is null");
        }
        if (weblabProvider == null) {
            throw new NullPointerException("weblabProvider is marked non-null but is null");
        }
        if (context == null) {
            throw new NullPointerException("applicationContext is marked non-null but is null");
        }
        initializeCamel(loggingProvider, metricsProvider, weblabProvider, context);
        return odinModuleImpl;
    }
}
