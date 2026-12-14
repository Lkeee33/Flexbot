package com.withpersona.sdk2.inquiry.sna;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SilentNetworkAuthWorker_Factory_Factory implements Factory<SilentNetworkAuthWorker.Factory> {

    public static final class InstanceHolder {
        static final SilentNetworkAuthWorker_Factory_Factory INSTANCE = new SilentNetworkAuthWorker_Factory_Factory();

        private InstanceHolder() {
        }
    }

    public static SilentNetworkAuthWorker_Factory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SilentNetworkAuthWorker.Factory newInstance() {
        return new SilentNetworkAuthWorker.Factory();
    }

    @Override // javax.inject.Provider
    public SilentNetworkAuthWorker.Factory get() {
        return newInstance();
    }
}
