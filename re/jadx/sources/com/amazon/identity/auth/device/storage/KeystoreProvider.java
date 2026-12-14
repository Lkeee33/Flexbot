package com.amazon.identity.auth.device.storage;

import android.annotation.TargetApi;
import android.security.keystore.KeyProtection;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.rabbit.android.keystore.SecretKeyProvider;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class KeystoreProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyStore f2429a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2430b;

    /* JADX INFO: compiled from: DCP */
    public static final class KeystoreProviderException extends Exception {
        private static final long serialVersionUID = -7354549861193710767L;
        private final MAPError mError;
        private final String mErrorMessage;

        public KeystoreProviderException(MAPError.CommonError commonError, String str, Exception exc) {
            super(exc.getMessage(), exc);
            this.mError = commonError;
            this.mErrorMessage = str;
        }

        public final String a() {
            return this.mErrorMessage;
        }
    }

    public KeystoreProvider(String str) throws KeystoreProviderException {
        this.f2430b = str;
    }

    private static KeyStore c() throws KeystoreProviderException {
        try {
            KeyStore keyStore = KeyStore.getInstance(SecretKeyProvider.KEYSTORE_PROVIDER);
            keyStore.load(null);
            return keyStore;
        } catch (Exception e2) {
            throw new KeystoreProviderException(MAPError.CommonError.INTERNAL_ERROR, e2.getMessage(), e2);
        }
    }

    public final void a() throws KeystoreProviderException {
        try {
            this.f2429a.deleteEntry(this.f2430b);
        } catch (Exception e2) {
            throw new KeystoreProviderException(MAPError.CommonError.INTERNAL_ERROR, e2.getMessage(), e2);
        }
    }

    @TargetApi(23)
    public final void a(SecretKeySpec secretKeySpec) throws KeyStoreException {
        this.f2429a.setEntry(this.f2430b, new KeyStore.SecretKeyEntry(secretKeySpec), new KeyProtection.Builder(3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build());
    }

    public final SecretKey b() throws KeystoreProviderException {
        try {
            return (SecretKey) this.f2429a.getKey(this.f2430b, null);
        } catch (Exception e2) {
            throw new KeystoreProviderException(MAPError.CommonError.INTERNAL_ERROR, e2.getMessage(), e2);
        }
    }
}
