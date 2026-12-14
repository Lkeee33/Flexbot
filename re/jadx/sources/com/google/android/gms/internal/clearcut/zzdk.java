package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzdk implements zzdj {
    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final zzdi zzb(Object obj, Object obj2) {
        zzdi zzdiVarZzca = (zzdi) obj;
        zzdi zzdiVar = (zzdi) obj2;
        if (!zzdiVar.isEmpty()) {
            if (!zzdiVarZzca.zzfa) {
                zzdiVarZzca = zzdiVarZzca.zzca();
            }
            zzdiVarZzca.zzcb();
            if (!zzdiVar.isEmpty()) {
                zzdiVarZzca.putAll(zzdiVar);
            }
        }
        return zzdiVarZzca;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final void zzb(Object obj) {
        zzdi zzdiVar = (zzdi) obj;
        if (zzdiVar.isEmpty()) {
            return;
        }
        Iterator it = zzdiVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final zzdi zzg(Object obj) {
        return (zzdi) obj;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final zzdi zzh(Object obj) {
        return (zzdi) obj;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final boolean zzi(Object obj) {
        return !((zzdi) obj).zzfa;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final Object zzj(Object obj) {
        ((zzdi) obj).zzfa = false;
        return obj;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final zzdi zzk() {
        return zzdi.zzbz().zzca();
    }

    @Override // com.google.android.gms.internal.clearcut.zzdj
    public final void zzl() {
        throw new NoSuchMethodError();
    }
}
