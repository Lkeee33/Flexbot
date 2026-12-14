package com.amazon.minerva.client.common.internal.provider;

import com.amazon.minerva.client.thirdparty.api.provider.CustomerInfoProvider;

/* JADX INFO: loaded from: classes26.dex */
public class CustomerInfoProviderAdapter implements CustomerInfoProvider {
    private com.amazon.minerva.client.common.api.provider.CustomerInfoProvider mCustomerInfoProvider;

    public CustomerInfoProviderAdapter(com.amazon.minerva.client.common.api.provider.CustomerInfoProvider customerInfoProvider) {
        this.mCustomerInfoProvider = customerInfoProvider;
    }

    @Override // com.amazon.minerva.client.thirdparty.api.provider.CustomerInfoProvider
    public String getCountryOfResidence() {
        return this.mCustomerInfoProvider.getCountryOfResidence();
    }

    @Override // com.amazon.minerva.client.thirdparty.api.provider.CustomerInfoProvider
    public String getMarketplaceId() {
        return this.mCustomerInfoProvider.getMarketplaceId();
    }
}
