package com.apollographql.apollo3.network.http;

import com.apollographql.apollo3.api.http.HttpRequest;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: HttpEngine.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface HttpEngine {
    Object execute(HttpRequest httpRequest, ContinuationImpl continuationImpl);
}
