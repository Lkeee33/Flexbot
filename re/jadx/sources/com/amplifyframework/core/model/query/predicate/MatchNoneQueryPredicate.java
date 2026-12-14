package com.amplifyframework.core.model.query.predicate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
final class MatchNoneQueryPredicate implements QueryPredicate {
    private MatchNoneQueryPredicate() {
    }

    @NonNull
    public static MatchNoneQueryPredicate instance() {
        return new MatchNoneQueryPredicate();
    }

    @Override // com.amplifyframework.core.model.query.predicate.QueryPredicate
    public QueryPredicate and(QueryPredicate queryPredicate) {
        return this;
    }

    public boolean equals(@Nullable Object obj) {
        return obj instanceof MatchNoneQueryPredicate;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(@Nullable Object obj) {
        return false;
    }

    public int hashCode() {
        return MatchNoneQueryPredicate.class.hashCode();
    }

    @Override // com.amplifyframework.core.model.query.predicate.QueryPredicate
    public QueryPredicate or(QueryPredicate queryPredicate) {
        return queryPredicate;
    }

    @NonNull
    public String toString() {
        return "MatchNoneQueryPredicate";
    }
}
