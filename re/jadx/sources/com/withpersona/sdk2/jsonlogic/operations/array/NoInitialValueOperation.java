package com.withpersona.sdk2.jsonlogic.operations.array;

import com.withpersona.sdk2.jsonlogic.LogicEvaluator;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoInitialValueOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface NoInitialValueOperation extends ArrayOperation {
    default Object invokeArrayOperation(Object obj, Object obj2, LogicEvaluator evaluator, Function2<? super ArrayOperationInputData, ? super LogicEvaluator, ? extends Object> arrayOperation) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Intrinsics.checkNotNullParameter(arrayOperation, "arrayOperation");
        return arrayOperation.invoke(createOperationInput(AnyUtilsKt.getAsList(obj), obj2, evaluator), evaluator);
    }
}
