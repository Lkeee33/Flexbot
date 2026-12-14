package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzjt {
    public volatile int zzadp = -1;

    public static final <T extends zzjt> T zza(T t2, byte[] bArr) throws zzjs {
        return (T) zzb(t2, bArr, 0, bArr.length);
    }

    public static final void zza(zzjt zzjtVar, byte[] bArr, int i2, int i3) {
        try {
            zzjl zzjlVarZzl = zzjl.zzl(bArr, 0, i3);
            zzjtVar.zza(zzjlVarZzl);
            ByteBuffer byteBuffer = zzjlVarZzl.zzsw;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e2) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e2);
        }
    }

    private static final <T extends zzjt> T zzb(T t2, byte[] bArr, int i2, int i3) throws zzjs {
        try {
            zzjk zzjkVarZzk = zzjk.zzk(bArr, 0, i3);
            t2.zza(zzjkVarZzk);
            if (zzjkVarZzk.zzsn == 0) {
                return t2;
            }
            throw new zzjs("Protocol message end-group tag did not match expected tag.");
        } catch (zzjs e2) {
            throw e2;
        } catch (IOException e3) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e3);
        }
    }

    public final String toString() {
        return zzju.zzb(this);
    }

    public abstract zzjt zza(zzjk zzjkVar) throws IOException;

    public void zza(zzjl zzjlVar) throws IOException {
    }

    @Override // 
    /* JADX INFO: renamed from: zzhr, reason: merged with bridge method [inline-methods] */
    public zzjt clone() throws CloneNotSupportedException {
        return (zzjt) super.clone();
    }

    public int zzt() {
        return 0;
    }
}
