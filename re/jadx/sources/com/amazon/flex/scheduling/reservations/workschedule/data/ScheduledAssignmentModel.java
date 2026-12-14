package com.amazon.flex.scheduling.reservations.workschedule.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledAssignmentModel.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "Landroid/os/Parcelable;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "assignmentDetailInfo", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/AssignmentDetailInfo;", "reservationInfo", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationInfo;", "forfeitGracePeriodInMinutes", "", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;Lcom/amazon/flex/scheduling/reservations/workschedule/data/AssignmentDetailInfo;Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationInfo;J)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "getAssignmentDetailInfo", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/AssignmentDetailInfo;", "getReservationInfo", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ReservationInfo;", "getForfeitGracePeriodInMinutes", "()J", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScheduledAssignmentModel implements Parcelable {
    private final AssignmentDetailInfo assignmentDetailInfo;
    private final long forfeitGracePeriodInMinutes;
    private final Offer offer;
    private final ReservationInfo reservationInfo;
    public static final Parcelable.Creator<ScheduledAssignmentModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledAssignmentModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScheduledAssignmentModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScheduledAssignmentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScheduledAssignmentModel(Offer.CREATOR.createFromParcel(parcel), AssignmentDetailInfo.CREATOR.createFromParcel(parcel), ReservationInfo.CREATOR.createFromParcel(parcel), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScheduledAssignmentModel[] newArray(int i2) {
            return new ScheduledAssignmentModel[i2];
        }
    }

    public ScheduledAssignmentModel(Offer offer, AssignmentDetailInfo assignmentDetailInfo, ReservationInfo reservationInfo, long j2) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(assignmentDetailInfo, "assignmentDetailInfo");
        Intrinsics.checkNotNullParameter(reservationInfo, "reservationInfo");
        this.offer = offer;
        this.assignmentDetailInfo = assignmentDetailInfo;
        this.reservationInfo = reservationInfo;
        this.forfeitGracePeriodInMinutes = j2;
    }

    public /* synthetic */ ScheduledAssignmentModel(Offer offer, AssignmentDetailInfo assignmentDetailInfo, ReservationInfo reservationInfo, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(offer, assignmentDetailInfo, reservationInfo, (i2 & 8) != 0 ? 5L : j2);
    }

    public static /* synthetic */ ScheduledAssignmentModel copy$default(ScheduledAssignmentModel scheduledAssignmentModel, Offer offer, AssignmentDetailInfo assignmentDetailInfo, ReservationInfo reservationInfo, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offer = scheduledAssignmentModel.offer;
        }
        if ((i2 & 2) != 0) {
            assignmentDetailInfo = scheduledAssignmentModel.assignmentDetailInfo;
        }
        if ((i2 & 4) != 0) {
            reservationInfo = scheduledAssignmentModel.reservationInfo;
        }
        if ((i2 & 8) != 0) {
            j2 = scheduledAssignmentModel.forfeitGracePeriodInMinutes;
        }
        ReservationInfo reservationInfo2 = reservationInfo;
        return scheduledAssignmentModel.copy(offer, assignmentDetailInfo, reservationInfo2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AssignmentDetailInfo getAssignmentDetailInfo() {
        return this.assignmentDetailInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReservationInfo getReservationInfo() {
        return this.reservationInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getForfeitGracePeriodInMinutes() {
        return this.forfeitGracePeriodInMinutes;
    }

    public final ScheduledAssignmentModel copy(Offer offer, AssignmentDetailInfo assignmentDetailInfo, ReservationInfo reservationInfo, long forfeitGracePeriodInMinutes) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(assignmentDetailInfo, "assignmentDetailInfo");
        Intrinsics.checkNotNullParameter(reservationInfo, "reservationInfo");
        return new ScheduledAssignmentModel(offer, assignmentDetailInfo, reservationInfo, forfeitGracePeriodInMinutes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledAssignmentModel)) {
            return false;
        }
        ScheduledAssignmentModel scheduledAssignmentModel = (ScheduledAssignmentModel) other;
        return Intrinsics.areEqual(this.offer, scheduledAssignmentModel.offer) && Intrinsics.areEqual(this.assignmentDetailInfo, scheduledAssignmentModel.assignmentDetailInfo) && Intrinsics.areEqual(this.reservationInfo, scheduledAssignmentModel.reservationInfo) && this.forfeitGracePeriodInMinutes == scheduledAssignmentModel.forfeitGracePeriodInMinutes;
    }

    public final AssignmentDetailInfo getAssignmentDetailInfo() {
        return this.assignmentDetailInfo;
    }

    public final long getForfeitGracePeriodInMinutes() {
        return this.forfeitGracePeriodInMinutes;
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final ReservationInfo getReservationInfo() {
        return this.reservationInfo;
    }

    public int hashCode() {
        return Long.hashCode(this.forfeitGracePeriodInMinutes) + ((this.reservationInfo.hashCode() + ((this.assignmentDetailInfo.hashCode() + (this.offer.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ScheduledAssignmentModel(offer=" + this.offer + ", assignmentDetailInfo=" + this.assignmentDetailInfo + ", reservationInfo=" + this.reservationInfo + ", forfeitGracePeriodInMinutes=" + this.forfeitGracePeriodInMinutes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.offer.writeToParcel(dest, flags);
        this.assignmentDetailInfo.writeToParcel(dest, flags);
        this.reservationInfo.writeToParcel(dest, flags);
        dest.writeLong(this.forfeitGracePeriodInMinutes);
    }
}
