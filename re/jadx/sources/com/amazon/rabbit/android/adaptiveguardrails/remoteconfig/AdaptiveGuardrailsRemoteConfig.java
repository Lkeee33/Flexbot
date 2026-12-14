package com.amazon.rabbit.android.adaptiveguardrails.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdaptiveGuardrailsRemoteConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/remoteconfig/AdaptiveGuardrailsRemoteConfig;", "", "<init>", "()V", "photoFeedbackGuardrail", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getPhotoFeedbackGuardrail", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "adaptiveIncidentLimit", "getAdaptiveIncidentLimit", "scanEvidencePackageTransfer", "getScanEvidencePackageTransfer", "scanEvidencePackageTransferDisabled", "getScanEvidencePackageTransferDisabled", "phoneNumberVerification", "getPhoneNumberVerification", "notesAckGuardrail", "getNotesAckGuardrail", "attendedPodNoBusinessHours", "getAttendedPodNoBusinessHours", "cdpMailroomValidation", "getCdpMailroomValidation", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdaptiveGuardrailsRemoteConfig {
    public static final AdaptiveGuardrailsRemoteConfig INSTANCE = new AdaptiveGuardrailsRemoteConfig();
    private static final RemoteConfigId photoFeedbackGuardrail = new RemoteConfigKey("ADAPTIVE_GUARDRAILS_PHOTO_FEEDBACK_GUARDRAIL", null, false, 6, null);
    private static final RemoteConfigId adaptiveIncidentLimit = new RemoteConfigKey("RABBIT_ADAPTIVE_INCIDENT_LIMIT", null, false, 6, null);
    private static final RemoteConfigId scanEvidencePackageTransfer = new RemoteConfigKey("RABBIT_SCAN_EVIDENCE_PACKAGE_TRANSFER", null, false, 6, null);
    private static final RemoteConfigId scanEvidencePackageTransferDisabled = new RemoteConfigKey("RABBIT_SCAN_EVIDENCE_PACKAGE_TRANSFER_DISABLED", null, false, 6, null);
    private static final RemoteConfigId phoneNumberVerification = new RemoteConfigKey("RABBIT_ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION", null, false, 6, null);
    private static final RemoteConfigId notesAckGuardrail = new RemoteConfigKey("RABBIT_ADAPTIVE_GUARDRAILS_NOTES_ACK_GUARDRAIL", null, false, 6, null);
    private static final RemoteConfigId attendedPodNoBusinessHours = new RemoteConfigKey("RABBIT_ADAPTIVE_GUARDRAILS_ATTENDED_POD_NO_BUSINESS_HOURS", null, false, 6, null);
    private static final RemoteConfigId cdpMailroomValidation = new RemoteConfigKey("RABBIT_ADAPTIVE_GUARDRAILS_CDP_MAILROOM_VALIDATION", null, false, 6, null);

    private AdaptiveGuardrailsRemoteConfig() {
    }

    public final RemoteConfigId getAdaptiveIncidentLimit() {
        return adaptiveIncidentLimit;
    }

    public final RemoteConfigId getAttendedPodNoBusinessHours() {
        return attendedPodNoBusinessHours;
    }

    public final RemoteConfigId getCdpMailroomValidation() {
        return cdpMailroomValidation;
    }

    public final RemoteConfigId getNotesAckGuardrail() {
        return notesAckGuardrail;
    }

    public final RemoteConfigId getPhoneNumberVerification() {
        return phoneNumberVerification;
    }

    public final RemoteConfigId getPhotoFeedbackGuardrail() {
        return photoFeedbackGuardrail;
    }

    public final RemoteConfigId getScanEvidencePackageTransfer() {
        return scanEvidencePackageTransfer;
    }

    public final RemoteConfigId getScanEvidencePackageTransferDisabled() {
        return scanEvidencePackageTransferDisabled;
    }
}
