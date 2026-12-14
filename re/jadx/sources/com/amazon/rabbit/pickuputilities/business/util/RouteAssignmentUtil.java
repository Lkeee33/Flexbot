package com.amazon.rabbit.pickuputilities.business.util;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RouteAssignmentUtil.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\t\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickuputilities/business/util/RouteAssignmentUtil;", "", "getAutoAssignPickupStop", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "routeHasDepartureSetDetails", "", "getDepartureDetails", "Lkotlin/Function2;", "", "RabbitPickupUtilities-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentUtil {
    void getAutoAssignPickupStop(Function1<? super Stop, Unit> callback);

    void getDepartureDetails(Function2<? super String, ? super String, Unit> callback);

    void routeHasDepartureSetDetails(Function1<? super Boolean, Unit> callback);
}
