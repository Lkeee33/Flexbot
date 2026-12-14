package com.amazon.rabbit.android.accesspoints.gating;

import com.amazon.rabbit.accesspoints.api.gating.AdolDropoffGate;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdolDropoffGateImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/gating/AdolDropoffGateImpl;", "Lcom/amazon/rabbit/accesspoints/api/gating/AdolDropoffGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isDropoffEnabled", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdolDropoffGateImpl implements AdolDropoffGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    public AdolDropoffGateImpl(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.accesspoints.api.gating.AdolDropoffGate
    public boolean isDropoffEnabled() {
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_ANDROID_ADOL_DROPOFF;
        return (weblabManager.isTreatment(weblab, "T1") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.ENABLE_ADOL_DROPOFF)) || this.weblabManager.isTreatment(weblab, "T2");
    }
}
