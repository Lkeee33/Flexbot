package com.amazon.accesspointdxcore;

import android.content.Context;
import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import com.amazon.accesspointdxcore.interfaces.accessors.DatabaseAccessor;
import com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider;
import com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider;

/* JADX INFO: loaded from: classes22.dex */
public class AccessPointDXCoreConfig {
    private final Context applicationContext;
    private final DatabaseAccessor databaseAccessor;
    private final LoggingProvider loggingProvider;
    private final MetricsProvider metricsProvider;
    private final WeblabProvider weblabProvider;

    public AccessPointDXCoreConfig(DatabaseAccessor databaseAccessor, LoggingProvider loggingProvider, MetricsProvider metricsProvider, WeblabProvider weblabProvider, Context context) {
        this.databaseAccessor = databaseAccessor;
        this.loggingProvider = loggingProvider;
        this.metricsProvider = metricsProvider;
        this.weblabProvider = weblabProvider;
        this.applicationContext = context;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public DatabaseAccessor getDatabaseAccessor() {
        return this.databaseAccessor;
    }

    public LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    public MetricsProvider getMetricsProvider() {
        return this.metricsProvider;
    }

    public WeblabProvider getWeblabProvider() {
        return this.weblabProvider;
    }
}
