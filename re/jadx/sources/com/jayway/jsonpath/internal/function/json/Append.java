package com.jayway.jsonpath.internal.function.json;

import com.jayway.jsonpath.internal.function.Parameter;
import com.jayway.jsonpath.internal.function.PathFunction;
import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import com.jayway.jsonpath.spi.json.JsonProvider;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class Append implements PathFunction {
    @Override // com.jayway.jsonpath.internal.function.PathFunction
    public final Object invoke(Object obj, EvaluationContextImpl evaluationContextImpl, List list) {
        JsonProvider jsonProvider = evaluationContextImpl.configuration.jsonProvider;
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Parameter parameter = (Parameter) it.next();
                if (jsonProvider.isArray(obj)) {
                    jsonProvider.setArrayIndex(obj, jsonProvider.length(obj), parameter.lateBinding.get());
                }
            }
        }
        return obj;
    }
}
