package com.amazon.lastmile.mobile.cache;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealAssetService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\u0003"}, d2 = {"xor", "", "other", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RealAssetServiceKt {
    public static final byte[] xor(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr2 == null) {
            return bArr;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        int i2 = 0;
        while (i2 < length) {
            bArr3[i2] = i2 < bArr2.length ? (byte) (bArr[i2] ^ bArr2[i2]) : bArr[i2];
            i2++;
        }
        return bArr3;
    }
}
