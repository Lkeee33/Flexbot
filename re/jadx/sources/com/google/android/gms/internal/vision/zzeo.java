package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzeo implements Serializable, Iterable<Byte> {
    public static final zzeo zzrx = new zzex(zzga.zzxn);
    private static final zzet zzry;
    private static final Comparator<zzeo> zzrz;
    public int zzlv = 0;

    static {
        zzry = zzeg.zzck() ? new zzey(0) : new zzer(0);
        zzrz = new zzeq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zza(byte b2) {
        return b2 & 255;
    }

    public static zzev zzaj(int i2) {
        return new zzev(i2);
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

    public static zzeo zzb(byte[] bArr, int i2, int i3) {
        zzb(i2, i2 + i3, bArr.length);
        return new zzex(zzry.zzd(i2, i3, bArr));
    }

    public static zzeo zzc(byte[] bArr, int i2, int i3) {
        return new zzes(bArr, i2, i3);
    }

    public static zzeo zze(byte[] bArr) {
        return new zzex(bArr);
    }

    public static zzeo zzl(String str) {
        return new zzex(str.getBytes(zzga.UTF_8));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZza = this.zzlv;
        if (iZza == 0) {
            int size = size();
            iZza = zza(size, size);
            if (iZza == 0) {
                iZza = 1;
            }
            this.zzlv = iZza;
        }
        return iZza;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzep(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int zza(int i2, int i3);

    public abstract String zza(Charset charset);

    public abstract void zza(int i2, byte[] bArr);

    public abstract void zza(zzfe zzfeVar) throws IOException;

    public abstract byte zzai(int i2);

    public abstract boolean zzdl();
}
