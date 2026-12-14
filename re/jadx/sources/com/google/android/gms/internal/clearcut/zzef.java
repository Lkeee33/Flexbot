package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public interface zzef<T> {
    boolean equals(zzcg zzcgVar, zzcg zzcgVar2);

    int hashCode(zzcg zzcgVar);

    T newInstance();

    void zza(T t2, zzfr zzfrVar) throws IOException;

    void zza(T t2, byte[] bArr, int i2, int i3, zzay zzayVar) throws IOException;

    void zzc(zzcg zzcgVar, zzcg zzcgVar2);

    void zzc(T t2);

    int zzm(zzas zzasVar);

    boolean zzo(T t2);
}
