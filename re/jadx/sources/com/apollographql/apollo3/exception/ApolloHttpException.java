package com.apollographql.apollo3.exception;

import com.apollographql.apollo3.api.http.HttpHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class ApolloHttpException extends ApolloException {
    public final BufferedSource body;
    public final List<HttpHeader> headers;
    public final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApolloHttpException(int i2, List headers, BufferedSource bufferedSource, String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i2;
        this.headers = headers;
        this.body = bufferedSource;
    }
}
