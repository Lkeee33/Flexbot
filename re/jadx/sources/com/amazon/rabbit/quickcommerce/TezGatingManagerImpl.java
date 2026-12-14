package com.amazon.rabbit.quickcommerce;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TezGatingManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/quickcommerce/TezGatingManagerImpl;", "Lcom/amazon/rabbit/quickcommerce/TezGatingManager;", "minimumTreatmentValidator", "Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "<init>", "(Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;)V", "tezEnhancementsWeblab", "Lcom/amazon/rabbit/weblab/UTRGatingWeblabs;", "otrEnforcementWeblab", "qcEstimatedDeliveryVisibility", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "isTezEnabled", "", "capsSchedulesForDA", "enablesRedirectToHomescreen", "enforcesOTRUpdatesUponPickupComplete", "displayElevatedVisibilityChanges", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TezGatingManagerImpl implements TezGatingManager {
    private final WeblabMinimumTreatmentValidator minimumTreatmentValidator;
    private final UTRGatingWeblabs otrEnforcementWeblab;
    private final Weblab qcEstimatedDeliveryVisibility;
    private final UTRGatingWeblabs tezEnhancementsWeblab;

    @Inject
    public TezGatingManagerImpl(WeblabMinimumTreatmentValidator minimumTreatmentValidator) {
        Intrinsics.checkNotNullParameter(minimumTreatmentValidator, "minimumTreatmentValidator");
        this.minimumTreatmentValidator = minimumTreatmentValidator;
        this.tezEnhancementsWeblab = UTRGatingWeblabs.RABBIT_AOS_TEZ_ENHANCEMENTS;
        this.otrEnforcementWeblab = UTRGatingWeblabs.RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE;
        this.qcEstimatedDeliveryVisibility = Weblab.QC_ESTIMATED_DELIVERY_VISIBILITY;
    }

    @Override // com.amazon.rabbit.quickcommerce.TezGatingManager
    public boolean capsSchedulesForDA() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.tezEnhancementsWeblab, "T3");
    }

    @Override // com.amazon.rabbit.quickcommerce.TezGatingManager
    public boolean displayElevatedVisibilityChanges() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.qcEstimatedDeliveryVisibility, "T1");
    }

    @Override // com.amazon.rabbit.quickcommerce.TezGatingManager
    public boolean enablesRedirectToHomescreen() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.tezEnhancementsWeblab, "T4");
    }

    @Override // com.amazon.rabbit.quickcommerce.TezGatingManager
    public boolean enforcesOTRUpdatesUponPickupComplete() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.otrEnforcementWeblab, "T1");
    }

    @Override // com.amazon.rabbit.quickcommerce.TezGatingManager
    public boolean isTezEnabled() {
        return true;
    }
}
