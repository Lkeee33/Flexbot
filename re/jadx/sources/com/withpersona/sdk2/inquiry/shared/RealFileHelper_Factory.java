package com.withpersona.sdk2.inquiry.shared;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RealFileHelper_Factory implements Factory<RealFileHelper> {

    public static final class InstanceHolder {
        static final RealFileHelper_Factory INSTANCE = new RealFileHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static RealFileHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RealFileHelper newInstance() {
        return new RealFileHelper();
    }

    @Override // javax.inject.Provider
    public RealFileHelper get() {
        return newInstance();
    }
}
