package com.withpersona.sdk2.inquiry.shared.image;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RealImageHelper_Factory implements Factory<RealImageHelper> {

    public static final class InstanceHolder {
        static final RealImageHelper_Factory INSTANCE = new RealImageHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static RealImageHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RealImageHelper newInstance() {
        return new RealImageHelper();
    }

    @Override // javax.inject.Provider
    public RealImageHelper get() {
        return newInstance();
    }
}
