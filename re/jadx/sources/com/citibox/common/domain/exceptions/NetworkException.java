package com.citibox.common.domain.exceptions;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkExceptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/citibox/common/domain/exceptions/NetworkException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "cbCode", "Lcom/citibox/common/domain/exceptions/APIErrorCode;", "cbMessage", "", "(ILcom/citibox/common/domain/exceptions/APIErrorCode;Ljava/lang/String;)V", "getCbCode", "()Lcom/citibox/common/domain/exceptions/APIErrorCode;", "getCbMessage", "()Ljava/lang/String;", "getCode", "()I", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetworkException extends RuntimeException {
    public final APIErrorCode cbCode;
    public final String cbMessage;
    public final int code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(int i2, APIErrorCode cbCode, String str) {
        super("HTTP error code " + i2 + "; cbCode: " + cbCode + "; apiMessage: " + str);
        Intrinsics.checkNotNullParameter(cbCode, "cbCode");
        this.code = i2;
        this.cbCode = cbCode;
        this.cbMessage = str;
    }

    public final APIErrorCode getCbCode() {
        return this.cbCode;
    }

    public final String getCbMessage() {
        return this.cbMessage;
    }

    public final int getCode() {
        return this.code;
    }
}
