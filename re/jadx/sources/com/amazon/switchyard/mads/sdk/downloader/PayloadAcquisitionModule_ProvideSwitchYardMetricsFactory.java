package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.dagger.internal.Preconditions;
import com.amazon.switchyard.sdk.core.metrics.SwitchYardMetrics;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvideSwitchYardMetricsFactory implements Factory<SwitchYardMetrics> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final PayloadAcquisitionModule module;

    public PayloadAcquisitionModule_ProvideSwitchYardMetricsFactory(PayloadAcquisitionModule payloadAcquisitionModule) {
        this.module = payloadAcquisitionModule;
    }

    public static Factory<SwitchYardMetrics> create(PayloadAcquisitionModule payloadAcquisitionModule) {
        return new PayloadAcquisitionModule_ProvideSwitchYardMetricsFactory(payloadAcquisitionModule);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public SwitchYardMetrics get() {
        return (SwitchYardMetrics) Preconditions.checkNotNull(this.module.provideSwitchYardMetrics(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
