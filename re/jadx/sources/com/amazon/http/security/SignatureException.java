package com.amazon.http.security;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignatureException.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/http/security/SignatureException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", EzetapConstants.CODE, "Lcom/amazon/http/security/SignatureError;", "message", "", "(Lcom/amazon/http/security/SignatureError;Ljava/lang/String;)V", "getCode", "()Lcom/amazon/http/security/SignatureError;", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SignatureException extends IllegalArgumentException {
    private final SignatureError code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureException(SignatureError code, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = code;
    }

    public final SignatureError getCode() {
        return this.code;
    }
}
