package com.amazon.weblab.mobile.migrationhelper;

import com.amazon.weblab.DynamicConfigurationProvider;

/* JADX INFO: loaded from: classes18.dex */
public class WeblabDynamicConfigurationProvider implements DynamicConfigurationProvider {
    private volatile String currentDirectedId;
    private volatile String currentMarketplaceId;
    private volatile String currentSessionId;

    public WeblabDynamicConfigurationProvider(String str, String str2, String str3) {
        this.currentMarketplaceId = str;
        this.currentDirectedId = str2;
        this.currentSessionId = str3;
    }

    @Override // com.amazon.weblab.DynamicConfigurationProvider
    public String getCurrentDirectedId() {
        return this.currentDirectedId;
    }

    @Override // com.amazon.weblab.DynamicConfigurationProvider
    public String getCurrentMarketplaceId() {
        return this.currentMarketplaceId;
    }

    @Override // com.amazon.weblab.DynamicConfigurationProvider
    public String getCurrentSessionId() {
        return this.currentSessionId;
    }

    public void setCurrentDirectedId(String str) {
        this.currentDirectedId = str;
    }

    public void setCurrentMarketplaceId(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("marketplaceId can't be null nor empty");
        }
        this.currentMarketplaceId = str;
    }

    public void setCurrentSessionId(String str) {
        this.currentSessionId = str;
    }
}
