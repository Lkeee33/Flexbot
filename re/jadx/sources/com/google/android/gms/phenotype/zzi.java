package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class zzi extends AbstractSafeParcelable implements Comparable<zzi> {
    public static final Parcelable.Creator<zzi> CREATOR = new zzk();
    private static final Comparator<zzi> zzai = new zzj();
    public final String name;
    public final long zzab;
    public final boolean zzac;
    public final double zzad;
    public final String zzae;
    public final byte[] zzaf;
    public final int zzag;
    public final int zzah;

    public zzi(String str, long j2, boolean z2, double d2, String str2, byte[] bArr, int i2, int i3) {
        this.name = str;
        this.zzab = j2;
        this.zzac = z2;
        this.zzad = d2;
        this.zzae = str2;
        this.zzaf = bArr;
        this.zzag = i2;
        this.zzah = i3;
    }

    private static int compare(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzi zziVar) {
        zzi zziVar2 = zziVar;
        String str = zziVar2.name;
        byte[] bArr = zziVar2.zzaf;
        int iCompareTo = this.name.compareTo(str);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = zziVar2.zzag;
        int i3 = this.zzag;
        int iCompare = compare(i3, i2);
        if (iCompare != 0) {
            return iCompare;
        }
        if (i3 == 1) {
            long j2 = this.zzab;
            long j3 = zziVar2.zzab;
            if (j2 < j3) {
                return -1;
            }
            return j2 == j3 ? 0 : 1;
        }
        if (i3 == 2) {
            boolean z2 = zziVar2.zzac;
            boolean z3 = this.zzac;
            if (z3 == z2) {
                return 0;
            }
            return z3 ? 1 : -1;
        }
        if (i3 == 3) {
            return Double.compare(this.zzad, zziVar2.zzad);
        }
        if (i3 == 4) {
            String str2 = zziVar2.zzae;
            String str3 = this.zzae;
            if (str3 == str2) {
                return 0;
            }
            if (str3 == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str3.compareTo(str2);
        }
        if (i3 != 5) {
            throw new AssertionError(zzbe$$ExternalSyntheticOutline0.m(31, i3, "Invalid enum value: "));
        }
        byte[] bArr2 = this.zzaf;
        if (bArr2 == bArr) {
            return 0;
        }
        if (bArr2 == null) {
            return -1;
        }
        if (bArr == null) {
            return 1;
        }
        for (int i4 = 0; i4 < Math.min(bArr2.length, bArr.length); i4++) {
            int i5 = bArr2[i4] - bArr[i4];
            if (i5 != 0) {
                return i5;
            }
        }
        return compare(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzi) {
            zzi zziVar = (zzi) obj;
            if (zzn.equals(this.name, zziVar.name)) {
                int i2 = zziVar.zzag;
                int i3 = this.zzag;
                if (i3 == i2 && this.zzah == zziVar.zzah) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            return this.zzac == zziVar.zzac;
                        }
                        if (i3 == 3) {
                            return this.zzad == zziVar.zzad;
                        }
                        if (i3 == 4) {
                            return zzn.equals(this.zzae, zziVar.zzae);
                        }
                        if (i3 == 5) {
                            return Arrays.equals(this.zzaf, zziVar.zzaf);
                        }
                        throw new AssertionError(zzbe$$ExternalSyntheticOutline0.m(31, i3, "Invalid enum value: "));
                    }
                    if (this.zzab == zziVar.zzab) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String toString() {
        String strEncodeToString;
        StringBuilder sb = new StringBuilder("Flag(");
        String str = this.name;
        sb.append(str);
        sb.append(", ");
        int i2 = this.zzag;
        if (i2 == 1) {
            sb.append(this.zzab);
        } else if (i2 == 2) {
            sb.append(this.zzac);
        } else if (i2 != 3) {
            if (i2 == 4) {
                sb.append("'");
                strEncodeToString = this.zzae;
            } else {
                if (i2 != 5) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 27);
                    sb2.append("Invalid type: ");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(i2);
                    throw new AssertionError(sb2.toString());
                }
                byte[] bArr = this.zzaf;
                if (bArr == null) {
                    sb.append("null");
                } else {
                    sb.append("'");
                    strEncodeToString = Base64.encodeToString(bArr, 3);
                }
            }
            sb.append(strEncodeToString);
            sb.append("'");
        } else {
            sb.append(this.zzad);
        }
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.zzah, sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzab);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzac);
        SafeParcelWriter.writeDouble(parcel, 5, this.zzad);
        SafeParcelWriter.writeString(parcel, 6, this.zzae, false);
        SafeParcelWriter.writeByteArray(parcel, 7, this.zzaf, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zzag);
        SafeParcelWriter.writeInt(parcel, 9, this.zzah);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
