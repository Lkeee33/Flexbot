package com.apollographql.apollo3.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apollographql/apollo3/exception/ApolloNetworkException;", "Lcom/apollographql/apollo3/exception/ApolloException;", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ApolloNetworkException extends ApolloException {
    public ApolloNetworkException() {
        this(null, 3);
    }

    public ApolloNetworkException(String str, int i2) {
        super((i2 & 1) != 0 ? null : str, null);
    }
}
