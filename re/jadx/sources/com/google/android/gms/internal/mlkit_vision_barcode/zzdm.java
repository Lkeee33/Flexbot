package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzdm extends zzcv {
    public final transient zzdp zza;
    public final transient Object[] zzb;
    public final transient int zzc = 1;

    public zzdm(zzdp zzdpVar, Object[] objArr) {
        this.zza = zzdpVar;
        this.zzb = objArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.zza.get(key));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcv, com.google.android.gms.internal.mlkit_vision_barcode.zzcn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzcs zzdlVar = super.zza;
        if (zzdlVar == null) {
            zzdlVar = new zzdl(this);
            super.zza = zzdlVar;
        }
        return zzdlVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn
    public final int zza(Object[] objArr, int i2) {
        zzcs zzdlVar = super.zza;
        if (zzdlVar == null) {
            zzdlVar = new zzdl(this);
            super.zza = zzdlVar;
        }
        return zzdlVar.zza(objArr, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn
    /* JADX INFO: renamed from: zzd */
    public final zzdv iterator() {
        zzcs zzdlVar = super.zza;
        if (zzdlVar == null) {
            zzdlVar = new zzdl(this);
            super.zza = zzdlVar;
        }
        return zzdlVar.listIterator(0);
    }
}
