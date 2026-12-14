package com.amazon.rabbit.gate;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentimaxAIChatGate.kt */
/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\r\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/gate/SentimaxAIChatGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isSentimaxAIChatEnabled", "", "()Z", "isFirstTreatmentEnabled", "isSecondTreatmentEnabled", "isSentimaxMessageBusEnabled", "isMessageBusFirstTreatmentEnabled", "isMessageBusSecondTreatmentEnabled", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SentimaxAIChatGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public SentimaxAIChatGate(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    private final boolean isFirstTreatmentEnabled() {
        return this.weblabManager.isTreatment(Weblab.ENABLE_SENTIMAX_CHAT, "T1") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.ENABLE_SENTIMAX_CHAT);
    }

    private final boolean isMessageBusFirstTreatmentEnabled() {
        return this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_ENABLE_SENTIMAX_MESSAGE_BUS, "T1") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.ENABLE_SENTIMAX_MESSAGE_BUS);
    }

    private final boolean isMessageBusSecondTreatmentEnabled() {
        return this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_ENABLE_SENTIMAX_MESSAGE_BUS, "T2");
    }

    private final boolean isSecondTreatmentEnabled() {
        return this.weblabManager.isTreatment(Weblab.ENABLE_SENTIMAX_CHAT, "T2");
    }

    public boolean isSentimaxAIChatEnabled() {
        return isFirstTreatmentEnabled() || isSecondTreatmentEnabled();
    }

    public boolean isSentimaxMessageBusEnabled() {
        if (isSentimaxAIChatEnabled()) {
            return isMessageBusFirstTreatmentEnabled() || isMessageBusSecondTreatmentEnabled();
        }
        return false;
    }
}
