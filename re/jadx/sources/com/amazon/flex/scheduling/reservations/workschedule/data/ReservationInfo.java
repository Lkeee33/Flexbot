package com.amazon.flex.scheduling.reservations.workschedule.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledAssignmentModel.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0017R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationInfo;", "Landroid/os/Parcelable;", "substitutionCutOffTimeEpoch", "", "providerReservationStatus", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationStatus;", "substitutionStatus", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstituteStatus;", "<init>", "(Ljava/lang/Long;Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationStatus;Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstituteStatus;)V", "getSubstitutionCutOffTimeEpoch", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProviderReservationStatus", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationStatus;", "getSubstitutionStatus", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstituteStatus;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationStatus;Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstituteStatus;)Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationInfo;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReservationInfo implements Parcelable {
    private final ReservationStatus providerReservationStatus;
    private final Long substitutionCutOffTimeEpoch;
    private final SubstituteStatus substitutionStatus;
    public static final Parcelable.Creator<ReservationInfo> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledAssignmentModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReservationInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReservationInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ReservationInfo(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : ReservationStatus.valueOf(parcel.readString()), parcel.readInt() != 0 ? SubstituteStatus.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReservationInfo[] newArray(int i2) {
            return new ReservationInfo[i2];
        }
    }

    public ReservationInfo(Long l2, ReservationStatus reservationStatus, SubstituteStatus substituteStatus) {
        this.substitutionCutOffTimeEpoch = l2;
        this.providerReservationStatus = reservationStatus;
        this.substitutionStatus = substituteStatus;
    }

    public /* synthetic */ ReservationInfo(Long l2, ReservationStatus reservationStatus, SubstituteStatus substituteStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l2, reservationStatus, substituteStatus);
    }

    public static /* synthetic */ ReservationInfo copy$default(ReservationInfo reservationInfo, Long l2, ReservationStatus reservationStatus, SubstituteStatus substituteStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = reservationInfo.substitutionCutOffTimeEpoch;
        }
        if ((i2 & 2) != 0) {
            reservationStatus = reservationInfo.providerReservationStatus;
        }
        if ((i2 & 4) != 0) {
            substituteStatus = reservationInfo.substitutionStatus;
        }
        return reservationInfo.copy(l2, reservationStatus, substituteStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getSubstitutionCutOffTimeEpoch() {
        return this.substitutionCutOffTimeEpoch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReservationStatus getProviderReservationStatus() {
        return this.providerReservationStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubstituteStatus getSubstitutionStatus() {
        return this.substitutionStatus;
    }

    public final ReservationInfo copy(Long substitutionCutOffTimeEpoch, ReservationStatus providerReservationStatus, SubstituteStatus substitutionStatus) {
        return new ReservationInfo(substitutionCutOffTimeEpoch, providerReservationStatus, substitutionStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationInfo)) {
            return false;
        }
        ReservationInfo reservationInfo = (ReservationInfo) other;
        return Intrinsics.areEqual(this.substitutionCutOffTimeEpoch, reservationInfo.substitutionCutOffTimeEpoch) && this.providerReservationStatus == reservationInfo.providerReservationStatus && this.substitutionStatus == reservationInfo.substitutionStatus;
    }

    public final ReservationStatus getProviderReservationStatus() {
        return this.providerReservationStatus;
    }

    public final Long getSubstitutionCutOffTimeEpoch() {
        return this.substitutionCutOffTimeEpoch;
    }

    public final SubstituteStatus getSubstitutionStatus() {
        return this.substitutionStatus;
    }

    public int hashCode() {
        Long l2 = this.substitutionCutOffTimeEpoch;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        ReservationStatus reservationStatus = this.providerReservationStatus;
        int iHashCode2 = (iHashCode + (reservationStatus == null ? 0 : reservationStatus.hashCode())) * 31;
        SubstituteStatus substituteStatus = this.substitutionStatus;
        return iHashCode2 + (substituteStatus != null ? substituteStatus.hashCode() : 0);
    }

    public String toString() {
        return "ReservationInfo(substitutionCutOffTimeEpoch=" + this.substitutionCutOffTimeEpoch + ", providerReservationStatus=" + this.providerReservationStatus + ", substitutionStatus=" + this.substitutionStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l2 = this.substitutionCutOffTimeEpoch;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        ReservationStatus reservationStatus = this.providerReservationStatus;
        if (reservationStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(reservationStatus.name());
        }
        SubstituteStatus substituteStatus = this.substitutionStatus;
        if (substituteStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(substituteStatus.name());
        }
    }
}
