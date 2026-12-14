package com.jayway.jsonpath.internal.function.json;

import com.jayway.jsonpath.internal.function.PathFunction;
import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class KeySetFunction implements PathFunction {
    @Override // com.jayway.jsonpath.internal.function.PathFunction
    public final Object invoke(Object obj, EvaluationContextImpl evaluationContextImpl, List list) {
        if (evaluationContextImpl.configuration.jsonProvider.isMap(obj)) {
            return evaluationContextImpl.configuration.jsonProvider.getPropertyKeys(obj);
        }
        return null;
    }
}
