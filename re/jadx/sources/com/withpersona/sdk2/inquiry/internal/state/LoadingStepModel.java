package com.withpersona.sdk2.inquiry.internal.state;

import com.withpersona.sdk2.inquiry.internal.InquiryWorkflow$Screen;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntermediateStepModel.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LoadingStepModel implements IntermediateStepModel {
    public final InquiryWorkflow$Screen.InquiryLoadingScreen inquiryLoadingScreen;

    public LoadingStepModel(InquiryWorkflow$Screen.InquiryLoadingScreen inquiryLoadingScreen) {
        Intrinsics.checkNotNullParameter(inquiryLoadingScreen, "inquiryLoadingScreen");
        this.inquiryLoadingScreen = inquiryLoadingScreen;
    }

    @Override // com.withpersona.sdk2.inquiry.internal.state.IntermediateStepModel
    public final String getName() {
        return "$pi2_loading";
    }
}
