package com.amazon.flex.scheduling.data.instantoffers.repository.datasource;

import com.amazon.flex.scheduling.data.instantoffers.model.RealTimeAvailabilityStatus;
import com.amazon.flex.scheduling.data.repository.RemoteOperation;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import kotlin.Metadata;

/* JADX INFO: compiled from: SetRealTimeAvailabilityDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/repository/datasource/SetRealTimeAvailabilityDataSource;", "Lcom/amazon/flex/scheduling/data/repository/RemoteOperation;", "", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Lcom/amazon/flex/scheduling/data/instantoffers/model/RealTimeAvailabilityStatus;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SetRealTimeAvailabilityDataSource extends RemoteOperation<Boolean, Either<? extends DataFailure, ? extends RealTimeAvailabilityStatus>> {
}
