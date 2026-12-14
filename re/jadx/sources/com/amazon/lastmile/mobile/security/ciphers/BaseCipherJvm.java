package com.amazon.lastmile.mobile.security.ciphers;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.lastmile.mobile.security.SecretKey;
import com.amazon.lastmile.mobile.security.SecretKeyJvm;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.AlgorithmParameterSpec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseCipherJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00010\fH\u0002¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0004J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J0\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0017H\u0016J\"\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J0\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0017H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/mobile/security/ciphers/BaseCipherJvm;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/lastmile/mobile/security/ciphers/Cipher;", "cipher", "Ljavax/crypto/Cipher;", "<init>", "(Ljavax/crypto/Cipher;)V", "getCipher", "()Ljavax/crypto/Cipher;", "wrap", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "init", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/lastmile/mobile/security/ciphers/Cipher$Mode;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "parameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "getOutputSize", "", "inputLen", "doFinal", "", HistoryManagerImpl.INPUT_KEY, "inputOffset", "output", "outputOffset", "update", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseCipherJvm<T> implements Cipher<T> {
    private final javax.crypto.Cipher cipher;

    /* JADX INFO: compiled from: BaseCipherJvm.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Cipher.Mode.values().length];
            try {
                iArr[Cipher.Mode.ENCRYPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Cipher.Mode.DECRYPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BaseCipherJvm(javax.crypto.Cipher cipher) {
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.cipher = cipher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] doFinal$lambda$0(BaseCipherJvm baseCipherJvm, byte[] bArr, int i2, int i3) {
        return baseCipherJvm.cipher.doFinal(bArr, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int doFinal$lambda$1(BaseCipherJvm baseCipherJvm, byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        return baseCipherJvm.cipher.doFinal(bArr, i2, i3, bArr2, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] update$lambda$0(BaseCipherJvm baseCipherJvm, byte[] bArr, int i2, int i3) {
        return baseCipherJvm.cipher.update(bArr, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int update$lambda$1(BaseCipherJvm baseCipherJvm, byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        return baseCipherJvm.cipher.update(bArr, i2, i3, bArr2, i4);
    }

    private final <T> T wrap(Function0<? extends T> block) throws CipherException {
        try {
            return block.invoke();
        } catch (Throwable th) {
            throw new CipherException(th.getMessage(), th);
        }
    }

    @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
    public int doFinal(final byte[] input, final int inputOffset, final int inputLen, final byte[] output, final int outputOffset) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        return ((Number) wrap(new Function0() { // from class: com.amazon.lastmile.mobile.security.ciphers.BaseCipherJvm$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(BaseCipherJvm.doFinal$lambda$1(this.f$0, input, inputOffset, inputLen, output, outputOffset));
            }
        })).intValue();
    }

    @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
    public byte[] doFinal(final byte[] input, final int inputOffset, final int inputLen) throws CipherException {
        Intrinsics.checkNotNullParameter(input, "input");
        T tWrap = wrap(new Function0() { // from class: com.amazon.lastmile.mobile.security.ciphers.BaseCipherJvm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCipherJvm.doFinal$lambda$0(this.f$0, input, inputOffset, inputLen);
            }
        });
        Intrinsics.checkNotNullExpressionValue(tWrap, "wrap(...)");
        return (byte[]) tWrap;
    }

    public final javax.crypto.Cipher getCipher() {
        return this.cipher;
    }

    @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
    public int getOutputSize(int inputLen) {
        return this.cipher.getOutputSize(inputLen);
    }

    public final void init(Cipher.Mode mode, SecretKey key, AlgorithmParameterSpec parameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parameterSpec, "parameterSpec");
        int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.cipher.init(i3, ((SecretKeyJvm) key).getKey(), parameterSpec);
    }

    @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
    public int update(final byte[] input, final int inputOffset, final int inputLen, final byte[] output, final int outputOffset) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        return ((Number) wrap(new Function0() { // from class: com.amazon.lastmile.mobile.security.ciphers.BaseCipherJvm$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(BaseCipherJvm.update$lambda$1(this.f$0, input, inputOffset, inputLen, output, outputOffset));
            }
        })).intValue();
    }

    @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
    public byte[] update(final byte[] input, final int inputOffset, final int inputLen) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (byte[]) wrap(new Function0() { // from class: com.amazon.lastmile.mobile.security.ciphers.BaseCipherJvm$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCipherJvm.update$lambda$0(this.f$0, input, inputOffset, inputLen);
            }
        });
    }
}
