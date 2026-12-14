package com.google.android.play.agesignals;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzj extends AgeSignalsResult {

    @Nullable
    public final Integer zza;

    @Nullable
    public final Integer zzb;

    @Nullable
    public final Integer zzc;

    @Nullable
    public final Date zzd;

    @Nullable
    public final String zze;

    public /* synthetic */ zzj(Integer num, String str, Integer num2, Integer num3, Date date) {
        this.zza = num;
        this.zzb = num2;
        this.zzc = num3;
        this.zzd = date;
        this.zze = str;
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult
    @Nullable
    public final Integer ageLower() {
        return this.zzb;
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult
    @Nullable
    public final Integer ageUpper() {
        return this.zzc;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AgeSignalsResult)) {
            return false;
        }
        AgeSignalsResult ageSignalsResult = (AgeSignalsResult) obj;
        Integer num = this.zza;
        if (num == null) {
            if (ageSignalsResult.userStatus() != null) {
                return false;
            }
        } else if (!num.equals(ageSignalsResult.userStatus())) {
            return false;
        }
        Integer num2 = this.zzb;
        if (num2 == null) {
            if (ageSignalsResult.ageLower() != null) {
                return false;
            }
        } else if (!num2.equals(ageSignalsResult.ageLower())) {
            return false;
        }
        Integer num3 = this.zzc;
        if (num3 == null) {
            if (ageSignalsResult.ageUpper() != null) {
                return false;
            }
        } else if (!num3.equals(ageSignalsResult.ageUpper())) {
            return false;
        }
        Date date = this.zzd;
        if (date == null) {
            if (ageSignalsResult.mostRecentApprovalDate() != null) {
                return false;
            }
        } else if (!date.equals(ageSignalsResult.mostRecentApprovalDate())) {
            return false;
        }
        String str = this.zze;
        if (str == null) {
            return ageSignalsResult.installId() == null;
        }
        return str.equals(ageSignalsResult.installId());
    }

    public final int hashCode() {
        Integer num = this.zza;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.zzb;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i2 = iHashCode ^ 1000003;
        Integer num3 = this.zzc;
        int iHashCode3 = ((((i2 * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        String str = this.zze;
        return iHashCode4 ^ (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult
    @Nullable
    public final String installId() {
        return this.zze;
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult
    @Nullable
    public final Date mostRecentApprovalDate() {
        return this.zzd;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        StringBuilder sb = new StringBuilder("AgeSignalsResult{userStatus=");
        sb.append(this.zza);
        sb.append(", ageLower=");
        sb.append(this.zzb);
        sb.append(", ageUpper=");
        TransportImpl$$ExternalSyntheticLambda0.m(this.zzc, ", mostRecentApprovalDate=", strValueOf, ", installId=", sb);
        return G$$ExternalSyntheticOutline0.m(sb, this.zze, VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult
    @Nullable
    public final Integer userStatus() {
        return this.zza;
    }
}
