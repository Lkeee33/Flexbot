package com.withpersona.sdk2.jsonlogic.evaluation;

import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.jsonlogic.JsonLogicException;
import com.withpersona.sdk2.jsonlogic.LogicEvaluator;
import com.withpersona.sdk2.jsonlogic.operation.FunctionalLogicOperation;
import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonLogicEvaluator.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CommonLogicEvaluator implements LogicEvaluator {
    public final LogicOperations operations;

    public CommonLogicEvaluator(LogicOperations operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.operations = operations;
    }

    @Override // com.withpersona.sdk2.jsonlogic.LogicEvaluator
    public final Object evaluateLogic(Object obj, Map expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        return executeExpression(expression, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    public final Object executeExpression(Object obj, Object obj2) throws JsonLogicException {
        Object objExecuteExpression;
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(executeExpression(it.next(), obj2));
            }
            return arrayList;
        }
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map = (Map) obj;
        if (map.isEmpty()) {
            return obj2;
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(map.keySet());
        Object obj3 = map.get(objFirstOrNull);
        LogicOperations logicOperations = this.operations;
        Map<String, FunctionalLogicOperation> map2 = logicOperations.functionalOperations;
        if (CollectionsKt___CollectionsKt.contains(map2.keySet(), objFirstOrNull)) {
            FunctionalLogicOperation functionalLogicOperation = map2.get(objFirstOrNull);
            if (functionalLogicOperation != null) {
                return functionalLogicOperation.evaluateLogic(obj3, obj2, this);
            }
            return null;
        }
        StandardLogicOperation standardLogicOperation = logicOperations.standardOperations.get(objFirstOrNull);
        if (standardLogicOperation == null) {
            throw new JsonLogicException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(objFirstOrNull, "Operation ", " not found."));
        }
        if (obj3 instanceof List) {
            Iterable iterable2 = (Iterable) obj3;
            objExecuteExpression = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
            Iterator it2 = iterable2.iterator();
            while (it2.hasNext()) {
                objExecuteExpression.add(executeExpression(it2.next(), obj2));
            }
        } else {
            objExecuteExpression = obj3 instanceof Map ? executeExpression(obj3, obj2) : executeExpression(obj3, obj2);
        }
        return standardLogicOperation.mo21380evaluateLogic(objExecuteExpression, obj2);
    }
}
