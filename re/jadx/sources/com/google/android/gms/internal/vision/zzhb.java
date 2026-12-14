package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzhb implements zzha {
    @Override // com.google.android.gms.internal.vision.zzha
    public final zzgz zzb(Object obj, Object obj2) {
        zzgz zzgzVarZzfz = (zzgz) obj;
        zzgz zzgzVar = (zzgz) obj2;
        if (!zzgzVar.isEmpty()) {
            if (!zzgzVarZzfz.zzrl) {
                zzgzVarZzfz = zzgzVarZzfz.zzfz();
            }
            zzgzVarZzfz.zzga();
            if (!zzgzVar.isEmpty()) {
                zzgzVarZzfz.putAll(zzgzVar);
            }
        }
        return zzgzVarZzfz;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final void zzb(Object obj) {
        zzgz zzgzVar = (zzgz) obj;
        if (zzgzVar.isEmpty()) {
            return;
        }
        Iterator it = zzgzVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final zzgz zzj(Object obj) {
        return (zzgz) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final zzgz zzk(Object obj) {
        return (zzgz) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final boolean zzl(Object obj) {
        return !((zzgz) obj).zzrl;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final Object zzm(Object obj) {
        ((zzgz) obj).zzrl = false;
        return obj;
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final zzgz zzn() {
        return zzgz.zzfy().zzfz();
    }

    @Override // com.google.android.gms.internal.vision.zzha
    public final void zzo() {
        throw new NoSuchMethodError();
    }
}
