package com.amazon.rabbit.lux.errors;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitLoggingErrorHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lux/errors/RabbitLoggingErrorHandler;", "Lcom/amazon/rabbit/lux/errors/RabbitLuxErrorHandler;", "<init>", "()V", "handleError", "", "error", "Lcom/amazon/rabbit/lux/errors/RabbitLuxError;", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitLoggingErrorHandler implements RabbitLuxErrorHandler {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.lux.errors.RabbitLuxErrorHandler
    public void handleError(RabbitLuxError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if ((error instanceof RabbitLuxError.PublishTaskExecutionError) || (error instanceof RabbitLuxError.LuxUnhandledEventError)) {
            RLog.e("RabbitLoggingErrorHandler", error.getMessage(), error.getThrowable());
        } else {
            System.out.println((Object) TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error: ", error.getMessage()));
        }
    }
}
