package com.amazon.lastmile.mobile.security;

import java.security.InvalidKeyException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MacJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"Mac", "Lcom/amazon/lastmile/mobile/security/Mac;", "algorithm", "Lcom/amazon/lastmile/mobile/security/MacAlgorithm;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MacJvmKt {
    public static final Mac Mac(MacAlgorithm algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return new Mac(algorithm) { // from class: com.amazon.lastmile.mobile.security.MacJvmKt.Mac.1
            private final javax.crypto.Mac mac;

            /* JADX INFO: renamed from: com.amazon.lastmile.mobile.security.MacJvmKt$Mac$1$WhenMappings */
            /* JADX INFO: compiled from: MacJvm.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MacAlgorithm.values().length];
                    try {
                        iArr[MacAlgorithm.HmacSHA256.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                if (WhenMappings.$EnumSwitchMapping$0[algorithm.ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                this.mac = javax.crypto.Mac.getInstance("HmacSHA256");
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public byte[] doFinal() {
                byte[] bArrDoFinal = this.mac.doFinal();
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                return bArrDoFinal;
            }

            @Override // com.amazon.lastmile.mobile.security.Mac
            public void init(SecretKey key) throws InvalidKeyException {
                Intrinsics.checkNotNullParameter(key, "key");
                this.mac.init(((SecretKeyJvm) key).getKey());
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public void reset() {
                this.mac.reset();
            }

            @Override // com.amazon.lastmile.mobile.security.Digest
            public void update(byte[] data, int offset, int length) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.mac.update(data, offset, length);
            }
        };
    }
}
