package com.amazon.rabbit.android.raus.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.lastmile.logger.LoggingStrategy;
import com.amazon.rabbit.android.security.EncryptionKeyProvider;
import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import com.amazon.rds.toolbar.RDSToolbar$$ExternalSyntheticLambda2;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformEncryptionProviderInternal.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001cJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cJ\u0015\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\"H\u0001¢\u0006\u0002\b&J\r\u0010'\u001a\u00020\u001cH\u0001¢\u0006\u0002\b(J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u001cH\u0001¢\u0006\u0002\b)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/raus/internal/utils/PlatformEncryptionProviderInternal;", "Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "masterKey", "Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "masterKeyProvider", "(Landroid/content/Context;Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;)V", "key", "Ljavax/crypto/SecretKey;", "getKey", "()Ljavax/crypto/SecretKey;", "key$delegate", "Lkotlin/Lazy;", "secureRandom", "Ljava/security/SecureRandom;", "outputStream", "Ljava/io/OutputStream;", "baseOutputStream", "inputStream", "Ljava/io/InputStream;", "baseInputStream", "encrypt", "Lkotlin/Pair;", "", "plainText", "decrypt", "cipherText", "iv", "setUseMasterKey", "", "use", "setUseMasterKey$RabbitAssetsUpdateService_Android_release", "getUseMasterKey", "getUseMasterKey$RabbitAssetsUpdateService_Android_release", "createKey", "createKey$RabbitAssetsUpdateService_Android_release", "getKey$RabbitAssetsUpdateService_Android_release", "Companion", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlatformEncryptionProviderInternal implements PlatformEncryptionProvider {
    private static final String ALGORITHM = "AES";
    private static final int CBC_IV_LENGTH = 16;
    private static final String CBC_TRANSFORMATION = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int GCM_TAG_LENGTH = 16;
    private static final String GCM_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int KEY_LENGTH = 128;

    /* JADX INFO: renamed from: key$delegate, reason: from kotlin metadata */
    private final Lazy key;
    private final EncryptionKeyProvider masterKey;
    private final SecureRandom secureRandom;
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: compiled from: PlatformEncryptionProviderInternal.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/raus/internal/utils/PlatformEncryptionProviderInternal$Companion;", "", "<init>", "()V", "encrypt", "Lkotlin/Pair;", "", "plainText", "key", "Ljavax/crypto/SecretKey;", "decrypt", "cipherText", "iv", "GCM_TAG_LENGTH", "", "GCM_TRANSFORMATION", "", "CBC_TRANSFORMATION", "CBC_IV_LENGTH", "ALGORITHM", "KEY_LENGTH", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final byte[] decrypt(byte[] cipherText, byte[] iv, SecretKey key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(cipherText, "cipherText");
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(key, "key");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key, gCMParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(cipherText);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return bArrDoFinal;
        }

        public final Pair<byte[], byte[]> encrypt(byte[] plainText, SecretKey key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(plainText, "plainText");
            Intrinsics.checkNotNullParameter(key, "key");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, key, (AlgorithmParameterSpec) null);
            return new Pair<>(cipher.doFinal(plainText), cipher.getIV());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlatformEncryptionProviderInternal(Context context, EncryptionKeyProvider masterKeyProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(masterKeyProvider, "masterKeyProvider");
        SharedPreferences sharedPreferences = context.getSharedPreferences("8451aae4-ad7e-4d0d-aaba-60d0e5bce658", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(masterKeyProvider, sharedPreferences);
    }

    public PlatformEncryptionProviderInternal(EncryptionKeyProvider masterKey, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(masterKey, "masterKey");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.masterKey = masterKey;
        this.sharedPreferences = sharedPreferences;
        this.key = LazyKt.lazy(new RDSToolbar$$ExternalSyntheticLambda2(this, 9));
        this.secureRandom = new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretKeySpec key_delegate$lambda$0(PlatformEncryptionProviderInternal platformEncryptionProviderInternal) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] key$RabbitAssetsUpdateService_Android_release = platformEncryptionProviderInternal.getKey$RabbitAssetsUpdateService_Android_release();
        if (key$RabbitAssetsUpdateService_Android_release == null) {
            key$RabbitAssetsUpdateService_Android_release = platformEncryptionProviderInternal.createKey$RabbitAssetsUpdateService_Android_release();
        }
        return new SecretKeySpec(key$RabbitAssetsUpdateService_Android_release, "AES");
    }

    @VisibleForTesting
    public final byte[] createKey$RabbitAssetsUpdateService_Android_release() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr;
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.INFO;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger, "Creating key", null, 8, null);
        }
        byte[] bArr2 = new byte[16];
        this.secureRandom.nextBytes(bArr2);
        byte[] bArr3 = null;
        if (getUseMasterKey$RabbitAssetsUpdateService_Android_release()) {
            String logger2 = LogExtensionsKt.getLogger(this);
            if (logLevel.getLevel() >= companion.getMinLevel().getLevel()) {
                LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger2, "Encrypting key", null, 8, null);
            }
            Companion companion2 = INSTANCE;
            Pair<byte[], byte[]> pairEncrypt = companion2.encrypt(bArr2, this.masterKey.getOrGenerateSecretKey());
            try {
                byte[] bArr4 = pairEncrypt.first;
                bArr = pairEncrypt.second;
                companion2.decrypt(bArr4, bArr, this.masterKey.getOrGenerateSecretKey());
                bArr3 = pairEncrypt.first;
            } catch (AEADBadTagException e2) {
                String logger3 = LogExtensionsKt.getLogger(pairEncrypt);
                LogLevel logLevel2 = LogLevel.WARN;
                int level2 = logLevel2.getLevel();
                Logger.Companion companion3 = Logger.INSTANCE;
                if (level2 >= companion3.getMinLevel().getLevel()) {
                    companion3.getLoggingStrategy().logMessage(logLevel2, logger3, "Unable to encrypt key", e2);
                }
                setUseMasterKey$RabbitAssetsUpdateService_Android_release(false);
                bArr = null;
            }
        } else {
            bArr = null;
        }
        String logger4 = LogExtensionsKt.getLogger(this);
        LogLevel logLevel3 = LogLevel.INFO;
        int level3 = logLevel3.getLevel();
        Logger.Companion companion4 = Logger.INSTANCE;
        if (level3 >= companion4.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion4.getLoggingStrategy(), logLevel3, logger4, "Storing key", null, 8, null);
        }
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        SharedPreferences.Editor editorPutByteArray = PlatformEncryptionProviderInternalKt.putByteArray(editorEdit, "a", bArr);
        byte[] bArr5 = bArr3;
        if (bArr5 == null) {
            bArr5 = bArr2;
        }
        PlatformEncryptionProviderInternalKt.putByteArray(editorPutByteArray, "b", bArr5).putInt("v", 1).commit();
        return bArr2;
    }

    public final byte[] decrypt(byte[] cipherText, byte[] iv) {
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        Intrinsics.checkNotNullParameter(iv, "iv");
        return INSTANCE.decrypt(cipherText, iv, getKey());
    }

    public final Pair<byte[], byte[]> encrypt(byte[] plainText) {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        return INSTANCE.encrypt(plainText, getKey());
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public SecretKey getKey() {
        return (SecretKey) this.key.getValue();
    }

    @VisibleForTesting
    public final byte[] getKey$RabbitAssetsUpdateService_Android_release() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] byteArray = PlatformEncryptionProviderInternalKt.getByteArray(this.sharedPreferences, "b");
        if (byteArray == null) {
            return null;
        }
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.INFO;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger, "Using stored key", null, 8, null);
        }
        byte[] byteArray2 = PlatformEncryptionProviderInternalKt.getByteArray(this.sharedPreferences, "a");
        if (byteArray2 != null) {
            String logger2 = LogExtensionsKt.getLogger(this);
            if (logLevel.getLevel() >= companion.getMinLevel().getLevel()) {
                LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger2, "Decrypting stored key", null, 8, null);
            }
            try {
                byte[] bArrDecrypt = INSTANCE.decrypt(byteArray, byteArray2, this.masterKey.getOrGenerateSecretKey());
                if (bArrDecrypt != null) {
                    return bArrDecrypt;
                }
            } catch (AEADBadTagException e2) {
                String logger3 = LogExtensionsKt.getLogger(this);
                LogLevel logLevel2 = LogLevel.ERROR;
                int level2 = logLevel2.getLevel();
                Logger.Companion companion2 = Logger.INSTANCE;
                if (level2 >= companion2.getMinLevel().getLevel()) {
                    companion2.getLoggingStrategy().logMessage(logLevel2, logger3, "Unable to decrypt stored key", e2);
                }
                setUseMasterKey$RabbitAssetsUpdateService_Android_release(false);
                throw e2;
            }
        }
        return byteArray;
    }

    @VisibleForTesting
    public final boolean getUseMasterKey$RabbitAssetsUpdateService_Android_release() {
        return this.sharedPreferences.getBoolean("c", true);
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public InputStream inputStream(InputStream baseInputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(baseInputStream, "baseInputStream");
        byte[] bArr = new byte[16];
        baseInputStream.read(bArr);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, getKey(), new IvParameterSpec(bArr));
        return new CipherInputStream(baseInputStream, cipher);
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public OutputStream outputStream(OutputStream baseOutputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(baseOutputStream, "baseOutputStream");
        byte[] bArr = new byte[16];
        this.secureRandom.nextBytes(bArr);
        baseOutputStream.write(bArr);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, getKey(), new IvParameterSpec(bArr));
        return new CipherOutputStream(baseOutputStream, cipher);
    }

    @VisibleForTesting
    public final boolean setUseMasterKey$RabbitAssetsUpdateService_Android_release(boolean use) {
        return this.sharedPreferences.edit().putBoolean("c", use).commit();
    }
}
