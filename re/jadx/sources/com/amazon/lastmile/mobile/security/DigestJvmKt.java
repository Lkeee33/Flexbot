package com.amazon.lastmile.mobile.security;

import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"Digest", "Lcom/amazon/lastmile/mobile/security/Digest;", "algorithm", "Lcom/amazon/lastmile/mobile/security/DigestAlgorithm;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DigestJvmKt {
    public static final Digest Digest(DigestAlgorithm algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return new Digest(algorithm) { // from class: com.amazon.lastmile.mobile.security.DigestJvmKt.Digest.1
            private final MessageDigest messageDigest;

            /* JADX INFO: renamed from: com.amazon.lastmile.mobile.security.DigestJvmKt$Digest$1$WhenMappings */
            /* JADX INFO: compiled from: DigestJvm.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DigestAlgorithm.values().length];
                    try {
                        iArr[DigestAlgorithm.SHA256.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                if (WhenMappings.$EnumSwitchMapping$0[algorithm.ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                this.messageDigest = MessageDigest.getInstance("SHA-256");
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public byte[] doFinal() {
                byte[] bArrDigest = this.messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return bArrDigest;
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public void reset() {
                this.messageDigest.reset();
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public void update(byte[] data, int offset, int length) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.messageDigest.update(data, offset, length);
            }
        };
    }
}
