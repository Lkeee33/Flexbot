package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ExternalInquiryControllerModule_ExternalInquiryControllerFactory implements Factory<ExternalInquiryController> {
    public final ExternalInquiryControllerModule module;

    public ExternalInquiryControllerModule_ExternalInquiryControllerFactory(ExternalInquiryControllerModule externalInquiryControllerModule) {
        this.module = externalInquiryControllerModule;
    }

    public static ExternalInquiryControllerModule_ExternalInquiryControllerFactory create(ExternalInquiryControllerModule externalInquiryControllerModule) {
        return new ExternalInquiryControllerModule_ExternalInquiryControllerFactory(externalInquiryControllerModule);
    }

    public static ExternalInquiryController externalInquiryController(ExternalInquiryControllerModule externalInquiryControllerModule) {
        return (ExternalInquiryController) Preconditions.checkNotNullFromProvides(externalInquiryControllerModule.externalInquiryController());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return externalInquiryController(this.module);
    }
}
