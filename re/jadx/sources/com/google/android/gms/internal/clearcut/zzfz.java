package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class zzfz {
    public volatile int zzrs = -1;

    public static final void zza(zzfz zzfzVar, byte[] bArr, int i2, int i3) {
        try {
            zzfs zzfsVarZzh = zzfs.zzh(bArr, 0, i3);
            zzfzVar.zza(zzfsVarZzh);
            ByteBuffer byteBuffer = zzfsVarZzh.zzgd;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e2) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e2);
        }
    }

    public final String toString() {
        return zzga.zza(this);
    }

    public void zza(zzfs zzfsVar) throws IOException {
    }

    public int zzen() {
        return 0;
    }

    @Override // 
    /* JADX INFO: renamed from: zzep, reason: merged with bridge method [inline-methods] */
    public zzfz clone() throws CloneNotSupportedException {
        return (zzfz) super.clone();
    }
}
