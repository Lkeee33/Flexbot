package com.amazonaws.mobileconnectors.amazonmobileanalytics;

import com.amazonaws.ClientConfiguration;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class AnalyticsConfig {
    private boolean allowEventCollection;
    private boolean allowWANDelivery;
    private ClientConfiguration clientConfiguration;

    public AnalyticsConfig() {
        this(new ClientConfiguration());
    }

    public AnalyticsConfig(ClientConfiguration clientConfiguration) {
        this.allowEventCollection = true;
        this.allowWANDelivery = true;
        if (clientConfiguration == null) {
            throw new IllegalArgumentException();
        }
        this.clientConfiguration = new ClientConfiguration(clientConfiguration);
    }

    public boolean getAllowEventCollection() {
        return this.allowEventCollection;
    }

    public boolean getAllowWANDelivery() {
        return this.allowWANDelivery;
    }

    public ClientConfiguration getClientConfiguration() {
        return this.clientConfiguration;
    }

    public AnalyticsConfig withAllowsEventCollection(boolean z2) {
        this.allowEventCollection = z2;
        return this;
    }

    public AnalyticsConfig withAllowsWANDelivery(boolean z2) {
        this.allowWANDelivery = z2;
        return this;
    }

    public AnalyticsConfig withClientConfiguration(ClientConfiguration clientConfiguration) {
        this.clientConfiguration = new ClientConfiguration(clientConfiguration);
        return this;
    }
}
