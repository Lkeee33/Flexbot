package com.amazon.bunny.attestation;

import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.cert.X509CertificateHolder;

/* JADX INFO: compiled from: KeyAttestationValidator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lcom/amazon/bunny/attestation/KeyAttestationValidator;", "", "validateCertificateChainOrThrow", "", "certs", "", "Lorg/bouncycastle/cert/X509CertificateHolder;", "isCertificateRevoked", "", "cert", "public"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface KeyAttestationValidator {
    boolean isCertificateRevoked(X509CertificateHolder cert);

    void validateCertificateChainOrThrow(List<? extends X509CertificateHolder> certs);
}
