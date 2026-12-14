package com.amazon.flex.scheduling.vegas.data.source;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.flex.scheduling.vegas.data.operation.QueryOperation;
import com.amazon.flex.scheduling.vegas.data.operation.QueryOperation.QueryResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FlexQueryDataSource.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00040\u0003*\b\b\u0002\u0010\u0004*\u00020\u00052\u00020\u0006J\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/source/FlexQueryDataSource;", "Error", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "R", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "", "query", "Lcom/amazon/flex/scheduling/shared/models/Either;", "(Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FlexQueryDataSource<Error, T extends QueryOperation<? extends R>, R extends QueryOperation.QueryResult> {
    Object query(T t2, Continuation<? super Either<? extends Error, ? extends R>> continuation);
}
