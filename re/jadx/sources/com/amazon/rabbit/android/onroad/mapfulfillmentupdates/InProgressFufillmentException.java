package com.amazon.rabbit.android.onroad.mapfulfillmentupdates;

import kotlin.Metadata;

/* JADX INFO: compiled from: MapFulfillmentUpdatesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/onroad/mapfulfillmentupdates/InProgressFufillmentException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InProgressFufillmentException extends Exception {
    public InProgressFufillmentException() {
        super("Cannot create fulfillment updates because one or more fulfillments are in progress");
    }
}
