package com.apollographql.apollo3.interceptor;

import com.apollographql.apollo3.api.ApolloRequest;
import com.apollographql.apollo3.api.ApolloResponse;
import com.apollographql.apollo3.api.Operation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ApolloInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class DefaultInterceptorChain {
    public final int index;
    public final List<ApolloInterceptor> interceptors;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultInterceptorChain(List<? extends ApolloInterceptor> interceptors, int i2) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
        this.index = i2;
    }

    public final <D extends Operation.Data> Flow<ApolloResponse<D>> proceed(ApolloRequest<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        List<ApolloInterceptor> list = this.interceptors;
        int size = list.size();
        int i2 = this.index;
        if (i2 < size) {
            return list.get(i2).intercept(request, new DefaultInterceptorChain(list, i2 + 1));
        }
        throw new IllegalStateException("Check failed.");
    }
}
