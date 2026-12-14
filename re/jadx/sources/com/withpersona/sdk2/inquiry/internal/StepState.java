package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.shared.inquiry_session.InquirySessionConfig;

/* JADX INFO: compiled from: InquiryState.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface StepState {
    String getInquiryId();

    InquirySessionConfig getInquirySessionConfig();

    String getRedirectUri();

    String getSessionToken();

    StepStyle getStyles();

    String getTrackingEventsUrl();
}
