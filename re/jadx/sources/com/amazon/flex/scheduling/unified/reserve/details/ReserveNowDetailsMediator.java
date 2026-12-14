package com.amazon.flex.scheduling.unified.reserve.details;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.flex.scheduling.unified.details.CardDetailsVegasMediator;
import com.amazon.flex.scheduling.vegas.data.operation.ReserveNowDetailsQueryOperation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ReserveNowDetailsMediator.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/reserve/details/ReserveNowDetailsMediator;", "Lcom/amazon/flex/scheduling/unified/details/CardDetailsVegasMediator;", "Lcom/amazon/flex/scheduling/vegas/data/operation/ReserveNowDetailsQueryOperation$ReserveNowDetails;", "accept", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decline", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReserveNowDetailsMediator extends CardDetailsVegasMediator<ReserveNowDetailsQueryOperation.ReserveNowDetails> {
    Object accept(String str, Continuation<? super Either<? extends DataFailure, Boolean>> continuation);

    Object decline(String str, Continuation<? super Either<? extends DataFailure, Boolean>> continuation);
}
