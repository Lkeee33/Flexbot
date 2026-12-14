package com.withpersona.sdk2.jsonlogic.array;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/array/Size;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Size implements StandardLogicOperation {
    public static final Size INSTANCE = new Size();

    private Size() {
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            return Integer.valueOf(list.size());
        }
        return null;
    }
}
