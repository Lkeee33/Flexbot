package com.amazon.rabbit.android.security;

import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.crypto.SecretKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: EncryptionKeyProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;", "", "getOrGenerateSecretKey", "Ljavax/crypto/SecretKey;", "regenerateSecretKey", "Companion", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EncryptionKeyProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int SYMMETRIC_KEY_SIZE = 128;

    /* JADX INFO: compiled from: EncryptionKeyProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/security/EncryptionKeyProvider$Companion;", "", "<init>", "()V", "SYMMETRIC_KEY_SIZE", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int SYMMETRIC_KEY_SIZE = 128;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EncryptionKeyProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SecretKey regenerateSecretKey(EncryptionKeyProvider encryptionKeyProvider) throws GeneralSecurityException, IOException {
            return EncryptionKeyProvider.super.regenerateSecretKey();
        }
    }

    SecretKey getOrGenerateSecretKey() throws GeneralSecurityException, IOException;

    default SecretKey regenerateSecretKey() throws GeneralSecurityException, IOException {
        return getOrGenerateSecretKey();
    }
}
