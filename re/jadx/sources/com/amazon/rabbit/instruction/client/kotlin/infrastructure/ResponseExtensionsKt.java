package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: compiled from: ResponseExtensions.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"isInformational", "", "Lokhttp3/Response;", "(Lokhttp3/Response;)Z", "isRedirect", "isClientError", "isServerError", "RabbitInstructionServiceClient-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ResponseExtensionsKt {
    public static final boolean isClientError(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int i2 = response.code;
        return 400 <= i2 && i2 < 500;
    }

    public static final boolean isInformational(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int i2 = response.code;
        return 100 <= i2 && i2 < 200;
    }

    public static final boolean isRedirect(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int i2 = response.code;
        return 300 <= i2 && i2 < 400;
    }

    public static final boolean isServerError(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int i2 = response.code;
        return 500 <= i2 && i2 < 1000;
    }
}
