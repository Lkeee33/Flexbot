package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.EventObserver;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface DeliveryClient extends EventObserver {
    void attemptDelivery();

    void enqueueEventForDelivery(InternalEvent internalEvent);
}
