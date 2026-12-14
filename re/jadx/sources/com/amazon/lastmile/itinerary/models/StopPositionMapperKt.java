package com.amazon.lastmile.itinerary.models;

import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda5;
import com.eze.api.EzeAPIConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopPositionMapper.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0007\u001a\u00020\b*\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0001\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0004H\u0007\"#\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"stopPositionMapper", "Lkotlin/Function2;", "", "", "Lcom/amazon/lastmile/itinerary/models/StopPosition;", "getStopPositionMapper", "()Lkotlin/jvm/functions/Function2;", "invoke", "", "function", EzeAPIConstants.KEY_SUBVENTION_ENTITY, "Lcom/amazon/lastmile/itinerary/models/sql/StopPosition;", "itinerary-data-layer-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StopPositionMapperKt {
    private static final Function2<String, Integer, StopPosition> stopPositionMapper = new SaversKt$$ExternalSyntheticLambda5(2);

    @Deprecated
    public static final com.amazon.lastmile.itinerary.models.sql.StopPosition entity(StopPosition stopPosition) {
        Intrinsics.checkNotNullParameter(stopPosition, "<this>");
        return new com.amazon.lastmile.itinerary.models.sql.StopPosition(stopPosition.getStopId(), stopPosition.getStopSequenceNumber());
    }

    public static final Function2<String, Integer, StopPosition> getStopPositionMapper() {
        return stopPositionMapper;
    }

    public static final void invoke(StopPosition stopPosition, Function2<? super String, ? super Integer, Unit> function) {
        Intrinsics.checkNotNullParameter(stopPosition, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        function.invoke(stopPosition.getStopId(), Integer.valueOf(stopPosition.getStopSequenceNumber()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StopPosition stopPositionMapper$lambda$0(String stopId, int i2) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new StopPosition(stopId, i2);
    }
}
