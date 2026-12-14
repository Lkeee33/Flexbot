package com.withpersona.sdk2.jsonlogic.operations.logic.equals;

import com.amazon.lastmile.itinerary.models.ItineraryQueries$$ExternalSyntheticLambda43;
import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import kotlin.Metadata;

/* JADX INFO: compiled from: Equals.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/operations/logic/equals/Equals;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/operations/logic/equals/EqualsOperation;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Equals implements StandardLogicOperation, EqualsOperation {
    public static final Equals INSTANCE = new Equals();

    private Equals() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evaluateLogic$lambda$0(int i2, int i3) {
        return i2 == i3;
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        return Boolean.valueOf(super.compare(obj, new ItineraryQueries$$ExternalSyntheticLambda43(2)));
    }
}
