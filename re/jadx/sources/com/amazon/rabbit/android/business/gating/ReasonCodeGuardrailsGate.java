package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeGuardrailsGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/ReasonCodeGuardrailsGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isRadioButtonPackageListEnabled", "", "()Z", "isReasonCodeThresholdEnabled", "isFulfillmentEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReasonCodeGuardrailsGate {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public ReasonCodeGuardrailsGate(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public final boolean isFulfillmentEnabled() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.REASON_CODE_THRESHOLD_FULFILLMENT);
    }

    public final boolean isRadioButtonPackageListEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.REASON_CODE_THRESHOLD);
        switch (treatment.hashCode()) {
            case 2653:
                if (!treatment.equals("T1")) {
                    return false;
                }
                break;
            case 2654:
                return treatment.equals("T2");
            case 2655:
                if (!treatment.equals("T3")) {
                    return false;
                }
                break;
            case 2656:
                return treatment.equals("T4");
            default:
                return false;
        }
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.REASON_CODE_THRESHOLD_PILOT);
    }

    public final boolean isReasonCodeThresholdEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.REASON_CODE_THRESHOLD);
        if (Intrinsics.areEqual(treatment, "T1")) {
            return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.REASON_CODE_THRESHOLD_PILOT);
        }
        return Intrinsics.areEqual(treatment, "T2");
    }
}
