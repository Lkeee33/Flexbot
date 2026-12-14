package com.amazon.flex.scheduling.offers.requestoffers.data.repository;

import com.amazon.flex.scheduling.offers.requestoffers.data.OfferGroupModel;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RequestOffersRepository.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/data/repository/RequestOffersRepository;", "", "getRequestOffers", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "", "Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "cacheResponse", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRequestOffersFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RequestOffersRepository {
    Object clear(Continuation<? super Unit> continuation);

    Object getRequestOffers(boolean z2, Continuation<? super Either<? extends DataFailure, ? extends List<OfferGroupModel>>> continuation);

    Object getRequestOffersFromCache(Continuation<? super Either<? extends DataFailure, ? extends List<OfferGroupModel>>> continuation);
}
