package com.withpersona.sdk2.inquiry.internal.integrity;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class RealStandardIntegrityManagerFactory_Factory implements Factory<RealStandardIntegrityManagerFactory> {

    public static final class InstanceHolder {
        static final RealStandardIntegrityManagerFactory_Factory INSTANCE = new RealStandardIntegrityManagerFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static RealStandardIntegrityManagerFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RealStandardIntegrityManagerFactory newInstance() {
        return new RealStandardIntegrityManagerFactory();
    }

    @Override // javax.inject.Provider
    public RealStandardIntegrityManagerFactory get() {
        return newInstance();
    }
}
