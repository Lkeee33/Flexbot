package com.withpersona.sdk2.inquiry.permissions.permissionRequest;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class PermissionsHelper_Factory implements Factory<PermissionsHelper> {

    public static final class InstanceHolder {
        static final PermissionsHelper_Factory INSTANCE = new PermissionsHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static PermissionsHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PermissionsHelper newInstance() {
        return new PermissionsHelper();
    }

    @Override // javax.inject.Provider
    public PermissionsHelper get() {
        return newInstance();
    }
}
