package com.withpersona.sdk2.camera.camera2;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class CameraChoiceHelper_Factory implements Factory<CameraChoiceHelper> {

    public static final class InstanceHolder {
        static final CameraChoiceHelper_Factory INSTANCE = new CameraChoiceHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static CameraChoiceHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CameraChoiceHelper newInstance() {
        return new CameraChoiceHelper();
    }

    @Override // javax.inject.Provider
    public CameraChoiceHelper get() {
        return newInstance();
    }
}
