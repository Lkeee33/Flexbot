package com.withpersona.sdk2.jsonlogic.operations.array;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/operations/array/Merge;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Merge implements StandardLogicOperation {
    public static final Merge INSTANCE = new Merge();

    private Merge() {
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : asList) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, obj3 instanceof List ? (List) obj3 : CollectionsKt__CollectionsJVMKt.listOf(obj3));
        }
        return arrayList;
    }
}
