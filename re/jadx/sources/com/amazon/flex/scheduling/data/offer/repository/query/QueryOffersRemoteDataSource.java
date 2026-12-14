package com.amazon.flex.scheduling.data.offer.repository.query;

import com.amazon.flex.scheduling.data.offer.model.OffersMap;
import com.amazon.flex.scheduling.data.repository.RemoteDataSource;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import kotlin.Metadata;

/* JADX INFO: compiled from: QueryOffersRemoteDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/repository/query/QueryOffersRemoteDataSource;", "Lcom/amazon/flex/scheduling/data/repository/RemoteDataSource;", "Lcom/amazon/flex/scheduling/data/offer/repository/query/QueryOffersApiInput;", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Lcom/amazon/flex/scheduling/data/offer/model/OffersMap;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QueryOffersRemoteDataSource extends RemoteDataSource<QueryOffersApiInput, Either<? extends DataFailure, ? extends OffersMap>> {
}
