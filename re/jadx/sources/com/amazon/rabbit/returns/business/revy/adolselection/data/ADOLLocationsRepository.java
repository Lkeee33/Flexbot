package com.amazon.rabbit.returns.business.revy.adolselection.data;

import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionContract;
import com.amazon.rabbit.returns.business.revy.metrics.RevyAdolMetricsHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ADOLLocationsRepository.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationsRepository;", "", "resolveRouteId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RevyAdolMetricsHelper.FIND_RETURN_LOCATIONS_METHOD, "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationsResult;", "contract", "Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;", "(Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RevyAdolMetricsHelper.SELECT_RETURN_LOCATION_METHOD, "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/SelectReturnLocationResult;", "selectedLocationId", "(Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ADOLLocationsRepository {
    Object findReturnLocations(ADOLSelectionContract aDOLSelectionContract, Continuation<? super ADOLLocationsResult> continuation);

    Object resolveRouteId(Continuation<? super String> continuation);

    Object selectReturnLocation(ADOLSelectionContract aDOLSelectionContract, String str, Continuation<? super SelectReturnLocationResult> continuation);
}
