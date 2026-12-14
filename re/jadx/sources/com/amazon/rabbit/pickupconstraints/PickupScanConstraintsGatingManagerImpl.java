package com.amazon.rabbit.pickupconstraints;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupScanConstraintsGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/pickupconstraints/PickupScanConstraintsGatingManagerImpl;", "Lcom/amazon/rabbit/pickupconstraints/PickupScanConstraintsGatingManager;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isPickupScanConstraintsEnabled", "", "useOptimizedCacheRefresh", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PickupScanConstraintsGatingManagerImpl implements PickupScanConstraintsGatingManager {
    private final WeblabManager weblabManager;

    @Inject
    public PickupScanConstraintsGatingManagerImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.pickupconstraints.PickupScanConstraintsGatingManager
    public boolean isPickupScanConstraintsEnabled() {
        return this.weblabManager.isTreatment(Weblab.RABBIT_AOS_PICKUP_SCAN_CONSTRAINT_ENRICHMENT, new String[0]);
    }

    @Override // com.amazon.rabbit.pickupconstraints.PickupScanConstraintsGatingManager
    public boolean useOptimizedCacheRefresh() {
        return this.weblabManager.isTreatment(Weblab.RABBIT_AOS_PICKUP_SCAN_CONSTRAINT_ENRICHMENT, "T2");
    }
}
