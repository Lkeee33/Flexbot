package com.withpersona.sdk2.jsonlogic.unwrap;

import com.withpersona.sdk2.jsonlogic.LogicEvaluator;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluatingUnwrapper.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface EvaluatingUnwrapper {
    static Object unwrapOperationData(Object obj, Object obj2, LogicEvaluator logicEvaluator) {
        if (!(obj instanceof List)) {
            if (!AnyUtilsKt.isExpression(obj)) {
                return obj;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            return logicEvaluator.evaluateLogic(obj2, (Map) obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(unwrapOperationData(it.next(), obj2, logicEvaluator));
        }
        return arrayList;
    }

    default List<Object> unwrapDataByEvaluation(List<? extends Object> expression, Object obj, LogicEvaluator evaluator) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Object objUnwrapOperationData = unwrapOperationData(CollectionsKt___CollectionsKt.firstOrNull((List) expression), obj, evaluator);
        if (objUnwrapOperationData instanceof List) {
            return (List) objUnwrapOperationData;
        }
        return null;
    }
}
