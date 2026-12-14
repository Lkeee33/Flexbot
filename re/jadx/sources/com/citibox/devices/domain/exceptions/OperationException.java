package com.citibox.devices.domain.exceptions;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.citibox.devices.domain.models.OperationErrorTypeDomainModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OperationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "error", "Lcom/citibox/devices/domain/models/OperationErrorTypeDomainModel;", "apiMessage", "", "(ILcom/citibox/devices/domain/models/OperationErrorTypeDomainModel;Ljava/lang/String;)V", "getApiMessage", "()Ljava/lang/String;", "getCode", "()I", "getError", "()Lcom/citibox/devices/domain/models/OperationErrorTypeDomainModel;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OperationException extends RuntimeException {
    public final String apiMessage;
    public final int code;
    public final OperationErrorTypeDomainModel error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationException(int i2, OperationErrorTypeDomainModel error, String str) {
        super("HTTP error code " + i2 + "; error: " + error + "; apiMessage: " + str);
        Intrinsics.checkNotNullParameter(error, "error");
        this.code = i2;
        this.error = error;
        this.apiMessage = str;
    }

    public final String getApiMessage() {
        return this.apiMessage;
    }

    public final int getCode() {
        return this.code;
    }

    public final OperationErrorTypeDomainModel getError() {
        return this.error;
    }
}
