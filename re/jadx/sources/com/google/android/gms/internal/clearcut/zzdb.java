package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public final class zzdb extends zzcy {
    private zzdb() {
        super(0);
    }

    public /* synthetic */ zzdb(int i2) {
        this();
    }

    private static <E> zzcn<E> zzc(Object obj, long j2) {
        return (zzcn) zzfd.zzo(obj, j2);
    }

    @Override // com.google.android.gms.internal.clearcut.zzcy
    public final void zza(long j2, Object obj) {
        zzc(obj, j2).zzv();
    }

    @Override // com.google.android.gms.internal.clearcut.zzcy
    public final void zza(long j2, Object obj, Object obj2) {
        zzcn zzcnVarZzc = zzc(obj, j2);
        zzcn zzcnVarZzc2 = zzc(obj2, j2);
        int size = zzcnVarZzc.size();
        int size2 = zzcnVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzcnVarZzc.zzu()) {
                zzcnVarZzc = zzcnVarZzc.zzi(size2 + size);
            }
            zzcnVarZzc.addAll(zzcnVarZzc2);
        }
        if (size > 0) {
            zzcnVarZzc2 = zzcnVarZzc;
        }
        zzfd.zza(obj, j2, zzcnVarZzc2);
    }
}
