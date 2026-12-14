package org.bouncycastle.crypto.threshold;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class ShamirSplitSecretShare implements SecretShare {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f9254r;
    private final byte[] secretShare;

    public ShamirSplitSecretShare(byte[] bArr) {
        this.secretShare = Arrays.clone(bArr);
        this.f9254r = 1;
    }

    public ShamirSplitSecretShare(byte[] bArr, int i2) {
        this.secretShare = Arrays.clone(bArr);
        this.f9254r = i2;
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
        return Arrays.clone(this.secretShare);
    }
}
