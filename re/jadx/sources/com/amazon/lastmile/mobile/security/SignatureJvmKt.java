package com.amazon.lastmile.mobile.security;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignatureJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"platformSignatureProvider", "Lcom/amazon/lastmile/mobile/security/SignatureProvider;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SignatureJvmKt {

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.security.SignatureJvmKt$platformSignatureProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: SignatureJvm.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/amazon/lastmile/mobile/security/SignatureJvmKt$platformSignatureProvider$1", "Lcom/amazon/lastmile/mobile/security/SignatureProvider;", "getSignature", "Ljava/security/Signature;", "algorithm", "Lcom/amazon/lastmile/mobile/security/SignatureAlgorithm;", "getSigner", "Lcom/amazon/lastmile/mobile/security/Signer;", "getVerifier", "Lcom/amazon/lastmile/mobile/security/Verifier;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements SignatureProvider {

        /* JADX INFO: renamed from: com.amazon.lastmile.mobile.security.SignatureJvmKt$platformSignatureProvider$1$WhenMappings */
        /* JADX INFO: compiled from: SignatureJvm.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SignatureAlgorithm.values().length];
                try {
                    iArr[SignatureAlgorithm.SHA256withECDSA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Signature getSignature(SignatureAlgorithm algorithm) throws NoSuchAlgorithmException {
            if (WhenMappings.$EnumSwitchMapping$0[algorithm.ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            Signature signature = Signature.getInstance("SHA256withECDSA");
            Intrinsics.checkNotNullExpressionValue(signature, "getInstance(...)");
            return signature;
        }

        @Override // com.amazon.lastmile.mobile.security.SignatureProvider
        public Signer getSigner(final SignatureAlgorithm algorithm) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            return new Signer() { // from class: com.amazon.lastmile.mobile.security.SignatureJvmKt$platformSignatureProvider$1$getSigner$1
                @Override // com.amazon.lastmile.mobile.security.Signer
                public byte[] sign(byte[] data, PrivateKey privateKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(privateKey, "privateKey");
                    Signature signature = this.this$0.getSignature(algorithm);
                    signature.initSign(((PrivateKeyJvm) privateKey).getKey());
                    signature.update(data);
                    byte[] bArrSign = signature.sign();
                    Intrinsics.checkNotNullExpressionValue(bArrSign, "sign(...)");
                    return bArrSign;
                }
            };
        }

        @Override // com.amazon.lastmile.mobile.security.SignatureProvider
        public Verifier getVerifier(final SignatureAlgorithm algorithm) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            return new Verifier() { // from class: com.amazon.lastmile.mobile.security.SignatureJvmKt$platformSignatureProvider$1$getVerifier$1
                @Override // com.amazon.lastmile.mobile.security.Verifier
                public boolean verify(byte[] signature, byte[] data, PublicKey publicKey) {
                    Intrinsics.checkNotNullParameter(signature, "signature");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                    try {
                        Signature signature2 = this.this$0.getSignature(algorithm);
                        signature2.initVerify(((PublicKeyJvm) publicKey).getKey());
                        signature2.update(data);
                        return signature2.verify(signature);
                    } catch (Throwable unused) {
                        return false;
                    }
                }
            };
        }
    }

    public static final SignatureProvider platformSignatureProvider() {
        return new AnonymousClass1();
    }
}
