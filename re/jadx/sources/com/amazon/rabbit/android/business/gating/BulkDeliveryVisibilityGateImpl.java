package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.business.gating.weblab.ItineraryCommonWeblabs;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulkDeliveryVisibilityGateImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/BulkDeliveryVisibilityGateImpl;", "Lcom/amazon/rabbit/android/business/gating/BulkDeliveryVisibilityGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isBulkDeliveryVisibilityEnabled", "", "isWorkRemainingBreakdownEnabled", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulkDeliveryVisibilityGateImpl implements BulkDeliveryVisibilityGate {
    private final WeblabManager weblabManager;

    @Inject
    public BulkDeliveryVisibilityGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    private final String treatment() {
        return this.weblabManager.getTreatment(ItineraryCommonWeblabs.RABBIT_BULK_DELIVERY_VISIBILITY);
    }

    @Override // com.amazon.rabbit.android.business.gating.BulkDeliveryVisibilityGate
    public boolean isBulkDeliveryVisibilityEnabled() {
        String strTreatment = treatment();
        return Intrinsics.areEqual(strTreatment, "T1") || Intrinsics.areEqual(strTreatment, "T2");
    }

    @Override // com.amazon.rabbit.android.business.gating.BulkDeliveryVisibilityGate
    public boolean isWorkRemainingBreakdownEnabled() {
        return Intrinsics.areEqual(treatment(), "T2");
    }
}
