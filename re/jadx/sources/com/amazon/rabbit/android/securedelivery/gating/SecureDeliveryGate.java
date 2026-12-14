package com.amazon.rabbit.android.securedelivery.gating;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.securedelivery.weblab.SecureDeliveryWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryGate.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/gating/SecureDeliveryGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isPackagePlacementUxEnabled", "", "isOptimizedGarageClosureWorkflowEnabled", "isRevampedGarageDeliveryFlowEnabled", "isPickedUpFromCustomerEnabled", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureDeliveryGate {
    private final WeblabManager weblabManager;

    @Inject
    public SecureDeliveryGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean isOptimizedGarageClosureWorkflowEnabled() {
        return this.weblabManager.isTreatment(Weblab.SECURE_DELIVERY_OPTIMIZED_GARAGE_CLOSURE_WORKFLOW, "T1");
    }

    public final boolean isPackagePlacementUxEnabled() {
        return this.weblabManager.isTreatment(Weblab.SECURE_DELIVERY_PACKAGE_PLACEMENT_UX_REVAMP, "T1");
    }

    public final boolean isPickedUpFromCustomerEnabled() {
        return this.weblabManager.isTreatment(SecureDeliveryWeblabs.SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER, "T1");
    }

    public final boolean isRevampedGarageDeliveryFlowEnabled() {
        return this.weblabManager.isTreatment(SecureDeliveryWeblabs.REVAMPED_GARAGE_DELIVERY_FLOW, "T1");
    }
}
