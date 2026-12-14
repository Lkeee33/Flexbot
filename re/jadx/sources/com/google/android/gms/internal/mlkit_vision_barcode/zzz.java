package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        String strCreateString7 = null;
        String strCreateString8 = null;
        String strCreateString9 = null;
        String strCreateString10 = null;
        String strCreateString11 = null;
        String strCreateString12 = null;
        String strCreateString13 = null;
        String strCreateString14 = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 3:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 4:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
                case 7:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    break;
                case 8:
                    strCreateString8 = SafeParcelReader.createString(parcel, header);
                    break;
                case 9:
                    strCreateString9 = SafeParcelReader.createString(parcel, header);
                    break;
                case 10:
                    strCreateString10 = SafeParcelReader.createString(parcel, header);
                    break;
                case 11:
                    strCreateString11 = SafeParcelReader.createString(parcel, header);
                    break;
                case 12:
                    strCreateString12 = SafeParcelReader.createString(parcel, header);
                    break;
                case 13:
                    strCreateString13 = SafeParcelReader.createString(parcel, header);
                    break;
                case 14:
                    strCreateString14 = SafeParcelReader.createString(parcel, header);
                    break;
                case 15:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        zzm zzmVar = new zzm();
        zzmVar.zza = strCreateString;
        zzmVar.zzb = strCreateString3;
        zzmVar.zzc = strCreateString4;
        zzmVar.zzd = strCreateString5;
        zzmVar.zze = strCreateString6;
        zzmVar.zzf = strCreateString7;
        zzmVar.zzg = strCreateString8;
        zzmVar.zzh = strCreateString9;
        zzmVar.zzi = strCreateString10;
        zzmVar.zzj = strCreateString11;
        zzmVar.zzk = strCreateString12;
        zzmVar.zzl = strCreateString13;
        zzmVar.zzm = strCreateString14;
        zzmVar.zzn = strCreateString2;
        return zzmVar;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new zzm[i2];
    }
}
