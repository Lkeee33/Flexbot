package com.amazon.mobile.attestation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationException.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationException;", "Ljava/lang/Exception;", "error", "Lcom/amazon/mobile/attestation/AttestationError;", "throwable", "", "<init>", "(Lcom/amazon/mobile/attestation/AttestationError;Ljava/lang/Throwable;)V", "getError", "()Lcom/amazon/mobile/attestation/AttestationError;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AttestationException extends Exception {
    private final AttestationError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttestationException(AttestationError error, Throwable th) {
        super(error.toString(), th);
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }

    public /* synthetic */ AttestationException(AttestationError attestationError, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(attestationError, (i2 & 2) != 0 ? null : th);
    }

    public final AttestationError getError() {
        return this.error;
    }
}
