package com.citibox.devices.domain.exceptions;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnknownOperationResultException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/citibox/devices/domain/exceptions/UnknownOperationResultException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "(I)V", "getCode", "()I", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UnknownOperationResultException extends RuntimeException {
    public final int code;

    public UnknownOperationResultException(int i2) {
        super(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown operation result with http code "));
        this.code = i2;
    }

    public final int getCode() {
        return this.code;
    }
}
