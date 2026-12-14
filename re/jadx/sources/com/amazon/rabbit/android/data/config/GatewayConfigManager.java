package com.amazon.rabbit.android.data.config;

/* JADX INFO: loaded from: classes3.dex */
public interface GatewayConfigManager extends BaseGatewayConfigManager {
    String[] getCountries();

    void reloadEndpoints();
}
