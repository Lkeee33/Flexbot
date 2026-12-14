package com.amazon.rabbit.android.adaptiveguardrails.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdaptiveGuardrailsRemoteConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017J\b\u0010\u0007\u001a\u00020\u0003H\u0017J\b\u0010\b\u001a\u00020\u0003H\u0017J\b\u0010\t\u001a\u00020\u0003H\u0017J\b\u0010\n\u001a\u00020\u0003H\u0017¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/remoteconfig/AdaptiveGuardrailsRemoteConfigComponent;", "", "providePhotoFeedbackGuardrail", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideAdaptiveIncidentLimit", "provideScanEvidencePackageTransfer", "provideScanEvidencePackageTransferDisabled", "providePhoneNumberVerification", "provideNotesAckGuardrail", "provideCdpMailroomValidation", "provideAttendedPodNoBusinessHours", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdaptiveGuardrailsRemoteConfigComponent {

    /* JADX INFO: compiled from: AdaptiveGuardrailsRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideAdaptiveIncidentLimit(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideAdaptiveIncidentLimit();
        }

        @Deprecated
        public static RemoteConfigId provideAttendedPodNoBusinessHours(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideAttendedPodNoBusinessHours();
        }

        @Deprecated
        public static RemoteConfigId provideCdpMailroomValidation(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideCdpMailroomValidation();
        }

        @Deprecated
        public static RemoteConfigId provideNotesAckGuardrail(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideNotesAckGuardrail();
        }

        @Deprecated
        public static RemoteConfigId providePhoneNumberVerification(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.providePhoneNumberVerification();
        }

        @Deprecated
        public static RemoteConfigId providePhotoFeedbackGuardrail(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.providePhotoFeedbackGuardrail();
        }

        @Deprecated
        public static RemoteConfigId provideScanEvidencePackageTransfer(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideScanEvidencePackageTransfer();
        }

        @Deprecated
        public static RemoteConfigId provideScanEvidencePackageTransferDisabled(AdaptiveGuardrailsRemoteConfigComponent adaptiveGuardrailsRemoteConfigComponent) {
            return AdaptiveGuardrailsRemoteConfigComponent.super.provideScanEvidencePackageTransferDisabled();
        }
    }

    default RemoteConfigId provideAdaptiveIncidentLimit() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getAdaptiveIncidentLimit();
    }

    default RemoteConfigId provideAttendedPodNoBusinessHours() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getAttendedPodNoBusinessHours();
    }

    default RemoteConfigId provideCdpMailroomValidation() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getCdpMailroomValidation();
    }

    default RemoteConfigId provideNotesAckGuardrail() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getNotesAckGuardrail();
    }

    default RemoteConfigId providePhoneNumberVerification() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getPhoneNumberVerification();
    }

    default RemoteConfigId providePhotoFeedbackGuardrail() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getPhotoFeedbackGuardrail();
    }

    default RemoteConfigId provideScanEvidencePackageTransfer() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getScanEvidencePackageTransfer();
    }

    default RemoteConfigId provideScanEvidencePackageTransferDisabled() {
        return AdaptiveGuardrailsRemoteConfig.INSTANCE.getScanEvidencePackageTransferDisabled();
    }
}
