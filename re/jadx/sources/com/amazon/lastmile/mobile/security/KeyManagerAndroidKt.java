package com.amazon.lastmile.mobile.security;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import com.amazon.accesspoint.security.commons.CryptoConstants;
import com.amazon.rabbit.android.keystore.SecretKeyProvider;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyManagerAndroid.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0003\u001a\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¨\u0006\t"}, d2 = {"createKeyManager", "Lcom/amazon/lastmile/mobile/security/KeyManager;", "privateKeyAlias", "", "hkdfKeyAlias", "createPrivateKey", "", "keyAlias", "createHkdfKey", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KeyManagerAndroidKt {
    private static final void createHkdfKey(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 4);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", SecretKeyProvider.KEYSTORE_PROVIDER);
        keyGenerator.init(builder.build());
        keyGenerator.generateKey();
    }

    @RequiresApi(24)
    public static final KeyManager createKeyManager(String privateKeyAlias, String hkdfKeyAlias) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(privateKeyAlias, "privateKeyAlias");
        Intrinsics.checkNotNullParameter(hkdfKeyAlias, "hkdfKeyAlias");
        KeyStore keyStore = KeyStore.getInstance(SecretKeyProvider.KEYSTORE_PROVIDER);
        keyStore.load(null, null);
        if (!keyStore.containsAlias(privateKeyAlias)) {
            createPrivateKey(privateKeyAlias);
        }
        if (!keyStore.containsAlias(hkdfKeyAlias)) {
            createHkdfKey(hkdfKeyAlias);
        }
        Intrinsics.checkNotNull(keyStore);
        return new KeyManagerJvm(keyStore, privateKeyAlias, hkdfKeyAlias);
    }

    public static /* synthetic */ KeyManager createKeyManager$default(String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "__tedp_endpoint_key";
        }
        if ((i2 & 2) != 0) {
            str2 = "__tedp_hkdf_key";
        }
        return createKeyManager(str, str2);
    }

    @RequiresApi(24)
    private static final void createPrivateKey(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder randomizedEncryptionRequired = new KeyGenParameterSpec.Builder(str, 13).setDigests("SHA-256", "SHA-512", "NONE").setEncryptionPaddings("NoPadding").setBlockModes("ECB").setRandomizedEncryptionRequired(false);
        Intrinsics.checkNotNullExpressionValue(randomizedEncryptionRequired, "setRandomizedEncryptionRequired(...)");
        randomizedEncryptionRequired.setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"));
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(CryptoConstants.EC_ALGORITHM, SecretKeyProvider.KEYSTORE_PROVIDER);
        keyPairGenerator.initialize(randomizedEncryptionRequired.build());
        keyPairGenerator.generateKeyPair();
    }
}
