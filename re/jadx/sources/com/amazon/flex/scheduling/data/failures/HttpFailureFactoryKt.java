package com.amazon.flex.scheduling.data.failures;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpFailureFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"handleGatewayException", "FailureType", "Lcom/amazon/flex/scheduling/data/failures/HttpFailureFactory;", "exception", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "(Lcom/amazon/flex/scheduling/data/failures/HttpFailureFactory;Lcom/amazon/rabbit/android/data/gateway/GatewayException;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HttpFailureFactoryKt {
    public static final <FailureType> FailureType handleGatewayException(HttpFailureFactory<FailureType> httpFailureFactory, GatewayException exception) {
        Intrinsics.checkNotNullParameter(httpFailureFactory, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Throwable cause = exception.getCause();
        if (cause != null && cause.getClass() != exception.getClass()) {
            Throwable cause2 = exception.getCause();
            Intrinsics.checkNotNull(cause2);
            return httpFailureFactory.handleException(cause2);
        }
        if (exception.errorCode() == null) {
            return null;
        }
        Integer numErrorCode = exception.errorCode();
        Intrinsics.checkNotNullExpressionValue(numErrorCode, "errorCode(...)");
        return httpFailureFactory.handleHttpCode(numErrorCode.intValue());
    }
}
