package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
public class zzex extends zzew {
    public final byte[] zzse;

    public zzex(byte[] bArr) {
        bArr.getClass();
        this.zzse = bArr;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzeo) || size() != ((zzeo) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzex)) {
            return obj.equals(this);
        }
        zzex zzexVar = (zzex) obj;
        int i2 = this.zzlv;
        int i3 = zzexVar.zzlv;
        if (i2 != 0 && i3 != 0 && i2 != i3) {
            return false;
        }
        int size = size();
        if (size > zzexVar.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > zzexVar.size()) {
            throw new IllegalArgumentException(zzaz$$ExternalSyntheticOutline0.m("Ran off end of other: 0, ", 59, size, zzexVar.size(), ", "));
        }
        byte[] bArr = zzexVar.zzse;
        int iZzdn = zzdn() + size;
        int iZzdn2 = zzdn();
        int iZzdn3 = zzexVar.zzdn();
        while (iZzdn2 < iZzdn) {
            if (this.zzse[iZzdn2] != bArr[iZzdn3]) {
                return false;
            }
            iZzdn2++;
            iZzdn3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public int size() {
        return this.zzse.length;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final int zza(int i2, int i3) {
        return zzga.zza(i2, this.zzse, zzdn(), i3);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final String zza(Charset charset) {
        return new String(this.zzse, zzdn(), size(), charset);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public void zza(int i2, byte[] bArr) {
        System.arraycopy(this.zzse, 0, bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final void zza(zzfe zzfeVar) throws IOException {
        zzfeVar.zza(zzdn(), size(), this.zzse);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public byte zzai(int i2) {
        return this.zzse[i2];
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final boolean zzdl() {
        int iZzdn = zzdn();
        return zziw.zzg(this.zzse, iZzdn, size() + iZzdn);
    }

    public int zzdn() {
        return 0;
    }
}
