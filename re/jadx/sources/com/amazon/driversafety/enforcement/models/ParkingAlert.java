package com.amazon.driversafety.enforcement.models;

import a.F$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParkingAlert.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0007J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/ParkingAlert;", "Landroid/os/Parcelable;", "type", "Lcom/amazon/driversafety/enforcement/models/PPSType;", "occurrenceTime", "", "remoteOverrideDuration", "", "<init>", "(Lcom/amazon/driversafety/enforcement/models/PPSType;JLjava/lang/Integer;)V", "getType", "()Lcom/amazon/driversafety/enforcement/models/PPSType;", "getOccurrenceTime", "()J", "getRemoteOverrideDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/amazon/driversafety/enforcement/models/PPSType;JLjava/lang/Integer;)Lcom/amazon/driversafety/enforcement/models/ParkingAlert;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParkingAlert implements Parcelable {
    public static final Parcelable.Creator<ParkingAlert> CREATOR = new Creator();
    private final long occurrenceTime;
    private final Integer remoteOverrideDuration;
    private final PPSType type;

    /* JADX INFO: compiled from: ParkingAlert.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ParkingAlert> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParkingAlert createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ParkingAlert(PPSType.valueOf(parcel.readString()), parcel.readLong(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParkingAlert[] newArray(int i2) {
            return new ParkingAlert[i2];
        }
    }

    public ParkingAlert(PPSType type, long j2, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.occurrenceTime = j2;
        this.remoteOverrideDuration = num;
    }

    public static /* synthetic */ ParkingAlert copy$default(ParkingAlert parkingAlert, PPSType pPSType, long j2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pPSType = parkingAlert.type;
        }
        if ((i2 & 2) != 0) {
            j2 = parkingAlert.occurrenceTime;
        }
        if ((i2 & 4) != 0) {
            num = parkingAlert.remoteOverrideDuration;
        }
        return parkingAlert.copy(pPSType, j2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PPSType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOccurrenceTime() {
        return this.occurrenceTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRemoteOverrideDuration() {
        return this.remoteOverrideDuration;
    }

    public final ParkingAlert copy(PPSType type, long occurrenceTime, Integer remoteOverrideDuration) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ParkingAlert(type, occurrenceTime, remoteOverrideDuration);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkingAlert)) {
            return false;
        }
        ParkingAlert parkingAlert = (ParkingAlert) other;
        return this.type == parkingAlert.type && this.occurrenceTime == parkingAlert.occurrenceTime && Intrinsics.areEqual(this.remoteOverrideDuration, parkingAlert.remoteOverrideDuration);
    }

    public final long getOccurrenceTime() {
        return this.occurrenceTime;
    }

    public final Integer getRemoteOverrideDuration() {
        return this.remoteOverrideDuration;
    }

    public final PPSType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.occurrenceTime);
        Integer num = this.remoteOverrideDuration;
        return iM + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ParkingAlert(type=" + this.type + ", occurrenceTime=" + this.occurrenceTime + ", remoteOverrideDuration=" + this.remoteOverrideDuration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeLong(this.occurrenceTime);
        Integer num = this.remoteOverrideDuration;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
    }
}
