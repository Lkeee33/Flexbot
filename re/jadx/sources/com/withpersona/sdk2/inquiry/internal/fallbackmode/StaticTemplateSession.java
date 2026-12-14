package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.lifecycle.SavedStateHandle;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import com.withpersona.sdk2.inquiry.internal.InquiryState;
import com.withpersona.sdk2.inquiry.internal.network.ConversionsKt;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.shared.inquiry_session.InquirySessionConfig;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StaticTemplateSession.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StaticTemplateSession {
    public final String authorization;
    public final String inquiryId;
    public final SavedStateHandle savedStateHandle;
    public final List<NextStep> steps;

    /* JADX INFO: compiled from: StaticTemplateSession.kt */
    @AssistedFactory
    public interface Factory {
        StaticTemplateSession create(String str, List list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AssistedInject
    public StaticTemplateSession(@Assisted List<? extends NextStep> steps, @Assisted String sessionToken, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.steps = steps;
        this.savedStateHandle = savedStateHandle;
        this.inquiryId = AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)");
        this.authorization = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Bearer ", sessionToken);
    }

    public final InquiryState currentStepAsInquiryState$inquiry_internal_release() {
        NextStep nextStep = this.steps.get(getCurrentStepIndex());
        if (nextStep instanceof NextStep.Ui) {
            NextStep.Ui ui = (NextStep.Ui) nextStep;
            InquirySessionConfig.INSTANCE.getClass();
            return ConversionsKt.toInquiryState$default(ui, this.authorization, this.inquiryId, "fake_status", (Map) null, InquirySessionConfig.Default, (String) null, (String) null, 96, (Object) null);
        }
        if (nextStep instanceof NextStep.GovernmentId) {
            NextStep.GovernmentId governmentId = (NextStep.GovernmentId) nextStep;
            InquirySessionConfig.INSTANCE.getClass();
            return ConversionsKt.toInquiryState$default(governmentId, this.authorization, this.inquiryId, (String) null, InquirySessionConfig.Default, (String) null, (String) null, 48, (Object) null);
        }
        if (nextStep instanceof NextStep.Selfie) {
            NextStep.Selfie selfie = (NextStep.Selfie) nextStep;
            InquirySessionConfig.INSTANCE.getClass();
            return ConversionsKt.toInquiryState$default(selfie, this.authorization, this.inquiryId, InquirySessionConfig.Default, (String) null, (String) null, 24, (Object) null);
        }
        if (nextStep instanceof NextStep.Document) {
            NextStep.Document document = (NextStep.Document) nextStep;
            InquirySessionConfig.INSTANCE.getClass();
            return ConversionsKt.toInquiryState$default(document, this.authorization, this.inquiryId, InquirySessionConfig.Default, (String) null, (String) null, 24, (Object) null);
        }
        if (nextStep instanceof NextStep.Complete) {
            NextStep.Complete complete = (NextStep.Complete) nextStep;
            InquirySessionConfig.INSTANCE.getClass();
            return ConversionsKt.toInquiryState$default(complete, this.authorization, this.inquiryId, "fake_status", (Map) null, InquirySessionConfig.Default, (String) null, (String) null, 32, (Object) null);
        }
        if (!(nextStep instanceof NextStep.Integration)) {
            if (Intrinsics.areEqual(nextStep, NextStep.Unknown.INSTANCE)) {
                throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown type for step ", nextStep.getName()));
            }
            throw new NoWhenBranchMatchedException();
        }
        NextStep.Integration integration = (NextStep.Integration) nextStep;
        InquirySessionConfig.INSTANCE.getClass();
        return ConversionsKt.toInquiryState$default(integration, this.authorization, this.inquiryId, "fake_status", InquirySessionConfig.Default, (String) null, (String) null, 48, (Object) null);
    }

    public final int getCurrentStepIndex() {
        Integer num = (Integer) this.savedStateHandle.get("current_fallback_mode_step_index");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
