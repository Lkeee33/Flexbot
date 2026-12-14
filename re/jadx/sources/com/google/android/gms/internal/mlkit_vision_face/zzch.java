package com.google.android.gms.internal.mlkit_vision_face;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzch extends zzbp {
    static final zzbp zza = new zzch(new Object[0], 0);
    public final transient Object[] zzb;
    public final transient int zzc;

    public zzch(Object[] objArr, int i2) {
        this.zzb = objArr;
        this.zzc = i2;
    }

    public static zzch zzg(int i2, Object[] objArr, zzbo zzboVar) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        zzau.zzb(obj, obj2);
        return new zzch(objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbp, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null && this.zzc == 1) {
            Object[] objArr = this.zzb;
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbp
    public final zzcg zza() {
        return new zzcg(this.zzb, 1, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbp
    public final zzce zzd() {
        return new zzce(this, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbp
    public final zzcf zze() {
        return new zzcf(this, new zzcg(this.zzb, 0, this.zzc));
    }
}
