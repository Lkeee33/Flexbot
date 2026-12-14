package com.google.android.gms.internal.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes10.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new zzao();
    public final float zzdo;
    public final String zzex;
    public final zzy zzfd;
    public final zzy zzfe;
    public final String zzfg;
    public final zzai[] zzfm;
    public final boolean zzfn;

    public zzan(zzai[] zzaiVarArr, zzy zzyVar, zzy zzyVar2, String str, float f2, String str2, boolean z2) {
        this.zzfm = zzaiVarArr;
        this.zzfd = zzyVar;
        this.zzfe = zzyVar2;
        this.zzfg = str;
        this.zzdo = f2;
        this.zzex = str2;
        this.zzfn = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.zzfm, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzfd, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzfe, i2, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzfg, false);
        SafeParcelWriter.writeFloat(parcel, 6, this.zzdo);
        SafeParcelWriter.writeString(parcel, 7, this.zzex, false);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzfn);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
