package com.apollographql.apollo3.interceptor;

import com.apollographql.apollo3.api.ApolloRequest;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ApolloInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface ApolloInterceptor {
    Flow intercept(ApolloRequest apolloRequest, DefaultInterceptorChain defaultInterceptorChain);
}
