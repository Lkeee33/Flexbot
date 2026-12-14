package com.jayway.jsonpath.internal.function;

import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public interface PathFunction {
    Object invoke(Object obj, EvaluationContextImpl evaluationContextImpl, List list);
}
