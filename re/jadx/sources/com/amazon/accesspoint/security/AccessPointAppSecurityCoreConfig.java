package com.amazon.accesspoint.security;

import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import com.amazon.accesspointdx.common.interfaces.MetricsProvider;

/* JADX INFO: loaded from: classes22.dex */
public class AccessPointAppSecurityCoreConfig {
    private final LoggingProvider loggingProvider;
    private final MetricsProvider metricsProvider;

    public AccessPointAppSecurityCoreConfig(LoggingProvider loggingProvider, MetricsProvider metricsProvider) {
        if (loggingProvider == null) {
            throw new NullPointerException("loggingProvider is marked non-null but is null");
        }
        if (metricsProvider == null) {
            throw new NullPointerException("metricsProvider is marked non-null but is null");
        }
        this.loggingProvider = loggingProvider;
        this.metricsProvider = metricsProvider;
    }

    public LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    public MetricsProvider getMetricsProvider() {
        return this.metricsProvider;
    }
}
