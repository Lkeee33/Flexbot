package com.amazon.rabbit.android.accesspoints.business.counters;

import com.amazon.lastmile.itinerary.models.FulfillmentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CounterPickupFulfillmentDataHandler.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/counters/CounterPickupFulfillmentDataHandler;", "Lcom/amazon/rabbit/android/accesspoints/business/counters/CounterReturnFulfillmentDataHandler;", "<init>", "()V", "getFulfillmentType", "Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentType;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CounterPickupFulfillmentDataHandler extends CounterReturnFulfillmentDataHandler {
    @Override // com.amazon.rabbit.android.accesspoints.business.counters.CounterReturnFulfillmentDataHandler, com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentTypeDataHandler
    public FulfillmentType getFulfillmentType() {
        return FulfillmentType.COUNTER_PICKUP;
    }
}
