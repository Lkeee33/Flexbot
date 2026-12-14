package io.swagger.client.infrastructure;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class ApiInfrastructureResponse<T> {
    public final ResponseType responseType;

    public ApiInfrastructureResponse(ResponseType responseType) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.responseType = responseType;
    }
}
