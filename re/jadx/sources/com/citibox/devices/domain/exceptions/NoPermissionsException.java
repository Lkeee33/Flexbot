package com.citibox.devices.domain.exceptions;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoPermissionsException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/citibox/devices/domain/exceptions/NoPermissionsException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "error", "", "(ILjava/lang/String;)V", "getCode", "()I", "getError", "()Ljava/lang/String;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoPermissionsException extends RuntimeException {
    public final int code;
    public final String error;

    public NoPermissionsException(int i2, String str) {
        super(GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(i2, "HTTP error code ", "; error: ", str));
        this.code = i2;
        this.error = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getError() {
        return this.error;
    }
}
