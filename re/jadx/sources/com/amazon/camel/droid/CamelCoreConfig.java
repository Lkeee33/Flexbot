package com.amazon.camel.droid;

import android.content.Context;
import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import com.amazon.accesspointdx.common.interfaces.MetricsProvider;
import com.amazon.accesspointdx.common.interfaces.WeblabProvider;

/* JADX INFO: loaded from: classes23.dex */
public class CamelCoreConfig {
    private Context applicationContext;
    private final LoggingProvider loggingProvider;
    private final MetricsProvider metricsProvider;
    private final WeblabProvider weblabProvider;

    public CamelCoreConfig(LoggingProvider loggingProvider, MetricsProvider metricsProvider, WeblabProvider weblabProvider, Context context) {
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
        this.loggingProvider = loggingProvider;
        this.metricsProvider = metricsProvider;
        this.weblabProvider = weblabProvider;
        this.applicationContext = context;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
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
