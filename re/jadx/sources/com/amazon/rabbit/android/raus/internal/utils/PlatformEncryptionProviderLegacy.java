package com.amazon.rabbit.android.raus.internal.utils;

import com.amazon.rabbit.android.security.EncryptionKeyProvider;
import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o.o$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: PlatformEncryptionProviderLegacy.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/raus/internal/utils/PlatformEncryptionProviderLegacy;", "Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "encryptionKeyProvider", "Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;", "parameterSpec", "Lkotlin/Function0;", "Ljava/security/spec/AlgorithmParameterSpec;", "<init>", "(Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;Lkotlin/jvm/functions/Function0;)V", "(Lcom/amazon/rabbit/android/security/EncryptionKeyProvider;)V", "key", "Ljavax/crypto/SecretKey;", "getKey", "()Ljavax/crypto/SecretKey;", "key$delegate", "Lkotlin/Lazy;", "outputStream", "Ljava/io/OutputStream;", "baseOutputStream", "inputStream", "Ljava/io/InputStream;", "baseInputStream", "Companion", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlatformEncryptionProviderLegacy implements PlatformEncryptionProvider {
    public static final int GCM_IV_LENGTH = 12;
    public static final int GCM_TAG_LENGTH = 16;
    public static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private final EncryptionKeyProvider encryptionKeyProvider;

    /* JADX INFO: renamed from: key$delegate, reason: from kotlin metadata */
    private final Lazy key;
    private final Function0<AlgorithmParameterSpec> parameterSpec;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformEncryptionProviderLegacy(EncryptionKeyProvider encryptionKeyProvider) {
        this(encryptionKeyProvider, null);
        Intrinsics.checkNotNullParameter(encryptionKeyProvider, "encryptionKeyProvider");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformEncryptionProviderLegacy(EncryptionKeyProvider encryptionKeyProvider, Function0<? extends AlgorithmParameterSpec> function0) {
        Intrinsics.checkNotNullParameter(encryptionKeyProvider, "encryptionKeyProvider");
        this.encryptionKeyProvider = encryptionKeyProvider;
        this.parameterSpec = function0;
        this.key = LazyKt.lazy(new o$$ExternalSyntheticLambda0(this, 11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretKey key_delegate$lambda$0(PlatformEncryptionProviderLegacy platformEncryptionProviderLegacy) {
        return platformEncryptionProviderLegacy.encryptionKeyProvider.getOrGenerateSecretKey();
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public SecretKey getKey() {
        return (SecretKey) this.key.getValue();
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public InputStream inputStream(InputStream baseInputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(baseInputStream, "baseInputStream");
        byte[] bArr = new byte[12];
        baseInputStream.read(bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, getKey(), new GCMParameterSpec(128, bArr));
        return new CipherInputStream(baseInputStream, cipher);
    }

    @Override // com.amazon.rabbit.platform.io.PlatformEncryptionProvider
    public OutputStream outputStream(OutputStream baseOutputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(baseOutputStream, "baseOutputStream");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        SecretKey key = getKey();
        Function0<AlgorithmParameterSpec> function0 = this.parameterSpec;
        cipher.init(1, key, function0 != null ? function0.invoke() : null);
        baseOutputStream.write(cipher.getIV(), 0, cipher.getIV().length);
        return new CipherOutputStream(baseOutputStream, cipher);
    }
}
