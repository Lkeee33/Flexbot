package com.amazon.flex.scheduling.data.failures;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpDataFailureFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"handleGatewayException", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Lcom/amazon/flex/scheduling/data/failures/HttpDataFailureFactory;", "exception", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HttpDataFailureFactoryKt {
    public static final DataFailure handleGatewayException(HttpDataFailureFactory httpDataFailureFactory, GatewayException exception) {
        Intrinsics.checkNotNullParameter(httpDataFailureFactory, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception.getCause() != null) {
            Throwable cause = exception.getCause();
            Intrinsics.checkNotNull(cause);
            if (cause.getClass() != exception.getClass()) {
                Throwable cause2 = exception.getCause();
                Intrinsics.checkNotNull(cause2);
                return httpDataFailureFactory.handleException(cause2);
            }
        }
        if (exception.errorCode() == null) {
            return null;
        }
        Integer numErrorCode = exception.errorCode();
        Intrinsics.checkNotNullExpressionValue(numErrorCode, "errorCode(...)");
        return httpDataFailureFactory.handleFailureCode(numErrorCode.intValue());
    }
}
