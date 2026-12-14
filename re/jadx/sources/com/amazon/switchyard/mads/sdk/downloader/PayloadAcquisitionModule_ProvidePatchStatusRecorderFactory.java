package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvidePatchStatusRecorderFactory implements Factory<PatchStatusRecorder> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final PayloadAcquisitionModule module;

    public PayloadAcquisitionModule_ProvidePatchStatusRecorderFactory(PayloadAcquisitionModule payloadAcquisitionModule) {
        this.module = payloadAcquisitionModule;
    }

    public static Factory<PatchStatusRecorder> create(PayloadAcquisitionModule payloadAcquisitionModule) {
        return new PayloadAcquisitionModule_ProvidePatchStatusRecorderFactory(payloadAcquisitionModule);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public PatchStatusRecorder get() {
        return (PatchStatusRecorder) Preconditions.checkNotNull(this.module.providePatchStatusRecorder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
