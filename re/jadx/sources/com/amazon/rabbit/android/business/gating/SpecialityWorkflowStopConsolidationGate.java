package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.StopConsolidationWeblabs;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialityWorkflowStopConsolidationGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/SpecialityWorkflowStopConsolidationGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isSpecialityWorkflowStopConsolidationEnabled", "", "()Z", "isOTPStopConsolidationEnabled", "isAVDStopConsolidationEnabled", "isGarageStopConsolidationEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpecialityWorkflowStopConsolidationGate {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    @Inject
    public SpecialityWorkflowStopConsolidationGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean isAVDStopConsolidationEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.SPECIALITY_WORKFLOW_STOP_CONSOLIDATION);
        return Intrinsics.areEqual(treatment, "T2") || Intrinsics.areEqual(treatment, "T3");
    }

    public final boolean isGarageStopConsolidationEnabled() {
        return this.weblabManager.isTreatment(StopConsolidationWeblabs.GARAGE_STOP_CONSOLIDATION, "T1");
    }

    public final boolean isOTPStopConsolidationEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.SPECIALITY_WORKFLOW_STOP_CONSOLIDATION);
        return Intrinsics.areEqual(treatment, "T1") || Intrinsics.areEqual(treatment, "T3");
    }

    public final boolean isSpecialityWorkflowStopConsolidationEnabled() {
        return !Intrinsics.areEqual(this.weblabManager.getTreatment(Weblab.SPECIALITY_WORKFLOW_STOP_CONSOLIDATION), "C");
    }
}
