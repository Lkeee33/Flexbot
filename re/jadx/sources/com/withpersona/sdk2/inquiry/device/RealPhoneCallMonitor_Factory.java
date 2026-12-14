package com.withpersona.sdk2.inquiry.device;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RealPhoneCallMonitor_Factory implements Factory<RealPhoneCallMonitor> {
    private final Provider<Context> contextProvider;

    private RealPhoneCallMonitor_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static RealPhoneCallMonitor_Factory create(Provider<Context> provider) {
        return new RealPhoneCallMonitor_Factory(provider);
    }

    public static RealPhoneCallMonitor newInstance(Context context) {
        return new RealPhoneCallMonitor(context);
    }

    @Override // javax.inject.Provider
    public RealPhoneCallMonitor get() {
        return newInstance(this.contextProvider.get());
    }
}
