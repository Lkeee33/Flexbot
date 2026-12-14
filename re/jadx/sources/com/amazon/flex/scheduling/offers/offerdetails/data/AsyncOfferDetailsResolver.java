package com.amazon.flex.scheduling.offers.offerdetails.data;

import com.amazon.flex.scheduling.data.offer.model.Offer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AsyncOfferDetailsResolver.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncOfferDetailsResolver;", "", "resolveAsyncData", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AsyncOfferDetailsResolver {
    Object resolveAsyncData(Offer offer, Continuation<? super AsyncDataResult> continuation);
}
