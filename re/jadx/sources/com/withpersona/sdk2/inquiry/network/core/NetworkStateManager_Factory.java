package com.withpersona.sdk2.inquiry.network.core;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class NetworkStateManager_Factory implements Factory<NetworkStateManager> {

    public static final class InstanceHolder {
        static final NetworkStateManager_Factory INSTANCE = new NetworkStateManager_Factory();

        private InstanceHolder() {
        }
    }

    public static NetworkStateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NetworkStateManager newInstance() {
        return new NetworkStateManager();
    }

    @Override // javax.inject.Provider
    public NetworkStateManager get() {
        return newInstance();
    }
}
