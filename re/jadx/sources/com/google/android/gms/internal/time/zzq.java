package com.google.android.gms.internal.time;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();
    public final zzg zza;
    public final zzi zzb;
    public final zzo zzc;
    public final List zzd;
    public final List zze;

    public zzq(zzg zzgVar, zzi zziVar, zzo zzoVar, ArrayList arrayList, ArrayList arrayList2) {
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zziVar);
        this.zzb = zziVar;
        Objects.requireNonNull(zzoVar);
        this.zzc = zzoVar;
        Objects.requireNonNull(arrayList);
        this.zzd = arrayList;
        Objects.requireNonNull(arrayList2);
        this.zze = arrayList2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.zza.equals(zzqVar.zza) && this.zzb.equals(zzqVar.zzb) && this.zzc.equals(zzqVar.zzc) && this.zzd.equals(zzqVar.zzd) && this.zze.equals(zzqVar.zze);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String strValueOf4 = String.valueOf(this.zzd);
        String strValueOf5 = String.valueOf(this.zze);
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TimeSignalResult{estimatedError=", strValueOf, ", currentTime=", strValueOf2, ", acquisitionTicks=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, strValueOf3, ", pastUnixEpochClockAdjustments=", strValueOf4, ", futureUnixEpochClockAdjustments=");
        return G$$ExternalSyntheticOutline0.m(sbM, strValueOf5, VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i2, false);
        SafeParcelWriter.writeTypedList(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeTypedList(parcel, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
