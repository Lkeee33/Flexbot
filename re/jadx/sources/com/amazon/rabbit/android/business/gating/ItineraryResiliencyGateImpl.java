package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.itinerary.weblab.ItineraryWeblabs;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryResiliencyGateImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/ItineraryResiliencyGateImpl;", "Lcom/amazon/rabbit/android/business/gating/ItineraryResiliencyGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isItineraryResiliencyEnabled", "", "()Z", "isRefreshItineraryChangesEnabled", "isRecordItineraryChangesEnabled", "isDataSafeHandlingEnabled", "isValidationErrorHandlingEnabled", "isLhyFallbackEnabled", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryResiliencyGateImpl implements ItineraryResiliencyGate {
    private final WeblabManager weblabManager;

    @Inject
    public ItineraryResiliencyGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isDataSafeHandlingEnabled() {
        return this.weblabManager.isTreatment(ItineraryWeblabs.ITINERARY_RESILIENCY_DATA_SAFE_HANDLING, "T1");
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isItineraryResiliencyEnabled() {
        return this.weblabManager.isTreatment(Weblab.ITINERARY_RESILIENCY, "T1");
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isLhyFallbackEnabled() {
        return this.weblabManager.isTreatment(ItineraryWeblabs.ITINERARY_RESILIENCY_LHY_FALLBACK, "T1");
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isRecordItineraryChangesEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.ITINERARY_RESILIENCY);
        return Intrinsics.areEqual(treatment, "T1") || Intrinsics.areEqual(treatment, "T3");
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isRefreshItineraryChangesEnabled() {
        String treatment = this.weblabManager.getTreatment(Weblab.ITINERARY_RESILIENCY);
        return Intrinsics.areEqual(treatment, "T1") || Intrinsics.areEqual(treatment, "T2");
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryResiliencyGate
    public boolean isValidationErrorHandlingEnabled() {
        return this.weblabManager.isTreatment(ItineraryWeblabs.ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING, "T1");
    }
}
