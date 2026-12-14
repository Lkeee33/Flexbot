package com.amazon.flex.scheduling.offers.offerdetails.data.datasource;

import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeliveryAreaMapRemoteDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/datasource/DeliveryAreaMapRemoteDataSource;", "", "fetch", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", Extras.INSTANT_OFFER_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeliveryAreaMapRemoteDataSource {
    Object fetch(String str, Continuation<? super Either<? extends DataFailure, SchedulingMapCoverage>> continuation);
}
