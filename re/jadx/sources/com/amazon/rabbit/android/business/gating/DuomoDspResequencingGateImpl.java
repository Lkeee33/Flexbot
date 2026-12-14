package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DuomoDspResequencingGateImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/DuomoDspResequencingGateImpl;", "Lcom/amazon/rabbit/android/business/gating/DuomoDspResequencingGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isDuomoEnabled", "", "shouldLumosUseNewCorrelationMetadata", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DuomoDspResequencingGateImpl implements DuomoDspResequencingGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public DuomoDspResequencingGateImpl(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.android.business.gating.DuomoDspResequencingGate
    public boolean isDuomoEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.DUOMO_DSP_RESEQUENCING);
        switch (treatment.hashCode()) {
            case 2653:
                if (treatment.equals("T1")) {
                    return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.DUOMO_DSP_RESEQUENCING);
                }
                return false;
            case 2654:
                return treatment.equals("T2");
            case 2655:
                if (treatment.equals("T3")) {
                    return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.DUOMO_DSP_RESEQUENCING);
                }
                return false;
            case 2656:
                return treatment.equals("T4");
            default:
                return false;
        }
    }

    @Override // com.amazon.rabbit.android.business.gating.DuomoDspResequencingGate
    public boolean shouldLumosUseNewCorrelationMetadata() {
        String treatment = this.weblabManager.getTreatment(Weblab.DUOMO_DSP_RESEQUENCING);
        if (Intrinsics.areEqual(treatment, "T1")) {
            return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.DUOMO_DSP_RESEQUENCING);
        }
        return Intrinsics.areEqual(treatment, "T2");
    }
}
