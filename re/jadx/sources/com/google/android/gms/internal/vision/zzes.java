package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes10.dex */
public final class zzes extends zzex {
    public final int zzsb;
    public final int zzsc;

    public zzes(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzeo.zzb(i2, i2 + i3, bArr.length);
        this.zzsb = i2;
        this.zzsc = i3;
    }

    @Override // com.google.android.gms.internal.vision.zzex, com.google.android.gms.internal.vision.zzeo
    public final int size() {
        return this.zzsc;
    }

    @Override // com.google.android.gms.internal.vision.zzex, com.google.android.gms.internal.vision.zzeo
    public final void zza(int i2, byte[] bArr) {
        System.arraycopy(this.zzse, this.zzsb, bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzex, com.google.android.gms.internal.vision.zzeo
    public final byte zzai(int i2) {
        int i3 = this.zzsc;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.zzse[this.zzsb + i2];
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException(zzbe$$ExternalSyntheticOutline0.m(22, i2, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(zzaz$$ExternalSyntheticOutline0.m("Index > length: ", 40, i2, i3, ", "));
    }

    @Override // com.google.android.gms.internal.vision.zzex
    public final int zzdn() {
        return this.zzsb;
    }
}
