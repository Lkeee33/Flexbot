package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {
    public final int zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final PendingIntent zzc;

    @Nullable
    public final ConnectionResult zzd;

    @NonNull
    public static final Status RESULT_SUCCESS_CACHE = new Status(-1, null, null, null);

    @NonNull
    public static final Status RESULT_SUCCESS = new Status(0, null, null, null);

    @NonNull
    public static final Status RESULT_INTERRUPTED = new Status(14, null, null, null);

    @NonNull
    public static final Status RESULT_INTERNAL_ERROR = new Status(8, null, null, null);

    @NonNull
    public static final Status RESULT_TIMEOUT = new Status(15, null, null, null);

    @NonNull
    public static final Status RESULT_CANCELED = new Status(16, null, null, null);

    @NonNull
    public static final Status RESULT_API_NOT_CONNECTED = new Status(17, null, null, null);

    @NonNull
    public static final Status RESULT_DEAD_CLIENT = new Status(18, null, null, null);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new zze();

    public Status(int i2, @Nullable String str, @Nullable PendingIntent pendingIntent, @Nullable ConnectionResult connectionResult) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = pendingIntent;
        this.zzd = connectionResult;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.zza == status.zza && Objects.equal(this.zzb, status.zzb) && Objects.equal(this.zzc, status.zzc) && Objects.equal(this.zzd, status.zzd);
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public final Status getStatus() {
        return this;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd);
    }

    @NonNull
    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        String statusCodeString = this.zzb;
        if (statusCodeString == null) {
            statusCodeString = CommonStatusCodes.getStatusCodeString(this.zza);
        }
        stringHelper.add(statusCodeString, "statusCode");
        stringHelper.add(this.zzc, "resolution");
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzd, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
