package com.withpersona.sdk2.jsonlogic.operations.data;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import com.withpersona.sdk2.jsonlogic.operations.data.unwrap.ValueFetchingUnwrapStrategy;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.StringUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Var.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/operations/data/Var;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/operations/data/unwrap/ValueFetchingUnwrapStrategy;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Var implements StandardLogicOperation, ValueFetchingUnwrapStrategy {
    public static final Var INSTANCE = new Var();

    private Var() {
    }

    public static Object getRecursive(List list, List list2) {
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (str == null) {
            return null;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list2, StringUtilsKt.getIntOrZero(str));
        if (!(orNull instanceof List)) {
            return CollectionsKt___CollectionsKt.getOrNull(list2, StringUtilsKt.getIntOrZero(str));
        }
        INSTANCE.getClass();
        return getRecursive(list.subList(1, list.size()), (List) orNull);
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        List<String> listUnwrapDataKeys = super.unwrapDataKeys(AnyUtilsKt.getAsList(obj));
        if (listUnwrapDataKeys == null) {
            return null;
        }
        if (!listUnwrapDataKeys.isEmpty()) {
            if (obj2 instanceof List) {
                obj2 = listUnwrapDataKeys.size() == 1 ? ((List) obj2).get(StringUtilsKt.getIntOrZero((String) CollectionsKt___CollectionsKt.first((List) listUnwrapDataKeys))) : getRecursive(listUnwrapDataKeys, (List) obj2);
            } else if (obj2 instanceof Map) {
                obj2 = ((Map) obj2).get(CollectionsKt___CollectionsKt.first((List) listUnwrapDataKeys));
                for (String str : CollectionsKt___CollectionsKt.drop(listUnwrapDataKeys, 1)) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    obj2 = map != null ? map.get(str) : null;
                }
            }
        }
        if ((Intrinsics.areEqual(obj2, obj) || obj2 == null) && (obj instanceof List)) {
            List list = (List) obj;
            if (list.size() > 1) {
                return ListUtilsKt.secondOrNull(list);
            }
        }
        return obj2;
    }
}
