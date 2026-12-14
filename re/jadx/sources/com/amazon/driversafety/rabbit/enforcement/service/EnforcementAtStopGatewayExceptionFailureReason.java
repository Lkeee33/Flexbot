package com.amazon.driversafety.rabbit.enforcement.service;

import com.amazon.driversafety.safetyenforcement.service.FailureReason;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.HTTPURLConnectionManagerException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementAtStopGatewayImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00042\n\u0010\t\u001a\u00060\u0002j\u0002`\u0003H\u0096\u0082\u0004¨\u0006\n"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/service/EnforcementAtStopGatewayExceptionFailureReason;", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/amazon/driversafety/safetyenforcement/service/FailureReason;", "Lcom/amazon/driversafety/safetyenforcement/service/ExceptionFailureReason;", "<init>", "()V", "invoke", "e", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnforcementAtStopGatewayExceptionFailureReason implements Function1<Exception, FailureReason> {
    @Override // kotlin.jvm.functions.Function1
    public FailureReason invoke(Exception e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        if (e2 instanceof NetworkFailureException) {
            return FailureReason.NETWORK_UNAVAILABLE;
        }
        if ((e2 instanceof HTTPURLConnectionManagerException) && (e2.getCause() instanceof InterruptedIOException)) {
            return FailureReason.TIMED_OUT;
        }
        boolean z2 = e2 instanceof GatewayException;
        if (z2 && (e2.getCause() instanceof HTTPURLConnectionManagerException)) {
            Throwable cause = e2.getCause();
            if ((cause != null ? cause.getCause() : null) instanceof SocketTimeoutException) {
                return FailureReason.TIMED_OUT;
            }
        }
        return z2 ? FailureReason.GATEWAY_EXCEPTION : FailureReason.UNKNOWN;
    }
}
