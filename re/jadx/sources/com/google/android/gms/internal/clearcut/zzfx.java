package com.google.android.gms.internal.clearcut;

import com.amazon.rabbit.android.error.ErrorCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfx implements Cloneable {
    public Object value;
    public ArrayList zzrq = new ArrayList();

    public final Object clone() throws CloneNotSupportedException {
        Object objClone;
        zzfx zzfxVar = new zzfx();
        try {
            ArrayList arrayList = this.zzrq;
            if (arrayList == null) {
                zzfxVar.zzrq = null;
            } else {
                zzfxVar.zzrq.addAll(arrayList);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzfz) {
                    objClone = (zzfz) ((zzfz) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i2 = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzfxVar.value = bArr2;
                        while (i2 < bArr.length) {
                            bArr2[i2] = (byte[]) bArr[i2].clone();
                            i2++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof zzfz[]) {
                        zzfz[] zzfzVarArr = (zzfz[]) obj;
                        zzfz[] zzfzVarArr2 = new zzfz[zzfzVarArr.length];
                        zzfxVar.value = zzfzVarArr2;
                        while (i2 < zzfzVarArr.length) {
                            zzfzVarArr2[i2] = (zzfz) zzfzVarArr[i2].clone();
                            i2++;
                        }
                    }
                }
                zzfxVar.value = objClone;
                return zzfxVar;
            }
            return zzfxVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final boolean equals(Object obj) {
        ArrayList arrayList;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfx)) {
            return false;
        }
        zzfx zzfxVar = (zzfx) obj;
        if (this.value != null && zzfxVar.value != null) {
            throw null;
        }
        ArrayList arrayList2 = this.zzrq;
        if (arrayList2 != null && (arrayList = zzfxVar.zzrq) != null) {
            return arrayList2.equals(arrayList);
        }
        try {
            zzen();
            byte[] bArr = new byte[0];
            zzfs.zzg(bArr);
            zza();
            zzfxVar.zzen();
            byte[] bArr2 = new byte[0];
            zzfs.zzg(bArr2);
            zzfxVar.zza();
            return Arrays.equals(bArr, bArr2);
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final int hashCode() {
        try {
            zzen();
            byte[] bArr = new byte[0];
            zzfs.zzg(bArr);
            zza();
            return Arrays.hashCode(bArr) + ErrorCode.SYNC_EES;
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final void zza() throws IOException {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        Iterator it = this.zzrq.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }

    public final void zzen() {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        Iterator it = this.zzrq.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }
}
