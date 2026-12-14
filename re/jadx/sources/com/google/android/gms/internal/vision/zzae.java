package com.google.android.gms.internal.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes10.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzaf();
    public final float zzdo;
    public final String zzex;
    public final zzan[] zzfc;
    public final zzy zzfd;
    public final zzy zzfe;
    public final zzy zzff;
    public final String zzfg;
    public final int zzfh;
    public final boolean zzfi;
    public final int zzfj;
    public final int zzfk;

    public zzae(zzan[] zzanVarArr, zzy zzyVar, zzy zzyVar2, zzy zzyVar3, String str, float f2, String str2, int i2, boolean z2, int i3, int i4) {
        this.zzfc = zzanVarArr;
        this.zzfd = zzyVar;
        this.zzfe = zzyVar2;
        this.zzff = zzyVar3;
        this.zzfg = str;
        this.zzdo = f2;
        this.zzex = str2;
        this.zzfh = i2;
        this.zzfi = z2;
        this.zzfj = i3;
        this.zzfk = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.zzfc, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzfd, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzfe, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzff, i2, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzfg, false);
        SafeParcelWriter.writeFloat(parcel, 7, this.zzdo);
        SafeParcelWriter.writeString(parcel, 8, this.zzex, false);
        SafeParcelWriter.writeInt(parcel, 9, this.zzfh);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzfi);
        SafeParcelWriter.writeInt(parcel, 11, this.zzfj);
        SafeParcelWriter.writeInt(parcel, 12, this.zzfk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
