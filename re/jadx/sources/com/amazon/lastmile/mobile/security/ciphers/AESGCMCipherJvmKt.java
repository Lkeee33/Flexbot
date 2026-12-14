package com.amazon.lastmile.mobile.security.ciphers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.lastmile.mobile.security.SecretKey;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AESGCMCipherJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"AESGCMCipher", "Lcom/amazon/lastmile/mobile/security/ciphers/AESGCMCipher;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AESGCMCipherJvmKt {

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.security.ciphers.AESGCMCipherJvmKt$AESGCMCipher$1, reason: invalid class name */
    /* JADX INFO: compiled from: AESGCMCipherJvm.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¨\u0006\u0010"}, d2 = {"com/amazon/lastmile/mobile/security/ciphers/AESGCMCipherJvmKt$AESGCMCipher$1", "Lcom/amazon/lastmile/mobile/security/ciphers/AESGCMCipher;", "Lcom/amazon/lastmile/mobile/security/ciphers/BaseCipherJvm;", "", "init", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/lastmile/mobile/security/ciphers/Cipher$Mode;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "parameters", "updateAAD", "data", TypedValues.CycleType.S_WAVE_OFFSET, "", "len", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends BaseCipherJvm<byte[]> implements AESGCMCipher {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(javax.crypto.Cipher cipher) {
            super(cipher);
            Intrinsics.checkNotNull(cipher);
        }

        @Override // com.amazon.lastmile.mobile.security.ciphers.Cipher
        public void init(Cipher.Mode mode, SecretKey key, byte[] parameters) throws InvalidKeyException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            init(mode, key, (AlgorithmParameterSpec) new GCMParameterSpec(128, parameters));
        }

        @Override // com.amazon.lastmile.mobile.security.ciphers.AuthenticatedCipher
        public void updateAAD(byte[] data, int offset, int len) {
            Intrinsics.checkNotNullParameter(data, "data");
            getCipher().updateAAD(data, offset, len);
        }
    }

    public static final AESGCMCipher AESGCMCipher() {
        return new AnonymousClass1(javax.crypto.Cipher.getInstance("AES/GCM/NoPadding"));
    }
}
