package com.amazon.rabbit.android.thirdpartylockers.business.hes;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesGateway.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/business/hes/HesGatewayException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "retriable", "", "httpStatus", "", "errorCode", "cause", "", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Throwable;)V", "getRetriable", "()Z", "getHttpStatus", "()I", "getErrorCode", "()Ljava/lang/String;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HesGatewayException extends Exception {
    private final String errorCode;
    private final int httpStatus;
    private final boolean retriable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HesGatewayException(String message, boolean z2, int i2, String str, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.retriable = z2;
        this.httpStatus = i2;
        this.errorCode = str;
    }

    public /* synthetic */ HesGatewayException(String str, boolean z2, int i2, String str2, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : th);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }

    public final boolean getRetriable() {
        return this.retriable;
    }
}
