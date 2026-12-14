package com.amazon.flex.scheduling.offers.reserveoffers.data.repository.datasource;

import com.amazon.flex.scheduling.data.offer.ReserveNowModel;
import com.amazon.flex.scheduling.data.repository.RemoteDataSource;
import com.amazon.flex.scheduling.data.servicearea.ServiceAreaProvider;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReserveNowDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/data/repository/datasource/ReserveNowDataSource;", "Lcom/amazon/flex/scheduling/data/repository/RemoteDataSource;", "Lcom/amazon/flex/scheduling/data/servicearea/ServiceAreaProvider;", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Lcom/amazon/flex/scheduling/data/offer/ReserveNowModel;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReserveNowDataSource extends RemoteDataSource<ServiceAreaProvider, Either<? extends DataFailure, ? extends ReserveNowModel>> {
}
