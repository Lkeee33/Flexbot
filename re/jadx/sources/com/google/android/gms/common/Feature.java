package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new zzb();
    public final String zza;

    @Deprecated
    public final int zzb;
    public final long zzc;
    public final boolean zzd;

    public Feature(@NonNull String str, long j2) {
        this(false, -1, j2, str);
    }

    public Feature(boolean z2, int i2, long j2, @NonNull String str) {
        this.zza = str;
        this.zzb = i2;
        this.zzc = j2;
        this.zzd = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (Objects.equal(this.zza, feature.zza) && getVersion() == feature.getVersion() && this.zzd == feature.zzd) {
                return true;
            }
        }
        return false;
    }

    public final long getVersion() {
        long j2 = this.zzc;
        return j2 == -1 ? this.zzb : j2;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, Long.valueOf(getVersion()), Boolean.valueOf(this.zzd));
    }

    @NonNull
    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add(this.zza, "name");
        stringHelper.add(Long.valueOf(getVersion()), "version");
        stringHelper.add(Boolean.valueOf(this.zzd), "is_fully_rolled_out");
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeLong(parcel, 3, getVersion());
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
