package io.swagger.client.infrastructure;

import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Success<T> extends ApiInfrastructureResponse<T> {
    public final T data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Success(Object obj, TreeMap headers) {
        super(ResponseType.Success);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.data = obj;
    }
}
