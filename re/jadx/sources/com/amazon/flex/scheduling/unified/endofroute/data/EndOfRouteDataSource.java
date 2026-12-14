package com.amazon.flex.scheduling.unified.endofroute.data;

import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.flex.scheduling.vegas.data.operation.EndOfRouteQueryOperation;
import com.amazon.flex.scheduling.vegas.data.source.FlexQueryDataSource;
import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EndOfRouteDataSource.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001J\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/data/EndOfRouteDataSource;", "Lcom/amazon/flex/scheduling/vegas/data/source/FlexQueryDataSource;", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation$EndOfRouteResult;", "query", "Lcom/amazon/flex/scheduling/shared/models/Either;", "(Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndOfRouteDataSource extends FlexQueryDataSource<VegasFailure, EndOfRouteQueryOperation, EndOfRouteQueryOperation.EndOfRouteResult> {
    Object query(EndOfRouteQueryOperation endOfRouteQueryOperation, Continuation<? super Either<? extends VegasFailure, EndOfRouteQueryOperation.EndOfRouteResult>> continuation);
}
