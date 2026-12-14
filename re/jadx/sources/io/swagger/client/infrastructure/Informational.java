package io.swagger.client.infrastructure;

import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Informational<T> extends ApiInfrastructureResponse<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Informational(String statusText, TreeMap headers) {
        super(ResponseType.Informational);
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(headers, "headers");
    }
}
