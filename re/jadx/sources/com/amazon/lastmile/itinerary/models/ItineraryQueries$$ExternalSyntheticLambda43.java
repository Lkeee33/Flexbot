package com.amazon.lastmile.itinerary.models;

import com.amazon.lastmile.itinerary.models.bundles.StatusReason;
import com.amazon.rabbit.platform.tasks.taskhandlers.ComparisonOperationType;
import com.amazon.rabbit.platform.tasks.taskhandlers.Predicate;
import com.withpersona.sdk2.jsonlogic.operations.logic.equals.Equals;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda43 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda43(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ItineraryQueries.getDependencyStatusReasonMaps$lambda$1((String) obj, (StatusReason) obj2);
            case 1:
                return ComparisonOperationType._init_$lambda$2((Predicate) obj, ((Boolean) obj2).booleanValue());
            default:
                return Boolean.valueOf(Equals.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
    }
}
