package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzbb implements Serializable, Iterable<Byte> {
    public static final zzbb zzfi = new zzbi(zzci.zzkt);
    private static final zzbf zzfj;
    public int zzfk = 0;

    static {
        zzfj = zzaw.zzx() ? new zzbj(0) : new zzbd(0);
    }

    public static int zzb(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 >= 0) {
            if (i3 < i2) {
                throw new IndexOutOfBoundsException(zzaz$$ExternalSyntheticOutline0.m("Beginning index larger than ending index: ", 66, i2, i3, ", "));
            }
            throw new IndexOutOfBoundsException(zzaz$$ExternalSyntheticOutline0.m("End index: ", 37, i3, i4, " >= "));
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Beginning index: ");
        sb.append(i2);
        sb.append(" < 0");
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static zzbb zzb(byte[] bArr, int i2, int i3) {
        return new zzbi(zzfj.zzc(i2, i3, bArr));
    }

    public static zzbb zzf(String str) {
        return new zzbi(str.getBytes(zzci.UTF_8));
    }

    public static zzbg zzk(int i2) {
        return new zzbg(i2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZza = this.zzfk;
        if (iZza == 0) {
            int size = size();
            iZza = zza(size, size);
            if (iZza == 0) {
                iZza = 1;
            }
            this.zzfk = iZza;
        }
        return iZza;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzbc(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int zza(int i2, int i3);

    public abstract String zza(Charset charset);

    public abstract void zza(zzbn zzbnVar) throws IOException;

    public abstract boolean zzaa();

    public abstract byte zzj(int i2);
}
