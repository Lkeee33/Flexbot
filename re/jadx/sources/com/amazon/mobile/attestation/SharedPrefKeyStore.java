package com.amazon.mobile.attestation;

import android.content.SharedPreferences;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.amazon.accesspoint.security.commons.CryptoConstants;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: SharedPrefKeyStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J,\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amazon/mobile/attestation/SharedPrefKeyStore;", "Lcom/amazon/mobile/attestation/KeyStore;", "sharedPrefs", "Landroid/content/SharedPreferences;", "encryptionProvider", "Lcom/amazon/mobile/attestation/EncryptionProvider;", "<init>", "(Landroid/content/SharedPreferences;Lcom/amazon/mobile/attestation/EncryptionProvider;)V", "containsAlias", "", "alias", "", "createAttestationKey", "Lkotlin/Pair;", "Ljava/security/KeyPair;", "", "Ljava/security/cert/Certificate;", "challenge", "", "getAttestationKey", "deleteKey", "", "getPublicKey", "Ljava/security/PublicKey;", "algorithm", "getPrivateKey", "Ljava/security/PrivateKey;", "storeToSharedPref", "keyPair", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedPrefKeyStore implements KeyStore {
    private final EncryptionProvider encryptionProvider;
    private final SharedPreferences sharedPrefs;

    public SharedPrefKeyStore(SharedPreferences sharedPrefs, EncryptionProvider encryptionProvider) {
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(encryptionProvider, "encryptionProvider");
        this.sharedPrefs = sharedPrefs;
        this.encryptionProvider = encryptionProvider;
    }

    private final PrivateKey getPrivateKey(String alias, String algorithm) throws InvalidKeySpecException, NoSuchAlgorithmException, AttestationException {
        byte[] bArrDecode;
        KeyFactory keyFactory = KeyFactory.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(keyFactory, "getInstance(...)");
        String string = this.sharedPrefs.getString("privateKey_" + alias, null);
        if (string == null || (bArrDecode = Base64.decode(string, 2)) == null) {
            throw new AttestationException(AttestationError.ATTESTING_KEY, null, 2, null);
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(this.encryptionProvider.decrypt(bArrDecode)));
        Intrinsics.checkNotNullExpressionValue(privateKeyGeneratePrivate, "generatePrivate(...)");
        return privateKeyGeneratePrivate;
    }

    private final PublicKey getPublicKey(String alias, String algorithm) throws InvalidKeySpecException, NoSuchAlgorithmException, AttestationException {
        byte[] bArrDecode;
        KeyFactory keyFactory = KeyFactory.getInstance(algorithm);
        Intrinsics.checkNotNullExpressionValue(keyFactory, "getInstance(...)");
        String string = this.sharedPrefs.getString("publicKey_" + alias, null);
        if (string == null || (bArrDecode = Base64.decode(string, 2)) == null) {
            throw new AttestationException(AttestationError.ATTESTING_KEY, null, 2, null);
        }
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(this.encryptionProvider.decrypt(bArrDecode)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }

    private final void storeToSharedPref(String alias, KeyPair keyPair) {
        byte[] encoded = keyPair.getPrivate().getEncoded();
        byte[] encoded2 = keyPair.getPublic().getEncoded();
        EncryptionProvider encryptionProvider = this.encryptionProvider;
        Intrinsics.checkNotNull(encoded);
        byte[] bArrEncrypt = encryptionProvider.encrypt(encoded);
        EncryptionProvider encryptionProvider2 = this.encryptionProvider;
        Intrinsics.checkNotNull(encoded2);
        byte[] bArrEncrypt2 = encryptionProvider2.encrypt(encoded2);
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        byte[] bArrEncode = Base64.encode(bArrEncrypt, 2);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        Charset charset = Charsets.UTF_8;
        editorEdit.putString("privateKey_" + alias, new String(bArrEncode, charset));
        byte[] bArrEncode2 = Base64.encode(bArrEncrypt2, 2);
        Intrinsics.checkNotNullExpressionValue(bArrEncode2, "encode(...)");
        editorEdit.putString("publicKey_" + alias, new String(bArrEncode2, charset));
        editorEdit.apply();
    }

    @Override // com.amazon.mobile.attestation.KeyStore
    public boolean containsAlias(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        if (!this.sharedPrefs.contains("publicKey_" + alias)) {
            return false;
        }
        SharedPreferences sharedPreferences = this.sharedPrefs;
        StringBuilder sb = new StringBuilder("privateKey_");
        sb.append(alias);
        return sharedPreferences.contains(sb.toString());
    }

    @Override // com.amazon.mobile.attestation.KeyStore
    @RequiresApi(24)
    public Pair<KeyPair, Certificate[]> createAttestationKey(String alias, byte[] challenge) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(CryptoConstants.EC_ALGORITHM);
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNull(keyPairGenerateKeyPair);
        storeToSharedPref(alias, keyPairGenerateKeyPair);
        return new Pair<>(keyPairGenerateKeyPair, null);
    }

    @Override // com.amazon.mobile.attestation.KeyStore
    public void deleteKey(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        editorEdit.remove("publicKey_" + alias);
        editorEdit.remove("privateKey_" + alias);
        editorEdit.apply();
    }

    @Override // com.amazon.mobile.attestation.KeyStore
    public KeyPair getAttestationKey(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        return new KeyPair(getPublicKey(alias, CryptoConstants.EC_ALGORITHM), getPrivateKey(alias, CryptoConstants.EC_ALGORITHM));
    }

    @Override // com.amazon.mobile.attestation.KeyStore
    /* JADX INFO: renamed from: getLastKeyCreation */
    public /* bridge */ KeyCreation getLastCreation() {
        return super.getLastCreation();
    }
}
