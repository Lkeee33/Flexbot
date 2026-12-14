package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.VisibleForTesting;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes10.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzab();
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 102;
    public static final int PRIORITY_HIGH_ACCURACY = 100;
    public static final int PRIORITY_LOW_POWER = 104;
    public static final int PRIORITY_NO_POWER = 105;
    public int priority = 102;
    public long zzaw = 3600000;
    public long zzax = 600000;
    public boolean zzay = false;
    public long zzaf = Long.MAX_VALUE;
    public int zzx = Integer.MAX_VALUE;
    public float zzaz = 0.0f;
    public long zzba = 0;

    @VisibleForTesting
    public static LocationRequest create() {
        return new LocationRequest();
    }

    private static void zza(long j2) {
        if (j2 >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("invalid interval: ");
        sb.append(j2);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        if (this.priority != locationRequest.priority) {
            return false;
        }
        long j2 = this.zzaw;
        long j3 = locationRequest.zzaw;
        if (j2 != j3 || this.zzax != locationRequest.zzax || this.zzay != locationRequest.zzay || this.zzaf != locationRequest.zzaf || this.zzx != locationRequest.zzx || this.zzaz != locationRequest.zzaz) {
            return false;
        }
        long j4 = this.zzba;
        if (j4 >= j2) {
            j2 = j4;
        }
        long j5 = locationRequest.zzba;
        if (j5 >= j3) {
            j3 = j5;
        }
        return j2 == j3;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.priority), Long.valueOf(this.zzaw), Float.valueOf(this.zzaz), Long.valueOf(this.zzba));
    }

    public final void setFastestInterval(long j2) {
        zza(j2);
        this.zzay = true;
        this.zzax = j2;
    }

    public final void setInterval(long j2) {
        zza(j2);
        this.zzaw = j2;
        if (this.zzay) {
            return;
        }
        this.zzax = (long) (j2 / 6.0d);
    }

    public final String toString() {
        String str;
        int i2 = this.zzx;
        long j2 = this.zzba;
        StringBuilder sb = new StringBuilder("Request[");
        int i3 = this.priority;
        if (i3 == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i3 == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i3 != 104) {
            str = i3 != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb.append(str);
        if (this.priority != 105) {
            sb.append(" requested=");
            sb.append(this.zzaw);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.zzax);
        sb.append("ms");
        if (j2 > this.zzaw) {
            sb.append(" maxWait=");
            sb.append(j2);
            sb.append("ms");
        }
        if (this.zzaz > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.zzaz);
            sb.append("m");
        }
        long j3 = this.zzaf;
        if (j3 != Long.MAX_VALUE) {
            long jElapsedRealtime = j3 - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (i2 != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(i2);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.priority);
        SafeParcelWriter.writeLong(parcel, 2, this.zzaw);
        SafeParcelWriter.writeLong(parcel, 3, this.zzax);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzay);
        SafeParcelWriter.writeLong(parcel, 5, this.zzaf);
        SafeParcelWriter.writeInt(parcel, 6, this.zzx);
        SafeParcelWriter.writeFloat(parcel, 7, this.zzaz);
        SafeParcelWriter.writeLong(parcel, 8, this.zzba);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
