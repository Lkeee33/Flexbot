package com.amazon.rabbit.android.itinerary.data.itinerary.gating;

import com.amazon.rabbit.android.business.gating.ItineraryOOMFixGate;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryOOMFixGateImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/data/itinerary/gating/ItineraryOOMFixGateImpl;", "Lcom/amazon/rabbit/android/business/gating/ItineraryOOMFixGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "itineraryRowOOMFixDisabled", "", "getItineraryRowOOMFixDisabled", "()Z", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryOOMFixGateImpl implements ItineraryOOMFixGate {
    private final WeblabManager weblabManager;

    @Inject
    public ItineraryOOMFixGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.business.gating.ItineraryOOMFixGate
    public boolean getItineraryRowOOMFixDisabled() {
        return this.weblabManager.isTreatment(Weblab.ITINERARY_STOP_ROW_OOM_FIX_DISABLE, new String[0]);
    }
}
