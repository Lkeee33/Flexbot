package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzjn;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzjn<M extends zzjn<M>> extends zzjt {
    public zzjp zzadg;

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzjn zzjnVar = (zzjn) super.clone();
        zzjr.zza(this, zzjnVar);
        return zzjnVar;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public void zza(zzjl zzjlVar) throws IOException {
        if (this.zzadg == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            zzjp zzjpVar = this.zzadg;
            if (i2 >= zzjpVar.mSize) {
                return;
            }
            zzjpVar.zzadl[i2].zza(zzjlVar);
            i2++;
        }
    }

    public final boolean zza(zzjk zzjkVar, int i2) throws IOException {
        byte[] bArr;
        zzjq zzjqVarZzbw;
        int i3 = zzjkVar.zzadc;
        if (!zzjkVar.zzal(i2)) {
            return false;
        }
        int i4 = i2 >>> 3;
        int i5 = zzjkVar.zzadc - i3;
        if (i5 == 0) {
            bArr = zzjw.zzaea;
        } else {
            byte[] bArr2 = new byte[i5];
            System.arraycopy(zzjkVar.buffer, i3, bArr2, 0, i5);
            bArr = bArr2;
        }
        zzjv zzjvVar = new zzjv(i2, bArr);
        zzjp zzjpVar = this.zzadg;
        if (zzjpVar == null) {
            this.zzadg = new zzjp();
            zzjqVarZzbw = null;
        } else {
            zzjqVarZzbw = zzjpVar.zzbw(i4);
        }
        if (zzjqVarZzbw == null) {
            zzjqVarZzbw = new zzjq();
            this.zzadg.zza(i4, zzjqVarZzbw);
        }
        ArrayList arrayList = zzjqVarZzbw.zzadn;
        if (arrayList != null) {
            arrayList.add(zzjvVar);
            return true;
        }
        Object obj = zzjqVarZzbw.value;
        if (!(obj instanceof zzjt)) {
            if (obj instanceof zzjt[]) {
                Collections.singletonList(zzjvVar);
                throw new NoSuchMethodError();
            }
            Collections.singletonList(zzjvVar);
            throw new NoSuchMethodError();
        }
        zzjk zzjkVarZzk = zzjk.zzk(bArr, 0, bArr.length);
        int iZzdt = zzjkVarZzk.zzdt();
        if (iZzdt != bArr.length - zzjl.zzaw(iZzdt)) {
            throw zzjs.zzht();
        }
        zzjqVarZzbw.value = ((zzjt) zzjqVarZzbw.value).zza(zzjkVarZzk);
        zzjqVarZzbw.zzadn = null;
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    /* JADX INFO: renamed from: zzhr */
    public final /* synthetic */ zzjt clone() throws CloneNotSupportedException {
        return (zzjn) clone();
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public int zzt() {
        int i2 = 0;
        if (this.zzadg == null) {
            return 0;
        }
        int iZzt = 0;
        while (true) {
            zzjp zzjpVar = this.zzadg;
            if (i2 >= zzjpVar.mSize) {
                return iZzt;
            }
            iZzt += zzjpVar.zzadl[i2].zzt();
            i2++;
        }
    }
}
