package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzn {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final boolean zze;

    public zzn(String str, boolean z2) {
        Preconditions.checkNotEmpty(str);
        this.zza = str;
        Preconditions.checkNotEmpty("com.google.android.gms");
        this.zzb = "com.google.android.gms";
        this.zze = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzn)) {
            return false;
        }
        zzn zznVar = (zzn) obj;
        return Objects.equal(this.zza, zznVar.zza) && Objects.equal(this.zzb, zznVar.zzb) && Objects.equal(null, null) && this.zze == zznVar.zze;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null, 4225, Boolean.valueOf(this.zze));
    }

    public final String toString() {
        String str = this.zza;
        if (str != null) {
            return str;
        }
        Preconditions.checkNotNull(null);
        throw null;
    }
}
