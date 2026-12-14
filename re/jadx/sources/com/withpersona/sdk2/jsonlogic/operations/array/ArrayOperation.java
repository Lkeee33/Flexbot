package com.withpersona.sdk2.jsonlogic.operations.array;

import com.withpersona.sdk2.jsonlogic.LogicEvaluator;
import com.withpersona.sdk2.jsonlogic.unwrap.EvaluatingUnwrapper;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ArrayOperation extends EvaluatingUnwrapper {
    default ArrayOperationInputData createOperationInput(List<? extends Object> expressionValues, Object obj, LogicEvaluator evaluator) {
        Intrinsics.checkNotNullParameter(expressionValues, "expressionValues");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        List<Object> listUnwrapDataByEvaluation = unwrapDataByEvaluation(expressionValues, obj, evaluator);
        java.util.Map<String, ? extends Object> mappingOperationOrNull = ListUtilsKt.getMappingOperationOrNull(expressionValues);
        return new ArrayOperationInputData(listUnwrapDataByEvaluation, mappingOperationOrNull, getOperationDefault(mappingOperationOrNull, expressionValues));
    }

    default Object getOperationDefault(java.util.Map<String, ? extends Object> map, List<? extends Object> expressionValues) {
        Intrinsics.checkNotNullParameter(expressionValues, "expressionValues");
        if (map == null) {
            return ListUtilsKt.secondOrNull(expressionValues);
        }
        return null;
    }
}
