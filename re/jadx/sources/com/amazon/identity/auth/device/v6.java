package com.amazon.identity.auth.device;

import android.annotation.TargetApi;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
@TargetApi(23)
public final class v6 extends l5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static v6 f2877b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x6 f2878a;

    private v6() throws Exception {
        try {
            this.f2878a = x6.b();
        } catch (Exception e2) {
            o7.a("LocalDataStorageV2EncryptionKeyCryptoManager", "Encountered error creating LocalDataStorageV2EncryptionKeyCryptoManager", e2, "LocalDataStorageV2EncryptionKeyCryptoManager:InitializationFailed:".concat(e2.getClass().getSimpleName()));
            throw e2;
        }
    }

    public static synchronized v6 a() throws Exception {
        try {
            if (f2877b == null) {
                o7.b("LocalDataStorageV2EncryptionKeyCryptoManager", "Generating LocalDataStorageV2EncryptionKeyCryptoManager instance");
                f2877b = new v6();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2877b;
    }

    @Override // com.amazon.identity.auth.device.l5
    public final String a(byte[] bArr) throws Exception {
        try {
            o7.b("LocalDataStorageV2EncryptionKeyCryptoManager", "Encrypting AES encryption key");
            this.f2878a.a();
            PublicKey publicKeyD = this.f2878a.d();
            OAEPParameterSpec oAEPParameterSpec = new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1), PSource.PSpecified.DEFAULT);
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(1, publicKeyD, oAEPParameterSpec);
                return "AES-ECB+" + hc.a(cipher.doFinal(bArr));
            } catch (Exception e2) {
                o7.a("RSACipherHelper", "Unable to create RSA cipher, this seems to be a system bug.", e2, "RSACipherWithAlgParamSpecCreationFailure");
                throw new IllegalStateException("Unable to create RSA cipher.");
            }
        } catch (Exception e3) {
            o7.a("LocalDataStorageV2EncryptionKeyCryptoManager", "Encountered exception while encrypting encryption key", e3);
            throw e3;
        }
    }

    @Override // com.amazon.identity.auth.device.l5
    public final byte[] a(String str) throws Exception {
        if (!str.startsWith("AES-ECB+")) {
            return hc.a(str);
        }
        try {
            o7.b("LocalDataStorageV2EncryptionKeyCryptoManager", "Decrypting AES encryption key");
            PrivateKey privateKeyC = this.f2878a.c();
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(2, privateKeyC);
                return cipher.doFinal(hc.a(str.substring(8)));
            } catch (InvalidKeyException e2) {
                throw e2;
            } catch (Exception e3) {
                o7.a("RSACipherHelper", "Unable to create RSA cipher, this seems to be a system bug.", e3, "RSACipherCreationFailure");
                throw new IllegalStateException("Unable to create RSA cipher.");
            }
        } catch (Exception e4) {
            o7.a("LocalDataStorageV2EncryptionKeyCryptoManager", "Encountered exception while decrypting encryption key", e4);
            throw e4;
        }
    }
}
