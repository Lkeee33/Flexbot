package com.google.android.gms.internal.vision;

import com.amazon.rabbit.android.error.ErrorCode;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class zzjq implements Cloneable {
    public Object value;
    public ArrayList zzadn = new ArrayList();

    public final Object clone() throws CloneNotSupportedException {
        zzjq zzjqVar = new zzjq();
        try {
            ArrayList arrayList = this.zzadn;
            if (arrayList == null) {
                zzjqVar.zzadn = null;
            } else {
                zzjqVar.zzadn.addAll(arrayList);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzjt) {
                    zzjqVar.value = (zzjt) ((zzjt) obj).clone();
                    return zzjqVar;
                }
                if (obj instanceof byte[]) {
                    zzjqVar.value = ((byte[]) obj).clone();
                    return zzjqVar;
                }
                int i2 = 0;
                if (obj instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) obj;
                    byte[][] bArr2 = new byte[bArr.length][];
                    zzjqVar.value = bArr2;
                    while (i2 < bArr.length) {
                        bArr2[i2] = (byte[]) bArr[i2].clone();
                        i2++;
                    }
                } else {
                    if (obj instanceof boolean[]) {
                        zzjqVar.value = ((boolean[]) obj).clone();
                        return zzjqVar;
                    }
                    if (obj instanceof int[]) {
                        zzjqVar.value = ((int[]) obj).clone();
                        return zzjqVar;
                    }
                    if (obj instanceof long[]) {
                        zzjqVar.value = ((long[]) obj).clone();
                        return zzjqVar;
                    }
                    if (obj instanceof float[]) {
                        zzjqVar.value = ((float[]) obj).clone();
                        return zzjqVar;
                    }
                    if (obj instanceof double[]) {
                        zzjqVar.value = ((double[]) obj).clone();
                        return zzjqVar;
                    }
                    if (obj instanceof zzjt[]) {
                        zzjt[] zzjtVarArr = (zzjt[]) obj;
                        zzjt[] zzjtVarArr2 = new zzjt[zzjtVarArr.length];
                        zzjqVar.value = zzjtVarArr2;
                        while (i2 < zzjtVarArr.length) {
                            zzjtVarArr2[i2] = (zzjt) zzjtVarArr[i2].clone();
                            i2++;
                        }
                    }
                }
            }
            return zzjqVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final boolean equals(Object obj) {
        ArrayList arrayList;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjq)) {
            return false;
        }
        zzjq zzjqVar = (zzjq) obj;
        if (this.value != null && zzjqVar.value != null) {
            throw null;
        }
        ArrayList arrayList2 = this.zzadn;
        if (arrayList2 != null && (arrayList = zzjqVar.zzadn) != null) {
            return arrayList2.equals(arrayList);
        }
        try {
            byte[] bArr = new byte[zzt()];
            zza(zzjl.zzk(bArr));
            byte[] bArr2 = new byte[zzjqVar.zzt()];
            zzjqVar.zza(zzjl.zzk(bArr2));
            return Arrays.equals(bArr, bArr2);
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final int hashCode() {
        try {
            byte[] bArr = new byte[zzt()];
            zza(zzjl.zzk(bArr));
            return Arrays.hashCode(bArr) + ErrorCode.SYNC_EES;
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final void zza(zzjl zzjlVar) throws IOException {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        for (zzjv zzjvVar : this.zzadn) {
            zzjlVar.zzbv(zzjvVar.tag);
            byte[] bArr = zzjvVar.zzse;
            int length = bArr.length;
            ByteBuffer byteBuffer = zzjlVar.zzsw;
            if (byteBuffer.remaining() < length) {
                throw new zzjm(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(bArr, 0, length);
        }
    }

    public final int zzt() {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        int iZzbd = 0;
        for (zzjv zzjvVar : this.zzadn) {
            iZzbd += zzjl.zzbd(zzjvVar.tag) + zzjvVar.zzse.length;
        }
        return iZzbd;
    }
}
