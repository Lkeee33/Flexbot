package org.bouncycastle.pqc.crypto.mayo;

import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes21.dex */
public class MayoPublicKeyParameters extends MayoKeyParameters {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f9478p;

    public MayoPublicKeyParameters(MayoParameters mayoParameters, byte[] bArr) {
        super(false, mayoParameters);
        this.f9478p = Arrays.clone(bArr);
    }

    public byte[] getEncoded() {
        return Arrays.clone(this.f9478p);
    }

    public byte[] getP() {
        return Arrays.clone(this.f9478p);
    }
}
