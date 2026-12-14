package com.jayway.jsonpath.internal.function.numeric;

import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.internal.function.Parameter;
import com.jayway.jsonpath.internal.function.PathFunction;
import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public abstract class AbstractAggregation implements PathFunction {
    public abstract Double getValue();

    @Override // com.jayway.jsonpath.internal.function.PathFunction
    public final Object invoke(Object obj, EvaluationContextImpl evaluationContextImpl, List list) {
        int i2 = 0;
        if (evaluationContextImpl.configuration.jsonProvider.isArray(obj)) {
            for (Object obj2 : evaluationContextImpl.configuration.jsonProvider.toIterable(obj)) {
                if (obj2 instanceof Number) {
                    i2++;
                    next((Number) obj2);
                }
            }
        }
        if (list != null) {
            Iterator it = Parameter.toList(Number.class, evaluationContextImpl, list).iterator();
            while (it.hasNext()) {
                i2++;
                next((Number) it.next());
            }
        }
        if (i2 != 0) {
            return getValue();
        }
        throw new JsonPathException("Aggregation function attempted to calculate value using empty array");
    }

    public abstract void next(Number number);
}
