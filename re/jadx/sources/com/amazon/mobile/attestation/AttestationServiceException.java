package com.amazon.mobile.attestation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AttestationException.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationServiceException;", "Lcom/amazon/mobile/attestation/AttestationException;", "status", "", "response", "", "throwable", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;)V", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResponse", "()Ljava/lang/String;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttestationServiceException extends AttestationException {
    private final String response;
    private final Integer status;

    public AttestationServiceException(Integer num, String str, Throwable th) {
        super(AttestationError.ATTESTATION_SERVICE_ERROR, th);
        this.status = num;
        this.response = str;
    }

    public /* synthetic */ AttestationServiceException(Integer num, String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, (i2 & 4) != 0 ? null : th);
    }

    public final String getResponse() {
        return this.response;
    }

    public final Integer getStatus() {
        return this.status;
    }
}
