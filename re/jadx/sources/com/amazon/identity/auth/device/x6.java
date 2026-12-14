package com.amazon.identity.auth.device;

import android.annotation.TargetApi;
import android.security.keystore.KeyGenParameterSpec;
import com.amazon.rabbit.android.keystore.SecretKeyProvider;
import com.amazon.rabbit.avd.business.AVDEncryptor;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
@TargetApi(23)
public final class x6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static x6 f2985b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyStore f2986a;

    private x6() throws Exception {
        try {
            KeyStore keyStore = KeyStore.getInstance(SecretKeyProvider.KEYSTORE_PROVIDER);
            this.f2986a = keyStore;
            keyStore.load(null);
        } catch (Exception e2) {
            o7.a("LocalDataStorageV2RSAKeyPairManager", "Encountered error creating LocalDataStorageV2EncryptionKeyCryptoManager", e2, "LocalDataStorageV2RSAKeyPairManager:InitializationFailed:".concat(e2.getClass().getSimpleName()));
            throw e2;
        }
    }

    public static synchronized x6 b() throws Exception {
        try {
            if (f2985b == null) {
                o7.b("LocalDataStorageV2RSAKeyPairManager", "Generating LocalDataStorageV2RSAKeyPairManager instance");
                f2985b = new x6();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2985b;
    }

    public final void a() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        o7.b("LocalDataStorageV2RSAKeyPairManager", "Generating RSA key pair", "LocalDataStorageV2RSAKeyPairManager:GenerateRSAKeyPairIfAbsentInvoked");
        KeyStore keyStore = this.f2986a;
        if (keyStore == null) {
            o7.a("LocalDataStorageV2RSAKeyPairManager", "Keystore is null! This should not happen!", "LocalDataStorageV2RSAKeyPairManager:NullKeyStore");
            return;
        }
        if (keyStore.containsAlias("IDENTITY_V2_STORAGE_KEYSTORE_ALIAS")) {
            o7.b("LocalDataStorageV2RSAKeyPairManager", "RSA key pair already exists, fast returning", "LocalDataStorageV2RSAKeyPairManager:RSAKeyPairAlreadyExists");
            return;
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("IDENTITY_V2_STORAGE_KEYSTORE_ALIAS", 3).setCertificateSubject(new X500Principal("CN=IDENTITY_V2_STORAGE_KEYSTORE_ALIAS")).setCertificateSerialNumber(BigInteger.TEN).setKeySize(2048).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").build();
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(AVDEncryptor.RSA_KEY_SPEC_NAME, SecretKeyProvider.KEYSTORE_PROVIDER);
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            keyPairGenerator.generateKeyPair();
            o7.b("LocalDataStorageV2RSAKeyPairManager", "Successfully generated RSA Key pair", "LocalDataStorageV2RSAKeyPairManager:SuccessfulRSAKeyPairGeneration");
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e2) {
            o7.a("Generating RSA key pair failed with " + e2.getClass().getSimpleName() + ", retrying once", e2);
            KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance(AVDEncryptor.RSA_KEY_SPEC_NAME, SecretKeyProvider.KEYSTORE_PROVIDER);
            keyPairGenerator2.initialize(keyGenParameterSpecBuild);
            keyPairGenerator2.generateKeyPair();
            o7.b("LocalDataStorageV2RSAKeyPairManager", "Successfully retried key pair generation", "LocalDataStorageV2RSAKeyPairManager:SuccessfulRSAKeyPairGenerationRetry");
        }
        o7.b("LocalDataStorageV2RSAKeyPairManager", "Completed RSA Key pair generation successfully", "LocalDataStorageV2RSAKeyPairManager:OverallSuccessfulRSAKeyPairGeneration");
    }

    public final boolean a(String str) {
        try {
            return (this.f2986a.containsAlias("IDENTITY_V2_STORAGE_KEYSTORE_ALIAS") || str == null || !str.startsWith("AES-ECB+")) ? false : true;
        } catch (KeyStoreException unused) {
        }
    }

    public final PrivateKey c() throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException {
        return (PrivateKey) this.f2986a.getKey("IDENTITY_V2_STORAGE_KEYSTORE_ALIAS", null);
    }

    public final PublicKey d() throws KeyStoreException {
        return this.f2986a.getCertificate("IDENTITY_V2_STORAGE_KEYSTORE_ALIAS").getPublicKey();
    }
}
