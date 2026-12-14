package com.withpersona.sdk2.jsonlogic;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import kotlin.Metadata;

/* JADX INFO: compiled from: CurrentTimeMillis.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/CurrentTimeMillis;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CurrentTimeMillis implements StandardLogicOperation {
    public static final CurrentTimeMillis INSTANCE = new CurrentTimeMillis();

    private CurrentTimeMillis() {
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        return Long.valueOf(System.currentTimeMillis());
    }
}
