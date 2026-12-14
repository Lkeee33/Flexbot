package com.withpersona.sdk2.inquiry.sandbox;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class SandboxFlags_Factory implements Factory<SandboxFlags> {

    public static final class InstanceHolder {
        static final SandboxFlags_Factory INSTANCE = new SandboxFlags_Factory();

        private InstanceHolder() {
        }
    }

    public static SandboxFlags_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SandboxFlags newInstance() {
        return new SandboxFlags();
    }

    @Override // javax.inject.Provider
    public SandboxFlags get() {
        return newInstance();
    }
}
