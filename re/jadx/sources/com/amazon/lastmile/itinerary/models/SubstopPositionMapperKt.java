package com.amazon.lastmile.itinerary.models;

import com.eze.api.EzeAPIConstants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopPositionMapper.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0007\u001a\u00020\b*\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0001\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0004H\u0007\")\u0010\u0000\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"substopPositionMapper", "Lkotlin/Function2;", "", "", "Lcom/amazon/lastmile/itinerary/models/SubstopPosition;", "getSubstopPositionMapper", "()Lkotlin/jvm/functions/Function2;", "invoke", "", "function", EzeAPIConstants.KEY_SUBVENTION_ENTITY, "Lcom/amazon/lastmile/itinerary/models/sql/SubstopPosition;", "itinerary-data-layer-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubstopPositionMapperKt {
    private static final Function2<String, List<String>, SubstopPosition> substopPositionMapper = new SubstopPositionMapperKt$$ExternalSyntheticLambda0();

    @Deprecated
    public static final com.amazon.lastmile.itinerary.models.sql.SubstopPosition entity(SubstopPosition substopPosition) {
        Intrinsics.checkNotNullParameter(substopPosition, "<this>");
        return new com.amazon.lastmile.itinerary.models.sql.SubstopPosition(substopPosition.getStopId(), substopPosition.getSubstops());
    }

    public static final Function2<String, List<String>, SubstopPosition> getSubstopPositionMapper() {
        return substopPositionMapper;
    }

    public static final void invoke(SubstopPosition substopPosition, Function2<? super String, ? super List<String>, Unit> function) {
        Intrinsics.checkNotNullParameter(substopPosition, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        function.invoke(substopPosition.getStopId(), substopPosition.getSubstops());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubstopPosition substopPositionMapper$lambda$0(String stopId, List substops) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substops, "substops");
        return new SubstopPosition(stopId, substops);
    }
}
