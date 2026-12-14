package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneClickAccessAwarenessGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\b"}, d2 = {"isPostScanEnabled", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)Z", "isPreScanEnabled", "isAccessInformationAwarenessFeatureEnabled", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)Z", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OneClickAccessAwarenessGateKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAccessInformationAwarenessFeatureEnabled(RemoteConfigFacade remoteConfigFacade) {
        return remoteConfigFacade.isFeatureEnabled(RemoteFeature.AMAZON_ACCESS_INFORMATION_AWARENESS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPostScanEnabled(WeblabManager weblabManager) {
        return weblabManager.isTreatment(Weblab.AMAZON_ACCESS_INFORMATION_AWARENESS, "T2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPreScanEnabled(WeblabManager weblabManager) {
        return weblabManager.isTreatment(Weblab.AMAZON_ACCESS_INFORMATION_AWARENESS, "T3");
    }
}
