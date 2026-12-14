package com.withpersona.sdk2.inquiry.internal;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.shared.coroutines.ViewModelCoroutineScope"})
public final class InquiryActivityModule_LifecycleCoroutineScopeFactory implements Factory<CoroutineScope> {
    public final InquiryActivityModule module;

    public InquiryActivityModule_LifecycleCoroutineScopeFactory(InquiryActivityModule inquiryActivityModule) {
        this.module = inquiryActivityModule;
    }

    public static InquiryActivityModule_LifecycleCoroutineScopeFactory create(InquiryActivityModule inquiryActivityModule) {
        return new InquiryActivityModule_LifecycleCoroutineScopeFactory(inquiryActivityModule);
    }

    public static CoroutineScope lifecycleCoroutineScope(InquiryActivityModule inquiryActivityModule) {
        return (CoroutineScope) Preconditions.checkNotNullFromProvides(inquiryActivityModule.lifecycleCoroutineScope());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return lifecycleCoroutineScope(this.module);
    }
}
