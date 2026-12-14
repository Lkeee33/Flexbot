package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgw implements zzhe {
    public zzhe[] zzyu;

    @Override // com.google.android.gms.internal.vision.zzhe
    public final boolean zzb(Class<?> cls) {
        for (zzhe zzheVar : this.zzyu) {
            if (zzheVar.zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzhe
    public final zzhd zzc(Class<?> cls) {
        for (zzhe zzheVar : this.zzyu) {
            if (zzheVar.zzb(cls)) {
                return zzheVar.zzc(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
