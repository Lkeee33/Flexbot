package com.amazon.rabbit.android.keystore;

import com.amazon.rabbit.android.security.EncryptionKeyProvider;
import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes7.dex */
interface SecretKeyProvider extends EncryptionKeyProvider {
    public static final String KEYSTORE_PROVIDER = "AndroidKeyStore";

    @Override // com.amazon.rabbit.android.security.EncryptionKeyProvider
    SecretKey getOrGenerateSecretKey() throws GeneralSecurityException, IOException;
}
