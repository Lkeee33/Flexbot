package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.dagger.internal.Preconditions;
import com.amazon.switchyard.mads.sdk.state.UpdateStateMachine;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvideUpdateStateMachineFactory implements Factory<UpdateStateMachine> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final PayloadAcquisitionModule module;

    public PayloadAcquisitionModule_ProvideUpdateStateMachineFactory(PayloadAcquisitionModule payloadAcquisitionModule) {
        this.module = payloadAcquisitionModule;
    }

    public static Factory<UpdateStateMachine> create(PayloadAcquisitionModule payloadAcquisitionModule) {
        return new PayloadAcquisitionModule_ProvideUpdateStateMachineFactory(payloadAcquisitionModule);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public UpdateStateMachine get() {
        return (UpdateStateMachine) Preconditions.checkNotNull(this.module.provideUpdateStateMachine(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
