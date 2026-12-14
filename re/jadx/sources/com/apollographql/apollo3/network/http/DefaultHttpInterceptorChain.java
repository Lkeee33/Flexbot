package com.apollographql.apollo3.network.http;

import com.apollographql.apollo3.api.http.HttpRequest;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class DefaultHttpInterceptorChain {
    public final int index;
    public final List<HttpInterceptor> interceptors;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultHttpInterceptorChain(List<? extends HttpInterceptor> interceptors, int i2) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
        this.index = i2;
    }

    public final Object proceed(HttpRequest httpRequest, ContinuationImpl continuationImpl) {
        List<HttpInterceptor> list = this.interceptors;
        int size = list.size();
        int i2 = this.index;
        if (i2 < size) {
            return list.get(i2).intercept(httpRequest, new DefaultHttpInterceptorChain(list, i2 + 1), continuationImpl);
        }
        throw new IllegalStateException("Check failed.");
    }
}
