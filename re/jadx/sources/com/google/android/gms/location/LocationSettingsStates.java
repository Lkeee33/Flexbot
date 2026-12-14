package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: loaded from: classes10.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new zzai();
    public final boolean zzbn;
    public final boolean zzbo;
    public final boolean zzbp;
    public final boolean zzbq;
    public final boolean zzbr;
    public final boolean zzbs;

    public LocationSettingsStates(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.zzbn = z2;
        this.zzbo = z3;
        this.zzbp = z4;
        this.zzbq = z5;
        this.zzbr = z6;
        this.zzbs = z7;
    }

    public static LocationSettingsStates fromIntent(Intent intent) {
        return (LocationSettingsStates) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.android.gms.location.LOCATION_SETTINGS_STATES", CREATOR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, this.zzbn);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzbo);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzbp);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzbq);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzbr);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zzbs);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
