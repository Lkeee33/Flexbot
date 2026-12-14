package com.google.android.play.core.splitinstall.internal;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzo extends zzp {
    public final int zza;
    public final long zzb;

    public zzo(int i2, long j2) {
        this.zza = i2;
        this.zzb = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp zzpVar = (zzp) obj;
        return this.zza == zzpVar.zza() && this.zzb == zzpVar.zzb();
    }

    public final int hashCode() {
        int i2 = this.zza ^ 1000003;
        long j2 = this.zzb;
        return ((int) ((j2 >>> 32) ^ j2)) ^ (i2 * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.zza + ", eventTimestamp=" + this.zzb + VectorFormat.DEFAULT_SUFFIX;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final long zzb() {
        return this.zzb;
    }
}
