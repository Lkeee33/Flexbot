package com.google.android.gms.internal.vision;

import com.amazon.rabbit.android.error.ErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class zzjv {
    public final int tag;
    public final byte[] zzse;

    public zzjv(int i2, byte[] bArr) {
        this.tag = i2;
        this.zzse = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjv)) {
            return false;
        }
        zzjv zzjvVar = (zzjv) obj;
        return this.tag == zzjvVar.tag && Arrays.equals(this.zzse, zzjvVar.zzse);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzse) + ((this.tag + ErrorCode.SYNC_EES) * 31);
    }
}
