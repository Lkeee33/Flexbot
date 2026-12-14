package com.amazon.flex.scheduling.vegas.data.repository;

import com.amazon.flex.scheduling.data.repository.RepositoryResult;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.flex.scheduling.vegas.data.operation.QueryOperation;
import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: VegasRepository.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\b\b\u0000\u0010\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\bH¦@¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00040\f0\u000b\"\b\b\u0000\u0010\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/repository/VegasRepository;", "", "query", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "R", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "queryOperation", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "(Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/flex/scheduling/data/repository/RepositoryResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VegasRepository {
    <R extends QueryOperation.QueryResult> Object query(QueryOperation<? extends R> queryOperation, Continuation<? super Either<? extends VegasFailure, ? extends R>> continuation);

    <R extends QueryOperation.QueryResult> Flow<RepositoryResult<R, VegasFailure>> queryAsFlow(QueryOperation<? extends R> queryOperation);
}
