package com.amazon.rabbit.android.lasthundredyards.shared.gate;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import dagger.Lazy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoadrunnerGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/gate/RoadrunnerGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Ldagger/Lazy;", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Ldagger/Lazy;)V", "isRoadrunnerM2Enabled", "", "isRoadrunnerM3Enabled", "isRoadrunnerM3V2Enabled", "isRoadrunnerM3LegacyEnabled", "isRoadrunnerM3V2LegacyEnabled", "isMasterWeblabEnabled", "isFeatureEnabled", "weblabName", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "featureName", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "isShimMapCrashFixDisabled", "isPODEligibilityFixDisabled", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RoadrunnerGate {
    private final Lazy<RemoteConfigFacade> remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public RoadrunnerGate(WeblabManager weblabManager, Lazy<RemoteConfigFacade> remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    private final boolean isFeatureEnabled(Weblab weblabName, RemoteFeature featureName) {
        String treatment = this.weblabManager.getTreatment(weblabName);
        switch (treatment.hashCode()) {
            case 2653:
                if (treatment.equals("T1")) {
                    return this.remoteConfigFacade.get().isFeatureEnabled(featureName);
                }
                return false;
            case 2654:
                return treatment.equals("T2");
            case 2655:
                if (treatment.equals("T3")) {
                    return this.remoteConfigFacade.get().isFeatureEnabled(featureName);
                }
                return false;
            case 2656:
                return treatment.equals("T4");
            default:
                return false;
        }
    }

    public final boolean isMasterWeblabEnabled() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(Weblab.ROADRUNNER_MASTER), "T1");
    }

    public final boolean isPODEligibilityFixDisabled() {
        return this.weblabManager.isTreatment(Weblab.DISABLE_ROADRUNNER_POD_CHECK_FIX, new String[0]);
    }

    public final boolean isRoadrunnerM2Enabled() {
        return isMasterWeblabEnabled() && isFeatureEnabled(Weblab.ROADRUNNER_MILESTONE_2, RemoteFeature.ROADRUNNER_TR_PILOT);
    }

    public final boolean isRoadrunnerM3Enabled() {
        return isMasterWeblabEnabled() && isFeatureEnabled(Weblab.ROADRUNNER_MILESTONE_3, RemoteFeature.ROADRUNNER_TR_PILOT);
    }

    public final boolean isRoadrunnerM3LegacyEnabled() {
        return isMasterWeblabEnabled() && isFeatureEnabled(Weblab.ROADRUNNER_MILESTONE_3_LEGACY, RemoteFeature.ROADRUNNER_TR_PILOT);
    }

    public final boolean isRoadrunnerM3V2Enabled() {
        if (!isMasterWeblabEnabled()) {
            return false;
        }
        String treatment = this.weblabManager.getTreatment(Weblab.ROADRUNNER_MILESTONE_3);
        if (Intrinsics.areEqual(treatment, "T3")) {
            return this.remoteConfigFacade.get().isFeatureEnabled(RemoteFeature.ROADRUNNER_TR_PILOT);
        }
        return Intrinsics.areEqual(treatment, "T4");
    }

    public final boolean isRoadrunnerM3V2LegacyEnabled() {
        if (!isMasterWeblabEnabled()) {
            return false;
        }
        String treatment = this.weblabManager.getTreatment(Weblab.ROADRUNNER_MILESTONE_3_LEGACY);
        if (Intrinsics.areEqual(treatment, "T3")) {
            return this.remoteConfigFacade.get().isFeatureEnabled(RemoteFeature.ROADRUNNER_TR_PILOT);
        }
        return Intrinsics.areEqual(treatment, "T4");
    }

    public final boolean isShimMapCrashFixDisabled() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(Weblab.DISABLE_SHIM_MAP_CONTAINER_CRASH_FIX), "T1");
    }
}
