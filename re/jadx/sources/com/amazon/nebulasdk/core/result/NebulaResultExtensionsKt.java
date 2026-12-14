package com.amazon.nebulasdk.core.result;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaResultExtensions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000¨\u0006\u0005"}, d2 = {"toNebulaFailure", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "", "apiUrl", "", "NebulaSDK_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NebulaResultExtensionsKt {
    public static final NebulaResult.Failure toNebulaFailure(Throwable th, String str) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof NetworkFailureException) {
            return new NebulaResult.Failure.Network((NetworkFailureException) th, str);
        }
        if (th instanceof GatewayException) {
            GatewayException gatewayException = (GatewayException) th;
            return new NebulaResult.Failure.Gateway(gatewayException, str, gatewayException.errorCode(), gatewayException.getServerErrorString(), gatewayException.isRetriable());
        }
        String message = th.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        return new NebulaResult.Failure.Other(th, message, false, 4, null);
    }
}
