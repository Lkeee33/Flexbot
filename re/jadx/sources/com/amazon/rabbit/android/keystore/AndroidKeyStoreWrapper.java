package com.amazon.rabbit.android.keystore;

import android.util.Base64;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.offlinesupportservice.encryption.EncryptionResult;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes7.dex */
@Singleton
class AndroidKeyStoreWrapper {
    private static final String OPERATION_DECRYPT = "decrypt";
    private static final String OPERATION_ENCRYPT = "encrypt";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private final IRabbitEventClient mEventClient;
    private final SecretKeyProvider mSecretKeyProvider;

    @Inject
    public AndroidKeyStoreWrapper(SecretKeyProvider secretKeyProvider, IRabbitEventClient iRabbitEventClient) {
        this.mSecretKeyProvider = secretKeyProvider;
        this.mEventClient = iRabbitEventClient;
    }

    public String decrypt(String str, String str2) throws GeneralSecurityException, IOException {
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            byte[] bArrDecode2 = Base64.decode(str2, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.mSecretKeyProvider.getOrGenerateSecretKey(), new GCMParameterSpec(128, bArrDecode2));
            return new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8);
        } catch (IOException | RuntimeException | GeneralSecurityException e2) {
            IRabbitEvent iRabbitEventCreate = this.mEventClient.create(EventNames.APP_PERFORMED_KEYSTORE_OPERATION);
            iRabbitEventCreate.addAttribute(EventAttributes.OPERATION_TYPE, OPERATION_DECRYPT);
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, e2.getClass().getName());
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, e2.getMessage());
            iRabbitEventCreate.addFailureMetric();
            this.mEventClient.record(iRabbitEventCreate);
            throw e2;
        }
    }

    public EncryptionResult encrypt(String str) throws GeneralSecurityException, IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.mSecretKeyProvider.getOrGenerateSecretKey());
            return new EncryptionResult(Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 2), Base64.encodeToString(cipher.getIV(), 2));
        } catch (IOException | RuntimeException | GeneralSecurityException e2) {
            IRabbitEvent iRabbitEventCreate = this.mEventClient.create(EventNames.APP_PERFORMED_KEYSTORE_OPERATION);
            iRabbitEventCreate.addAttribute(EventAttributes.OPERATION_TYPE, OPERATION_ENCRYPT);
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, e2.getClass().getName());
            iRabbitEventCreate.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, e2.getMessage());
            iRabbitEventCreate.addFailureMetric();
            this.mEventClient.record(iRabbitEventCreate);
            throw e2;
        }
    }
}
