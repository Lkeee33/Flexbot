package com.amazon.rabbit.quickcommerce.multiturn;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiTurnOverridesGatingManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/quickcommerce/multiturn/MultiTurnOverridesGatingManagerImpl;", "Lcom/amazon/rabbit/quickcommerce/multiturn/MultiTurnOverridesGatingManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "getRemoteConfigFacade", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "overridesPendingArrivalRequirementsStateReqs", "", "overridesEligibleForPickupStateReqs", "overridesOnTheRoadStateReqs", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MultiTurnOverridesGatingManagerImpl implements MultiTurnOverridesGatingManager {
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public MultiTurnOverridesGatingManagerImpl(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public final RemoteConfigFacade getRemoteConfigFacade() {
        return this.remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.quickcommerce.multiturn.MultiTurnOverridesGatingManager
    public boolean overridesEligibleForPickupStateReqs() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.MULTITURN_WES_OVERRIDE_ELIGIBLE_FOR_PICKUP);
    }

    @Override // com.amazon.rabbit.quickcommerce.multiturn.MultiTurnOverridesGatingManager
    public boolean overridesOnTheRoadStateReqs() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.MULTITURN_WES_OVERRIDE_ON_THE_ROAD);
    }

    @Override // com.amazon.rabbit.quickcommerce.multiturn.MultiTurnOverridesGatingManager
    public boolean overridesPendingArrivalRequirementsStateReqs() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.MULTITURN_WES_OVERRIDE_PENDING_ARRIVAL_REQ);
    }
}
