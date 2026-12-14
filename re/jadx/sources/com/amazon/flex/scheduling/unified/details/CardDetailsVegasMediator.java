package com.amazon.flex.scheduling.unified.details;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.flex.scheduling.data.repository.RepositoryResult;
import com.amazon.flex.scheduling.vegas.data.operation.QueryOperation;
import com.amazon.flex.scheduling.vegas.data.operation.QueryOperation.QueryResult;
import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: CardDetailsVegasMediator.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J(\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/CardDetailsVegasMediator;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "", "getCardDetails", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/flex/scheduling/data/repository/RepositoryResult;", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CardDetailsVegasMediator<T extends QueryOperation.QueryResult> {
    Object getCardDetails(String str, Continuation<? super Flow<? extends RepositoryResult<? extends T, ? extends VegasFailure>>> continuation);
}
