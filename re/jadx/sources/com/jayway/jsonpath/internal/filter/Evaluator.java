package com.jayway.jsonpath.internal.filter;

import com.jayway.jsonpath.internal.path.PredicateContextImpl;

/* JADX INFO: loaded from: classes16.dex */
public interface Evaluator {
    boolean evaluate(ValueNode valueNode, ValueNode valueNode2, PredicateContextImpl predicateContextImpl);
}
