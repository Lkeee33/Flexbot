package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: SlideRuleRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/SlideRuleRemoteConfig;", "", "<init>", "()V", "autoCloseMinutes", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getAutoCloseMinutes", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "safetyTimeoutMinutes", "getSafetyTimeoutMinutes", "repromptOnStatusChange", "getRepromptOnStatusChange", "multiInjectionEnabled", "getMultiInjectionEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SlideRuleRemoteConfig {
    public static final int $stable;
    public static final SlideRuleRemoteConfig INSTANCE = new SlideRuleRemoteConfig();
    private static final RemoteConfigId autoCloseMinutes;
    private static final RemoteConfigId multiInjectionEnabled;
    private static final RemoteConfigId repromptOnStatusChange;
    private static final RemoteConfigId safetyTimeoutMinutes;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.DOUBLE;
        autoCloseMinutes = new RemoteConfigKey("SLIDE_RULE_AUTO_CLOSE_MINUTES", remoteConfigValueType, false, 4, null);
        safetyTimeoutMinutes = new RemoteConfigKey("SLIDE_RULE_PRE_INJECTION_SAFETY_TIMEOUT_MINUTES", remoteConfigValueType, false, 4, null);
        RemoteConfigValueType remoteConfigValueType2 = RemoteConfigValueType.BOOLEAN;
        repromptOnStatusChange = new RemoteConfigKey("SLIDE_RULE_REPROMPT_ON_STATUS_CHANGE_SAME_TOKEN", remoteConfigValueType2, false, 4, null);
        multiInjectionEnabled = new RemoteConfigKey("SLIDE_RULE_MULTI_INJECTION_ENABLED", remoteConfigValueType2, false, 4, null);
        $stable = 8;
    }

    private SlideRuleRemoteConfig() {
    }

    public final RemoteConfigId getAutoCloseMinutes() {
        return autoCloseMinutes;
    }

    public final RemoteConfigId getMultiInjectionEnabled() {
        return multiInjectionEnabled;
    }

    public final RemoteConfigId getRepromptOnStatusChange() {
        return repromptOnStatusChange;
    }

    public final RemoteConfigId getSafetyTimeoutMinutes() {
        return safetyTimeoutMinutes;
    }
}
