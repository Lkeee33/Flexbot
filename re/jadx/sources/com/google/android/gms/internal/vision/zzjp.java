package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzjp implements Cloneable {
    private static final zzjq zzadi = new zzjq();
    public int mSize;
    public int[] zzadk;
    public zzjq[] zzadl;

    public zzjp() {
        this(10);
    }

    public zzjp(int i2) {
        int iIdealIntArraySize = idealIntArraySize(i2);
        this.zzadk = new int[iIdealIntArraySize];
        this.zzadl = new zzjq[iIdealIntArraySize];
        this.mSize = 0;
    }

    private static int idealIntArraySize(int i2) {
        int i3 = i2 << 2;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        return i3 / 4;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        int i2 = this.mSize;
        zzjp zzjpVar = new zzjp(i2);
        System.arraycopy(this.zzadk, 0, zzjpVar.zzadk, 0, i2);
        for (int i3 = 0; i3 < i2; i3++) {
            zzjq zzjqVar = this.zzadl[i3];
            if (zzjqVar != null) {
                zzjpVar.zzadl[i3] = (zzjq) zzjqVar.clone();
            }
        }
        zzjpVar.mSize = i2;
        return zzjpVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjp)) {
            return false;
        }
        zzjp zzjpVar = (zzjp) obj;
        int i2 = this.mSize;
        if (i2 != zzjpVar.mSize) {
            return false;
        }
        int[] iArr = this.zzadk;
        int[] iArr2 = zzjpVar.zzadk;
        for (int i3 = 0; i3 < i2; i3++) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        zzjq[] zzjqVarArr = this.zzadl;
        zzjq[] zzjqVarArr2 = zzjpVar.zzadl;
        int i4 = this.mSize;
        for (int i5 = 0; i5 < i4; i5++) {
            if (!zzjqVarArr[i5].equals(zzjqVarArr2[i5])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i2 = 0; i2 < this.mSize; i2++) {
            iHashCode = (((iHashCode * 31) + this.zzadk[i2]) * 31) + this.zzadl[i2].hashCode();
        }
        return iHashCode;
    }

    public final void zza(int i2, zzjq zzjqVar) {
        int iZzby = zzby(i2);
        if (iZzby >= 0) {
            this.zzadl[iZzby] = zzjqVar;
            return;
        }
        int i3 = ~iZzby;
        int i4 = this.mSize;
        if (i3 < i4) {
            zzjq[] zzjqVarArr = this.zzadl;
            if (zzjqVarArr[i3] == zzadi) {
                this.zzadk[i3] = i2;
                zzjqVarArr[i3] = zzjqVar;
                return;
            }
        }
        if (i4 >= this.zzadk.length) {
            int iIdealIntArraySize = idealIntArraySize(i4 + 1);
            int[] iArr = new int[iIdealIntArraySize];
            zzjq[] zzjqVarArr2 = new zzjq[iIdealIntArraySize];
            int[] iArr2 = this.zzadk;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            zzjq[] zzjqVarArr3 = this.zzadl;
            System.arraycopy(zzjqVarArr3, 0, zzjqVarArr2, 0, zzjqVarArr3.length);
            this.zzadk = iArr;
            this.zzadl = zzjqVarArr2;
        }
        int i5 = this.mSize - i3;
        if (i5 != 0) {
            int[] iArr3 = this.zzadk;
            int i6 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i6, i5);
            zzjq[] zzjqVarArr4 = this.zzadl;
            System.arraycopy(zzjqVarArr4, i3, zzjqVarArr4, i6, this.mSize - i3);
        }
        this.zzadk[i3] = i2;
        this.zzadl[i3] = zzjqVar;
        this.mSize++;
    }

    public final zzjq zzbw(int i2) {
        zzjq zzjqVar;
        int iZzby = zzby(i2);
        if (iZzby < 0 || (zzjqVar = this.zzadl[iZzby]) == zzadi) {
            return null;
        }
        return zzjqVar;
    }

    public final int zzby(int i2) {
        int i3 = this.mSize - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = this.zzadk[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }
}
