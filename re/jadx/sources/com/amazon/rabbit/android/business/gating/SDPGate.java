package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SDPGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/SDPGate;", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isTrSDPExperienceEnabled", "", "isFulfillmentSDPExperienceEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SDPGate {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public SDPGate(RemoteConfigFacade remoteConfigFacade, WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.remoteConfigFacade = remoteConfigFacade;
        this.weblabManager = weblabManager;
    }

    public boolean isFulfillmentSDPExperienceEnabled() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.SHARED_DELIVERY_PLACE) && this.weblabManager.isTreatment(Weblab.SHARED_DELIVERY_PLACE, "T2");
    }

    public boolean isTrSDPExperienceEnabled() {
        if (!this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.SHARED_DELIVERY_PLACE)) {
            return false;
        }
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.SHARED_DELIVERY_PLACE;
        return weblabManager.isTreatment(weblab, "T1") || this.weblabManager.isTreatment(weblab, "T2");
    }
}
