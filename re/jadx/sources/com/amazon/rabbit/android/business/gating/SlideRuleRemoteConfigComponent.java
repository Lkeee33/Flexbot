package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: SlideRuleRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/SlideRuleRemoteConfigComponent;", "", "provideSlideRuleAutoClose", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideSlideRuleSafetyTimeout", "provideSlideRuleRepromptOnStatusChange", "provideSlideRuleMultiInjection", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SlideRuleRemoteConfigComponent {

    /* JADX INFO: compiled from: SlideRuleRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideSlideRuleAutoClose(SlideRuleRemoteConfigComponent slideRuleRemoteConfigComponent) {
            return SlideRuleRemoteConfigComponent.super.provideSlideRuleAutoClose();
        }

        @Deprecated
        public static RemoteConfigId provideSlideRuleMultiInjection(SlideRuleRemoteConfigComponent slideRuleRemoteConfigComponent) {
            return SlideRuleRemoteConfigComponent.super.provideSlideRuleMultiInjection();
        }

        @Deprecated
        public static RemoteConfigId provideSlideRuleRepromptOnStatusChange(SlideRuleRemoteConfigComponent slideRuleRemoteConfigComponent) {
            return SlideRuleRemoteConfigComponent.super.provideSlideRuleRepromptOnStatusChange();
        }

        @Deprecated
        public static RemoteConfigId provideSlideRuleSafetyTimeout(SlideRuleRemoteConfigComponent slideRuleRemoteConfigComponent) {
            return SlideRuleRemoteConfigComponent.super.provideSlideRuleSafetyTimeout();
        }
    }

    default RemoteConfigId provideSlideRuleAutoClose() {
        return SlideRuleRemoteConfig.INSTANCE.getAutoCloseMinutes();
    }

    default RemoteConfigId provideSlideRuleMultiInjection() {
        return SlideRuleRemoteConfig.INSTANCE.getMultiInjectionEnabled();
    }

    default RemoteConfigId provideSlideRuleRepromptOnStatusChange() {
        return SlideRuleRemoteConfig.INSTANCE.getRepromptOnStatusChange();
    }

    default RemoteConfigId provideSlideRuleSafetyTimeout() {
        return SlideRuleRemoteConfig.INSTANCE.getSafetyTimeoutMinutes();
    }
}
