package com.amazon.rabbit.doorstepservices.shared.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoorstepRemoteConfig.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/shared/remoteconfig/DoorstepRemoteConfig;", "", "<init>", "()V", "doorstepCustomerChoiceSummaryEnabled", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getDoorstepCustomerChoiceSummaryEnabled", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "continueButtonElapsedTimeSeconds", "getContinueButtonElapsedTimeSeconds", "doorstepExchangeSummaryMaxNotificationRetryAttempts", "getDoorstepExchangeSummaryMaxNotificationRetryAttempts", "preventReattemptItemVerificationEnabled", "getPreventReattemptItemVerificationEnabled", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DoorstepRemoteConfig {
    public static final DoorstepRemoteConfig INSTANCE = new DoorstepRemoteConfig();
    private static final RemoteConfigId continueButtonElapsedTimeSeconds;
    private static final RemoteConfigId doorstepCustomerChoiceSummaryEnabled;
    private static final RemoteConfigId doorstepExchangeSummaryMaxNotificationRetryAttempts;
    private static final RemoteConfigId preventReattemptItemVerificationEnabled;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        doorstepCustomerChoiceSummaryEnabled = new RemoteConfigKey("BB_IMPROVE_DOORSTEP_TRANSPARENCY_CUSTOMER_CHOICE_SUMMARY", remoteConfigValueType, false, 4, null);
        RemoteConfigValueType remoteConfigValueType2 = RemoteConfigValueType.DOUBLE;
        continueButtonElapsedTimeSeconds = new RemoteConfigKey("BB_IMPROVE_DOORSTEP_TRANSPARENCY_CUSTOMER_SUMMARY_CONTINUE_BUTTON_ELAPSED_TIME", remoteConfigValueType2, false, 4, null);
        doorstepExchangeSummaryMaxNotificationRetryAttempts = new RemoteConfigKey("BB_DOORSTEP_TRANSPARENCY_MAX_NOTIFICATION_RETRIES", remoteConfigValueType2, false, 4, null);
        preventReattemptItemVerificationEnabled = new RemoteConfigKey("BB_PREVENT_REATTEMPT_ITEM_VERIFICATION", remoteConfigValueType, false, 4, null);
    }

    private DoorstepRemoteConfig() {
    }

    public final RemoteConfigId getContinueButtonElapsedTimeSeconds() {
        return continueButtonElapsedTimeSeconds;
    }

    public final RemoteConfigId getDoorstepCustomerChoiceSummaryEnabled() {
        return doorstepCustomerChoiceSummaryEnabled;
    }

    public final RemoteConfigId getDoorstepExchangeSummaryMaxNotificationRetryAttempts() {
        return doorstepExchangeSummaryMaxNotificationRetryAttempts;
    }

    public final RemoteConfigId getPreventReattemptItemVerificationEnabled() {
        return preventReattemptItemVerificationEnabled;
    }
}
