package com.amazon.flex.scheduling.data.offer.repository.query;

import com.amazon.flex.scheduling.data.offer.model.GroupedBy;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.data.repository.LocalDataSource;
import com.amazon.flex.scheduling.data.repository.RepositoryResult;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: QueryOffersCachedDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/repository/query/QueryOffersCachedDataSource;", "Lcom/amazon/flex/scheduling/data/repository/LocalDataSource;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", "Lcom/amazon/flex/scheduling/data/repository/RepositoryResult;", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QueryOffersCachedDataSource extends LocalDataSource<GroupedBy, RepositoryResult<? extends List<? extends Offer>, ? extends DataFailure>> {
}
