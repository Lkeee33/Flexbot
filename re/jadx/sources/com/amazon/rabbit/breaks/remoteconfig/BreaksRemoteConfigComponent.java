package com.amazon.rabbit.breaks.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: BreaksRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/breaks/remoteconfig/BreaksRemoteConfigComponent;", "", "provideThirdPartyPayrollIntegrationAndroid", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideThirdPartyPayrollAlertSuppressionMinutes", "provideThirdPartyPayrollRefreshGuardMinutes", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BreaksRemoteConfigComponent {

    /* JADX INFO: compiled from: BreaksRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideThirdPartyPayrollAlertSuppressionMinutes(BreaksRemoteConfigComponent breaksRemoteConfigComponent) {
            return BreaksRemoteConfigComponent.super.provideThirdPartyPayrollAlertSuppressionMinutes();
        }

        @Deprecated
        public static RemoteConfigId provideThirdPartyPayrollIntegrationAndroid(BreaksRemoteConfigComponent breaksRemoteConfigComponent) {
            return BreaksRemoteConfigComponent.super.provideThirdPartyPayrollIntegrationAndroid();
        }

        @Deprecated
        public static RemoteConfigId provideThirdPartyPayrollRefreshGuardMinutes(BreaksRemoteConfigComponent breaksRemoteConfigComponent) {
            return BreaksRemoteConfigComponent.super.provideThirdPartyPayrollRefreshGuardMinutes();
        }
    }

    default RemoteConfigId provideThirdPartyPayrollAlertSuppressionMinutes() {
        return BreaksRemoteConfig.THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES;
    }

    default RemoteConfigId provideThirdPartyPayrollIntegrationAndroid() {
        return BreaksRemoteConfig.THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID;
    }

    default RemoteConfigId provideThirdPartyPayrollRefreshGuardMinutes() {
        return BreaksRemoteConfig.THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES;
    }
}
