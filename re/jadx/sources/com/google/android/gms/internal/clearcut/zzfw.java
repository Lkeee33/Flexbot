package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfw implements Cloneable {
    private static final zzfx zzrl = new zzfx();
    public final int[] zzrn;

    public zzfw() {
        this(10);
    }

    public zzfw(int i2) {
        int i3 = i2 << 2;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        int i6 = i3 / 4;
        this.zzrn = new int[i6];
        zzfx[] zzfxVarArr = new zzfx[i6];
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfw zzfwVar = new zzfw(0);
        System.arraycopy(this.zzrn, 0, zzfwVar.zzrn, 0, 0);
        return zzfwVar;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof zzfw);
    }

    public final int hashCode() {
        return 17;
    }
}
