package com.amazon.rabbit.android.data.device;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OdcsGatewayException.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0017\u0018\u0000 \r2\u00060\u0001j\u0002`\u0002:\u0001\rB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0003\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/device/OdcsGatewayException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "s", "", "(Ljava/lang/String;)V", "message", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/Throwable;)V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OdcsGatewayException extends Exception {
    private static final long serialVersionUID = 1;
    public static final int $stable = 8;

    public OdcsGatewayException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdcsGatewayException(String s2) {
        super(s2);
        Intrinsics.checkNotNullParameter(s2, "s");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdcsGatewayException(String message, Throwable cause) {
        super(message, cause);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdcsGatewayException(Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
