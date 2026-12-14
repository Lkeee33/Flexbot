package io.swagger.client.infrastructure;

import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ServerError<T> extends ApiInfrastructureResponse<T> {
    public final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerError(String str, int i2, TreeMap headers) {
        super(ResponseType.ServerError);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.statusCode = i2;
    }
}
