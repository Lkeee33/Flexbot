package com.jayway.jsonpath.internal.function.text;

import com.jayway.jsonpath.internal.function.Parameter;
import com.jayway.jsonpath.internal.function.PathFunction;
import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class Concatenate implements PathFunction {
    @Override // com.jayway.jsonpath.internal.function.PathFunction
    public final Object invoke(Object obj, EvaluationContextImpl evaluationContextImpl, List list) {
        StringBuilder sb = new StringBuilder();
        if (evaluationContextImpl.configuration.jsonProvider.isArray(obj)) {
            for (Object obj2 : evaluationContextImpl.configuration.jsonProvider.toIterable(obj)) {
                if (obj2 instanceof String) {
                    sb.append(obj2.toString());
                }
            }
        }
        if (list != null) {
            Iterator it = Parameter.toList(String.class, evaluationContextImpl, list).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
        }
        return sb.toString();
    }
}
