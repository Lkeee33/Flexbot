package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzjk {
    public final byte[] buffer;
    public final int zzada;
    public int zzadb;
    public zzez zzadd;
    public int zzsf;
    public int zzsl;
    public int zzsn;
    public int zzso = Integer.MAX_VALUE;
    public int zzadc = 0;

    public zzjk(byte[] bArr, int i2) {
        this.buffer = bArr;
        this.zzadb = i2;
        this.zzada = i2;
    }

    public static zzjk zzk(byte[] bArr, int i2, int i3) {
        return new zzjk(bArr, i3);
    }

    public final String readString() throws IOException {
        int iZzdt = zzdt();
        if (iZzdt < 0) {
            throw zzjs.zzhu();
        }
        int i2 = this.zzadb;
        int i3 = this.zzadc;
        if (iZzdt > i2 - i3) {
            throw zzjs.zzht();
        }
        String str = new String(this.buffer, i3, iZzdt, zzjr.UTF_8);
        this.zzadc += iZzdt;
        return str;
    }

    public final void zza(zzjt zzjtVar) throws IOException {
        int iZzdt = zzdt();
        int i2 = this.zzsf;
        if (i2 >= 64) {
            throw new zzjs("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        if (iZzdt < 0) {
            throw zzjs.zzhu();
        }
        int i3 = iZzdt + this.zzadc;
        int i4 = this.zzso;
        if (i3 > i4) {
            throw zzjs.zzht();
        }
        this.zzso = i3;
        int i5 = this.zzadb + this.zzsl;
        this.zzadb = i5;
        if (i5 > i3) {
            int i6 = i5 - i3;
            this.zzsl = i6;
            this.zzadb = i5 - i6;
        } else {
            this.zzsl = 0;
        }
        this.zzsf = i2 + 1;
        zzjtVar.zza(this);
        if (this.zzsn != 0) {
            throw new zzjs("Protocol message end-group tag did not match expected tag.");
        }
        this.zzsf--;
        this.zzso = i4;
        int i7 = this.zzadb + this.zzsl;
        this.zzadb = i7;
        if (i7 <= i4) {
            this.zzsl = 0;
            return;
        }
        int i8 = i7 - i4;
        this.zzsl = i8;
        this.zzadb = i7 - i8;
    }

    public final boolean zzal(int i2) throws IOException {
        int iZzdq;
        int i3 = i2 & 7;
        if (i3 == 0) {
            zzdt();
            return true;
        }
        if (i3 == 1) {
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            return true;
        }
        if (i3 == 2) {
            zzap(zzdt());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw new zzjs("Protocol message tag had invalid wire type.");
            }
            zzdv();
            return true;
        }
        do {
            iZzdq = zzdq();
            if (iZzdq == 0) {
                break;
            }
        } while (zzal(iZzdq));
        if (this.zzsn == (((i2 >>> 3) << 3) | 4)) {
            return true;
        }
        throw new zzjs("Protocol message end-group tag did not match expected tag.");
    }

    public final void zzap(int i2) throws IOException {
        if (i2 < 0) {
            throw zzjs.zzhu();
        }
        int i3 = this.zzadc;
        int i4 = i3 + i2;
        int i5 = this.zzso;
        if (i4 > i5) {
            zzap(i5 - i3);
            throw zzjs.zzht();
        }
        if (i2 > this.zzadb - i3) {
            throw zzjs.zzht();
        }
        this.zzadc = i3 + i2;
    }

    public final void zzbt(int i2) {
        zzw(i2, this.zzsn);
    }

    public final int zzdq() throws IOException {
        if (this.zzadc == this.zzadb) {
            this.zzsn = 0;
            return 0;
        }
        int iZzdt = zzdt();
        this.zzsn = iZzdt;
        if (iZzdt != 0) {
            return iZzdt;
        }
        throw new zzjs("Protocol message contained an invalid tag (zero).");
    }

    public final int zzdt() throws IOException {
        int i2;
        byte bZzdy = zzdy();
        if (bZzdy >= 0) {
            return bZzdy;
        }
        int i3 = bZzdy & 127;
        byte bZzdy2 = zzdy();
        if (bZzdy2 >= 0) {
            i2 = bZzdy2 << 7;
        } else {
            i3 |= (bZzdy2 & 127) << 7;
            byte bZzdy3 = zzdy();
            if (bZzdy3 >= 0) {
                i2 = bZzdy3 << 14;
            } else {
                i3 |= (bZzdy3 & 127) << 14;
                byte bZzdy4 = zzdy();
                if (bZzdy4 < 0) {
                    int i4 = i3 | ((bZzdy4 & 127) << 21);
                    byte bZzdy5 = zzdy();
                    int i5 = i4 | (bZzdy5 << 28);
                    if (bZzdy5 < 0) {
                        for (int i6 = 0; i6 < 5; i6++) {
                            if (zzdy() < 0) {
                            }
                        }
                        throw zzjs.zzhv();
                    }
                    return i5;
                }
                i2 = bZzdy4 << Ascii.NAK;
            }
        }
        return i2 | i3;
    }

    public final long zzdu() throws IOException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bZzdy = zzdy();
            j2 |= ((long) (bZzdy & 127)) << i2;
            if ((bZzdy & 128) == 0) {
                return j2;
            }
        }
        throw zzjs.zzhv();
    }

    public final int zzdv() throws IOException {
        byte bZzdy = zzdy();
        byte bZzdy2 = zzdy();
        byte bZzdy3 = zzdy();
        return ((zzdy() & 255) << 24) | (bZzdy & 255) | ((bZzdy2 & 255) << 8) | ((bZzdy3 & 255) << 16);
    }

    public final byte zzdy() throws IOException {
        int i2 = this.zzadc;
        if (i2 == this.zzadb) {
            throw zzjs.zzht();
        }
        this.zzadc = i2 + 1;
        return this.buffer[i2];
    }

    public final void zzw(int i2, int i3) {
        if (i2 > this.zzadc) {
            throw new IllegalArgumentException(zzaz$$ExternalSyntheticOutline0.m("Position ", 50, i2, this.zzadc, " is beyond current "));
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(zzbe$$ExternalSyntheticOutline0.m(24, i2, "Bad position "));
        }
        this.zzadc = i2;
        this.zzsn = i3;
    }
}
