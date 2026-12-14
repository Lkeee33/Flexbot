package com.amplifyframework.core.model.query.predicate;

import java.util.Collections;

/* JADX INFO: loaded from: classes18.dex */
public interface QueryPredicate extends Evaluable<Object> {
    static QueryPredicate not(QueryPredicate queryPredicate) {
        return new QueryPredicateGroup(QueryPredicateGroup.Type.NOT, Collections.singletonList(queryPredicate));
    }

    QueryPredicate and(QueryPredicate queryPredicate);

    QueryPredicate or(QueryPredicate queryPredicate);
}
