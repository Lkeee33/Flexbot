package com.google.android.gms.vision.barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes10.dex */
public final class zzg implements Parcelable.Creator<Barcode.DriverLicense> {
    @Override // android.os.Parcelable.Creator
    public final Barcode.DriverLicense createFromParcel(Parcel parcel) {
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
        Barcode.DriverLicense driverLicense = new Barcode.DriverLicense();
        driverLicense.documentType = strCreateString;
        driverLicense.firstName = strCreateString3;
        driverLicense.middleName = strCreateString4;
        driverLicense.lastName = strCreateString5;
        driverLicense.gender = strCreateString6;
        driverLicense.addressStreet = strCreateString7;
        driverLicense.addressCity = strCreateString8;
        driverLicense.addressState = strCreateString9;
        driverLicense.addressZip = strCreateString10;
        driverLicense.licenseNumber = strCreateString11;
        driverLicense.issueDate = strCreateString12;
        driverLicense.expiryDate = strCreateString13;
        driverLicense.birthDate = strCreateString14;
        driverLicense.issuingCountry = strCreateString2;
        return driverLicense;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Barcode.DriverLicense[] newArray(int i2) {
        return new Barcode.DriverLicense[i2];
    }
}
