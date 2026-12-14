package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Mac;
import com.google.crypto.tink.prf.Prf;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes12.dex */
public final class PrfMac implements Mac {
    static final int MIN_TAG_SIZE_IN_BYTES = 10;
    public final int tagSize;
    public final Prf wrappedPrf;

    public PrfMac(Prf prf, int i2) throws GeneralSecurityException {
        this.wrappedPrf = prf;
        this.tagSize = i2;
        if (i2 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        prf.compute(i2, new byte[0]);
    }

    @Override // com.google.crypto.tink.Mac
    public final byte[] computeMac(byte[] bArr) throws GeneralSecurityException {
        return this.wrappedPrf.compute(this.tagSize, bArr);
    }

    @Override // com.google.crypto.tink.Mac
    public final void verifyMac(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!Bytes.equal(computeMac(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
