package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzn implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        zzg zzgVar = null;
        zzg zzgVar2 = null;
        zzg zzgVar3 = null;
        zzg zzgVar4 = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                zzgVar = (zzg) SafeParcelReader.createParcelable(parcel, header, zzg.CREATOR);
            } else if (fieldId == 2) {
                zzgVar2 = (zzg) SafeParcelReader.createParcelable(parcel, header, zzg.CREATOR);
            } else if (fieldId == 3) {
                zzgVar3 = (zzg) SafeParcelReader.createParcelable(parcel, header, zzg.CREATOR);
            } else if (fieldId != 4) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                zzgVar4 = (zzg) SafeParcelReader.createParcelable(parcel, header, zzg.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzm(zzgVar, zzgVar2, zzgVar3, zzgVar4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzm[i2];
    }
}
