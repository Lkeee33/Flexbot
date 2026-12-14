package com.apollographql.apollo3.network.http;

import com.apollographql.apollo3.api.http.HttpRequest;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: HttpInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface HttpInterceptor {

    /* JADX INFO: compiled from: HttpInterceptor.kt */
    public static final class DefaultImpls {
        public static void dispose(HttpInterceptor httpInterceptor) {
        }
    }

    void dispose();

    Object intercept(HttpRequest httpRequest, DefaultHttpInterceptorChain defaultHttpInterceptorChain, ContinuationImpl continuationImpl);
}
