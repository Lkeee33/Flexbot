package com.google.android.play.core.splitcompat;

import a.Q$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import java.io.File;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzb extends zzt {
    public final File zza;
    public final String zzb;

    public zzb(File file, String str) {
        this.zza = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzt)) {
            return false;
        }
        zzt zztVar = (zzt) obj;
        return this.zza.equals(zztVar.zza()) && this.zzb.equals(zztVar.zzb());
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ ((this.zza.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SplitFileInfo{splitFile=", this.zza.toString(), ", splitId=", this.zzb, VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    @NonNull
    public final File zza() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    @NonNull
    public final String zzb() {
        return this.zzb;
    }
}
