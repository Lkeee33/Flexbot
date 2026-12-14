package com.google.android.gms.internal.time;

import a.C0742g$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();
    public final zzg zza;
    public final zzg zzb;
    public final zzg zzc;
    public final zzg zzd;

    public zzm(zzg zzgVar, zzg zzgVar2, zzg zzgVar3, zzg zzgVar4) {
        if (zzgVar3.zza == 0 && zzgVar3.zzb == 0) {
            throw new IllegalArgumentException("deltaClock == 0");
        }
        if (zzgVar4.zza < 0) {
            throw new IllegalArgumentException("deltaClockError must not be negative");
        }
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zzgVar2);
        this.zzb = zzgVar2;
        this.zzc = zzgVar3;
        this.zzd = zzgVar4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzm.class == obj.getClass()) {
            zzm zzmVar = (zzm) obj;
            if (this.zza.equals(zzmVar.zza) && this.zzb.equals(zzmVar.zzb) && this.zzc.equals(zzmVar.zzc) && this.zzd.equals(zzmVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ParcelableClockAdjustmentPeriod{beginRelativePhysical=", strValueOf, ", durationPhysical=", strValueOf2, ", deltaClock="), String.valueOf(this.zzc), ", deltaClockError=", String.valueOf(this.zzd), VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzd, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
