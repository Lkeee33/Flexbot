package com.amazon.rabbit.android.thirdpartylockers.business.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerDeliveryReasonCodeGate.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/business/gating/GuidedNonAmazonLockerDeliveryReasonCodeGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isNonAmazonLockerReasonCodeEnabled", "", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GuidedNonAmazonLockerDeliveryReasonCodeGate {
    private final WeblabManager weblabManager;

    @Inject
    public GuidedNonAmazonLockerDeliveryReasonCodeGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean isNonAmazonLockerReasonCodeEnabled() {
        return this.weblabManager.isTreatment(GuidedNonAmazonLockerWeblabs.GUIDED_NON_AMAZON_LOCKER_DELIVERY_REASON_CODE, new String[0]);
    }
}
