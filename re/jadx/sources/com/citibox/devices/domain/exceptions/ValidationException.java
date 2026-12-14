package com.citibox.devices.domain.exceptions;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.citibox.devices.domain.models.LocationErrorDomainModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/citibox/devices/domain/exceptions/ValidationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "error", "", "Lcom/citibox/devices/domain/models/LocationErrorDomainModel;", "cbMessage", "", "(ILjava/util/List;Ljava/lang/String;)V", "getCbMessage", "()Ljava/lang/String;", "getCode", "()I", "getError", "()Ljava/util/List;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ValidationException extends RuntimeException {
    public final String cbMessage;
    public final int code;
    public final List<LocationErrorDomainModel> error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationException(int i2, List<LocationErrorDomainModel> error, String str) {
        super("HTTP error code " + i2 + "; error: " + error + "; apiMessage: " + str);
        Intrinsics.checkNotNullParameter(error, "error");
        this.code = i2;
        this.error = error;
        this.cbMessage = str;
    }

    public final String getCbMessage() {
        return this.cbMessage;
    }

    public final int getCode() {
        return this.code;
    }

    public final List<LocationErrorDomainModel> getError() {
        return this.error;
    }
}
