package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class ApiMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiMetadata> CREATOR = zza.zza();

    @NonNull
    public static final ApiMetadata zza;
    private static final ApiMetadata zzb;

    @Nullable
    public final ComplianceOptions zzc;
    public final boolean zzd;
    public boolean zze;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static final class Builder {

        @Nullable
        public ComplianceOptions zza;
        public boolean zzc;
    }

    static {
        Builder builderNewBuilder = newBuilder();
        builderNewBuilder.getClass();
        ApiMetadata apiMetadata = new ApiMetadata(builderNewBuilder.zza, false);
        apiMetadata.zze = builderNewBuilder.zzc;
        zzb = apiMetadata;
        Builder builderNewBuilder2 = newBuilder();
        builderNewBuilder2.zzc = true;
        ApiMetadata apiMetadata2 = new ApiMetadata(builderNewBuilder2.zza, false);
        apiMetadata2.zze = builderNewBuilder2.zzc;
        zza = apiMetadata2;
    }

    public ApiMetadata(@Nullable ComplianceOptions complianceOptions, boolean z2) {
        this.zzc = complianceOptions;
        this.zzd = z2;
    }

    @NonNull
    public static final ApiMetadata fromComplianceOptions(@NonNull ComplianceOptions complianceOptions) {
        Builder builderNewBuilder = newBuilder();
        builderNewBuilder.zza = complianceOptions;
        ApiMetadata apiMetadata = new ApiMetadata(complianceOptions, false);
        apiMetadata.zze = builderNewBuilder.zzc;
        return apiMetadata;
    }

    @NonNull
    public static final ApiMetadata getEmptyInstance() {
        return zzb;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return Objects.equal(this.zzc, apiMetadata.zzc) && this.zze == apiMetadata.zze && this.zzd == apiMetadata.zzd;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzc, Boolean.valueOf(this.zze), Boolean.valueOf(this.zzd));
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        return MetricSchema$$ExternalSyntheticOutline1.m(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        if (this.zze) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zzc, i2, false);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
