package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import com.withpersona.sdk2.inquiry.inline_inquiry.InquiryEvent;
import com.withpersona.sdk2.inquiry.inline_inquiry.ScreenState;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ExternalInquiryController.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ExternalInquiryController {
    MutableSharedFlow getControllerRequestFlow();

    MutableSharedFlow<InquiryEvent> getEventFlow();

    boolean getHandleBackPress();

    MutableStateFlow<ScreenState> getScreenStateFlow();

    boolean isNavBarEnabled();
}
