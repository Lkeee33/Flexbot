package com.amazon.rabbit.android.onroad.gating;

import com.amazon.rabbit.android.business.gating.TimeTurnerGate;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeTurnerGateImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/gating/TimeTurnerGateImpl;", "Lcom/amazon/rabbit/android/business/gating/TimeTurnerGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isTimeTurnerEnabled", "", "()Z", "isLumosGroupingForTimeTurnerEnabled", "isReattemptDialogDisabled", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeTurnerGateImpl implements TimeTurnerGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public TimeTurnerGateImpl(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.android.business.gating.TimeTurnerGate
    public boolean isLumosGroupingForTimeTurnerEnabled() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(Weblab.TIME_TURNER), "T3");
    }

    @Override // com.amazon.rabbit.android.business.gating.TimeTurnerGate
    public boolean isReattemptDialogDisabled() {
        return this.weblabManager.isTreatment(Weblab.TIME_TURNER_DISABLE_REATTEMPT_DIALOG, new String[0]);
    }

    @Override // com.amazon.rabbit.android.business.gating.TimeTurnerGate
    public boolean isTimeTurnerEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.TIME_TURNER);
        int iHashCode = treatment.hashCode();
        if (iHashCode == 67) {
            treatment.equals("C");
            return false;
        }
        switch (iHashCode) {
            case 2653:
                if (treatment.equals("T1")) {
                    return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.TIME_TURNER);
                }
                return false;
            case 2654:
                return treatment.equals("T2");
            case 2655:
                return treatment.equals("T3");
            default:
                return false;
        }
    }
}
