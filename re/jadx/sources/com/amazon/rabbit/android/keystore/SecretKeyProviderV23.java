package com.amazon.rabbit.android.keystore;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes7.dex */
@Singleton
class SecretKeyProviderV23 implements SecretKeyProvider {
    private static final String KEY_STORE_KEY_NAME = "RabbitDatabaseKey";
    private static final String OPERATION_GET_KEY = "getOrGenerateSecretKey";
    private static final String OPERATION_REGENERATE_KEY = "regenerateSecretKey";
    private final IRabbitEventClient mEventClient;

    @Inject
    public SecretKeyProviderV23(IRabbitEventClient iRabbitEventClient) {
        this.mEventClient = iRabbitEventClient;
    }

    @RequiresApi(23)
    private static SecretKey generateKey() throws GeneralSecurityException {
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(KEY_STORE_KEY_NAME, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(128).build();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", SecretKeyProvider.KEYSTORE_PROVIDER);
        keyGenerator.init(keyGenParameterSpecBuild);
        return keyGenerator.generateKey();
    }

    @Nullable
    private static SecretKey getKey() throws GeneralSecurityException, IOException {
        KeyStore keyStore = KeyStore.getInstance(SecretKeyProvider.KEYSTORE_PROVIDER);
        keyStore.load(null);
        if (keyStore.containsAlias(KEY_STORE_KEY_NAME)) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry(KEY_STORE_KEY_NAME, null)).getSecretKey();
        }
        return null;
    }

    @Override // com.amazon.rabbit.android.keystore.SecretKeyProvider, com.amazon.rabbit.android.security.EncryptionKeyProvider
    @RequiresApi(23)
    public SecretKey getOrGenerateSecretKey() throws GeneralSecurityException, IOException {
        try {
            SecretKey key = getKey();
            return key == null ? generateKey() : key;
        } catch (IOException | RuntimeException | GeneralSecurityException e2) {
            IRabbitEvent iRabbitEventCreate = this.mEventClient.create(EventNames.APP_PERFORMED_KEYSTORE_OPERATION);
            iRabbitEventCreate.addAttribute(EventAttributes.OPERATION_TYPE, OPERATION_GET_KEY);
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, e2.getClass().getName());
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, e2.getMessage());
            iRabbitEventCreate.addFailureMetric();
            this.mEventClient.record(iRabbitEventCreate);
            throw e2;
        }
    }

    @Override // com.amazon.rabbit.android.security.EncryptionKeyProvider
    @RequiresApi(23)
    public SecretKey regenerateSecretKey() throws GeneralSecurityException, IOException {
        try {
            KeyStore keyStore = KeyStore.getInstance(SecretKeyProvider.KEYSTORE_PROVIDER);
            keyStore.load(null);
            if (keyStore.containsAlias(KEY_STORE_KEY_NAME)) {
                keyStore.deleteEntry(KEY_STORE_KEY_NAME);
            }
            return generateKey();
        } catch (IOException | RuntimeException | GeneralSecurityException e2) {
            IRabbitEvent iRabbitEventCreate = this.mEventClient.create(EventNames.APP_PERFORMED_KEYSTORE_OPERATION);
            iRabbitEventCreate.addAttribute(EventAttributes.OPERATION_TYPE, OPERATION_REGENERATE_KEY);
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, e2.getClass().getName());
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, e2.getMessage());
            iRabbitEventCreate.addFailureMetric();
            this.mEventClient.record(iRabbitEventCreate);
            throw e2;
        }
    }
}
