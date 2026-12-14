package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import com.withpersona.sdk2.inquiry.internal.InquiryFragment$createInquiryComponentIfNeeded$externalInquiryController$1;
import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalInquiryControllerModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class ExternalInquiryControllerModule {
    public final InquiryFragment$createInquiryComponentIfNeeded$externalInquiryController$1 externalInquiryController;

    public ExternalInquiryControllerModule(InquiryFragment$createInquiryComponentIfNeeded$externalInquiryController$1 externalInquiryController) {
        Intrinsics.checkNotNullParameter(externalInquiryController, "externalInquiryController");
        this.externalInquiryController = externalInquiryController;
    }

    @Provides
    public final ExternalInquiryController externalInquiryController() {
        return this.externalInquiryController;
    }
}
