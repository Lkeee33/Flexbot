package com.withpersona.sdk2.inquiry.internal;

import android.app.Application;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class InquiryActivityModule_ApplicationFactory implements Factory<Application> {
    public final InquiryActivityModule module;

    public InquiryActivityModule_ApplicationFactory(InquiryActivityModule inquiryActivityModule) {
        this.module = inquiryActivityModule;
    }

    public static Application application(InquiryActivityModule inquiryActivityModule) {
        return (Application) Preconditions.checkNotNullFromProvides(inquiryActivityModule.application());
    }

    public static InquiryActivityModule_ApplicationFactory create(InquiryActivityModule inquiryActivityModule) {
        return new InquiryActivityModule_ApplicationFactory(inquiryActivityModule);
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return application(this.module);
    }
}
