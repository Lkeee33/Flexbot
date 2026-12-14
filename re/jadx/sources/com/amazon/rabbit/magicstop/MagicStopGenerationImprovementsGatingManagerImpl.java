package com.amazon.rabbit.magicstop;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicStopGenerationImprovementsGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/magicstop/MagicStopGenerationImprovementsGatingManagerImpl;", "Lcom/amazon/rabbit/magicstop/MagicStopGenerationImprovementsGatingManager;", "minimumTreatmentValidator", "Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "<init>", "(Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;)V", "shouldBlockMagicStopCreationWithEmptyStops", "", "unblocksPeriodicSyncMagicStops", "alwaysClosesCompletedMagicStop", "clearsRetainedMagicStops", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MagicStopGenerationImprovementsGatingManagerImpl implements MagicStopGenerationImprovementsGatingManager {
    private final WeblabMinimumTreatmentValidator minimumTreatmentValidator;

    @Inject
    public MagicStopGenerationImprovementsGatingManagerImpl(WeblabMinimumTreatmentValidator minimumTreatmentValidator) {
        Intrinsics.checkNotNullParameter(minimumTreatmentValidator, "minimumTreatmentValidator");
        this.minimumTreatmentValidator = minimumTreatmentValidator;
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: alwaysClosesCompletedMagicStop */
    public boolean getAlwaysClosesCompletedMagicStop() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS, "T3");
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: clearsRetainedMagicStops */
    public boolean getClearsRetainedMagicStops() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS, "T4");
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: shouldBlockMagicStopCreationWithEmptyStops */
    public boolean getBlockMagicStopCreationWithEmptyStops() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS, "T1");
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: unblocksPeriodicSyncMagicStops */
    public boolean getUnblocksPeriodicSyncMagicStops() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(UTRGatingWeblabs.RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS, "T2");
    }
}
