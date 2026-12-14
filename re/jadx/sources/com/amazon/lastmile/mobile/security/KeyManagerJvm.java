package com.amazon.lastmile.mobile.security;

import com.amazon.accesspoint.security.commons.CryptoConstants;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: KeyManagerJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/mobile/security/KeyManagerJvm;", "Lcom/amazon/lastmile/mobile/security/KeyManager;", "keyStore", "Ljava/security/KeyStore;", "keyAlias", "", "hkdfAlias", "<init>", "(Ljava/security/KeyStore;Ljava/lang/String;Ljava/lang/String;)V", "getKeyStore", "()Ljava/security/KeyStore;", "getKeyAlias", "()Ljava/lang/String;", "publicKey", "Lcom/amazon/lastmile/mobile/security/PublicKey;", "getPublicKey", "()Lcom/amazon/lastmile/mobile/security/PublicKey;", "privateKey", "Lcom/amazon/lastmile/mobile/security/PrivateKey;", "getPrivateKey", "()Lcom/amazon/lastmile/mobile/security/PrivateKey;", "certificateChain", "", "", "getCertificateChain", "()Ljava/util/List;", "prk", "Ljavax/crypto/SecretKey;", "deriveKey", "context", "hkdf", HistoryManagerImpl.INPUT_KEY, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KeyManagerJvm implements KeyManager {
    private final List<byte[]> certificateChain;
    private final String keyAlias;
    private final KeyStore keyStore;
    private final PrivateKey privateKey;
    private final javax.crypto.SecretKey prk;
    private final PublicKey publicKey;

    public KeyManagerJvm(KeyStore keyStore, String keyAlias, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        javax.crypto.SecretKey secretKeySpec;
        Intrinsics.checkNotNullParameter(keyStore, "keyStore");
        Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
        this.keyStore = keyStore;
        this.keyAlias = keyAlias;
        Certificate certificate = keyStore.getCertificate(keyAlias);
        if (certificate == null) {
            throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Key with alias ", keyAlias, " missing certificate").toString());
        }
        java.security.PublicKey publicKey = certificate.getPublicKey();
        Intrinsics.checkNotNullExpressionValue(publicKey, "getPublicKey(...)");
        this.publicKey = new PublicKeyJvm(publicKey);
        Key key = keyStore.getKey(keyAlias, null);
        if (!(key instanceof java.security.PrivateKey) || !Intrinsics.areEqual(((java.security.PrivateKey) key).getAlgorithm(), CryptoConstants.EC_ALGORITHM)) {
            throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Key with alias ", keyAlias, " is not valid").toString());
        }
        this.privateKey = new PrivateKeyJvm((java.security.PrivateKey) key);
        Certificate[] certificateChain = keyStore.getCertificateChain(keyAlias);
        if (certificateChain != null) {
            if (!(certificateChain.length == 0)) {
                ArrayList arrayList = new ArrayList(certificateChain.length);
                for (Certificate certificate2 : certificateChain) {
                    arrayList.add(certificate2.getEncoded());
                }
                this.certificateChain = arrayList;
                if (str != null) {
                    Key key2 = this.keyStore.getKey(str, null);
                    secretKeySpec = key2 instanceof javax.crypto.SecretKey ? (javax.crypto.SecretKey) key2 : null;
                    if (secretKeySpec == null) {
                        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Key with alias ", str, " is not valid").toString());
                    }
                } else {
                    PrivateKey privateKey = getPrivateKey();
                    Intrinsics.checkNotNull(privateKey, "null cannot be cast to non-null type com.amazon.lastmile.mobile.security.PrivateKeyJvm");
                    byte[] encoded = ((PrivateKeyJvm) privateKey).getKey().getEncoded();
                    Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
                    secretKeySpec = new SecretKeySpec(DigestKt.sha256(encoded), "AES");
                }
                this.prk = secretKeySpec;
                return;
            }
        }
        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Key with alias ", keyAlias, " missing certificate chain").toString());
    }

    public /* synthetic */ KeyManagerJvm(KeyStore keyStore, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(keyStore, str, (i2 & 4) != 0 ? null : str2);
    }

    private final byte[] hkdf(byte[] input) throws NoSuchAlgorithmException, InvalidKeyException {
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
        mac.init(this.prk);
        byte[] bArrDoFinal = mac.doFinal(input);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "run(...)");
        return bArrDoFinal;
    }

    @Override // com.amazon.lastmile.mobile.security.KeyManager
    public synchronized byte[] deriveKey(String context) {
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            byte[] bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray(context);
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    try {
                        return hkdf(bArrEncodeToByteArray);
                    } catch (InvalidKeyException unused) {
                        Thread.sleep(100L);
                    }
                } catch (ProviderException unused2) {
                    Thread.sleep(50L);
                }
            }
            return hkdf(bArrEncodeToByteArray);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazon.lastmile.mobile.security.KeyManager
    public List<byte[]> getCertificateChain() {
        return this.certificateChain;
    }

    public final String getKeyAlias() {
        return this.keyAlias;
    }

    public final KeyStore getKeyStore() {
        return this.keyStore;
    }

    @Override // com.amazon.lastmile.mobile.security.KeyManager
    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }

    @Override // com.amazon.lastmile.mobile.security.KeyManager
    public PublicKey getPublicKey() {
        return this.publicKey;
    }
}
