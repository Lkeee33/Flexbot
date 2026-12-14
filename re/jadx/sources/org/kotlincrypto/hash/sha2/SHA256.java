package org.kotlincrypto.hash.sha2;

import kotlin.Metadata;

/* JADX INFO: compiled from: SHA256.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lorg/kotlincrypto/hash/sha2/SHA256;", "Lorg/kotlincrypto/hash/sha2/Bit32Digest;", "<init>", "()V", "Companion", "org.kotlincrypto.hash_sha2_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SHA256 extends Bit32Digest {
    private static final Companion Companion = new Companion(0);
    private static final int[] H = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};

    /* JADX INFO: compiled from: SHA256.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lorg/kotlincrypto/hash/sha2/SHA256$Companion;", "", "<init>", "()V", "H", "", "org.kotlincrypto.hash_sha2_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SHA256() {
        super(H);
    }
}
