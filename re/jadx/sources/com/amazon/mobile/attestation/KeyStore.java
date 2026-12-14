package com.amazon.mobile.attestation;

import java.security.KeyPair;
import java.security.cert.Certificate;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: KeyStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J,\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/KeyStore;", "", "containsAlias", "", "alias", "", "createAttestationKey", "Lkotlin/Pair;", "Ljava/security/KeyPair;", "", "Ljava/security/cert/Certificate;", "challenge", "", "getAttestationKey", "deleteKey", "", "lastKeyCreation", "Lcom/amazon/mobile/attestation/KeyCreation;", "getLastKeyCreation", "()Lcom/amazon/mobile/attestation/KeyCreation;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KeyStore {

    /* JADX INFO: compiled from: KeyStore.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static KeyCreation getLastKeyCreation(KeyStore keyStore) {
            return KeyStore.super.getLastKeyCreation();
        }
    }

    boolean containsAlias(String alias);

    Pair<KeyPair, Certificate[]> createAttestationKey(String alias, byte[] challenge);

    void deleteKey(String alias);

    KeyPair getAttestationKey(String alias);

    default KeyCreation getLastKeyCreation() {
        return null;
    }
}
