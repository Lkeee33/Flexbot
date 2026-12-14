package com.amazon.rabbit.lse;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LSEModeGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/lse/LSEModeGatingManagerImpl;", "Lcom/amazon/rabbit/lse/LSEModeGatingManager;", "minimumTreatmentValidator", "Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "<init>", "(Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;)V", "isLSEModeEnabled", "", "isLSECheckInWithoutScheduleEnabled", "isPeriodicLSERefreshEnabled", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LSEModeGatingManagerImpl implements LSEModeGatingManager {
    private final WeblabMinimumTreatmentValidator minimumTreatmentValidator;

    @Inject
    public LSEModeGatingManagerImpl(WeblabMinimumTreatmentValidator minimumTreatmentValidator) {
        Intrinsics.checkNotNullParameter(minimumTreatmentValidator, "minimumTreatmentValidator");
        this.minimumTreatmentValidator = minimumTreatmentValidator;
    }

    @Override // com.amazon.rabbit.lse.LSEModeGatingManager
    public boolean isLSECheckInWithoutScheduleEnabled() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_ANDROID_LSE_MODE, "T2");
    }

    @Override // com.amazon.rabbit.lse.LSEModeGatingManager
    public boolean isLSEModeEnabled() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_ANDROID_LSE_MODE, "T1");
    }

    @Override // com.amazon.rabbit.lse.LSEModeGatingManager
    public boolean isPeriodicLSERefreshEnabled() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_ANDROID_LSE_MODE, "T3");
    }
}
