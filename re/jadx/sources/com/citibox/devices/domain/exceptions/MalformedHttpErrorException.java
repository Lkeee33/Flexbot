package com.citibox.devices.domain.exceptions;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MalformedHttpErrorException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/citibox/devices/domain/exceptions/MalformedHttpErrorException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", EzetapConstants.CODE, "", "message", "", "cause", "", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()I", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MalformedHttpErrorException extends RuntimeException {
    public final int code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MalformedHttpErrorException(int i2, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i2;
    }

    public /* synthetic */ MalformedHttpErrorException(int i2, String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, (i3 & 4) != 0 ? null : th);
    }

    public final int getCode() {
        return this.code;
    }
}
