package com.amazon.rabbit.doorstepservices.shared.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoorstepRemoteConfig.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/shared/remoteconfig/DoorstepRemoteConfigComponent;", "", "provideDoorstepCustomerChoiceSummaryEnabled", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideContinueButtonElapsedTimeSeconds", "provideDoorstepExchangeSummaryMaxNotificationRetryAttempts", "providePreventReattemptItemVerificationEnabled", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DoorstepRemoteConfigComponent {

    /* JADX INFO: compiled from: DoorstepRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideContinueButtonElapsedTimeSeconds(DoorstepRemoteConfigComponent doorstepRemoteConfigComponent) {
            return DoorstepRemoteConfigComponent.super.provideContinueButtonElapsedTimeSeconds();
        }

        @Deprecated
        public static RemoteConfigId provideDoorstepCustomerChoiceSummaryEnabled(DoorstepRemoteConfigComponent doorstepRemoteConfigComponent) {
            return DoorstepRemoteConfigComponent.super.provideDoorstepCustomerChoiceSummaryEnabled();
        }

        @Deprecated
        public static RemoteConfigId provideDoorstepExchangeSummaryMaxNotificationRetryAttempts(DoorstepRemoteConfigComponent doorstepRemoteConfigComponent) {
            return DoorstepRemoteConfigComponent.super.provideDoorstepExchangeSummaryMaxNotificationRetryAttempts();
        }

        @Deprecated
        public static RemoteConfigId providePreventReattemptItemVerificationEnabled(DoorstepRemoteConfigComponent doorstepRemoteConfigComponent) {
            return DoorstepRemoteConfigComponent.super.providePreventReattemptItemVerificationEnabled();
        }
    }

    default RemoteConfigId provideContinueButtonElapsedTimeSeconds() {
        return DoorstepRemoteConfig.INSTANCE.getContinueButtonElapsedTimeSeconds();
    }

    default RemoteConfigId provideDoorstepCustomerChoiceSummaryEnabled() {
        return DoorstepRemoteConfig.INSTANCE.getDoorstepCustomerChoiceSummaryEnabled();
    }

    default RemoteConfigId provideDoorstepExchangeSummaryMaxNotificationRetryAttempts() {
        return DoorstepRemoteConfig.INSTANCE.getDoorstepExchangeSummaryMaxNotificationRetryAttempts();
    }

    default RemoteConfigId providePreventReattemptItemVerificationEnabled() {
        return DoorstepRemoteConfig.INSTANCE.getPreventReattemptItemVerificationEnabled();
    }
}
