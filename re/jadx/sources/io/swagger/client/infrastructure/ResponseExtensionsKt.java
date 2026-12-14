package io.swagger.client.infrastructure;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: compiled from: ResponseExtensions.kt */
/* JADX INFO: loaded from: classes20.dex */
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
