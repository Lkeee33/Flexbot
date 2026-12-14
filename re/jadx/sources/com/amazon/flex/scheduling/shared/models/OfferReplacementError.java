package com.amazon.flex.scheduling.shared.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataFailure.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0006\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u00020\u0006H\u0096\u0080\u0004J\u0014\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0082\u0004J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004\u0082\u0001\u0006\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Landroid/os/Parcelable;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "ExpiredError", "TimerExpiredError", "NotAvailableError", "AssignmentNotReturned", "ReservationSyncError", "ReservationNotFoundAfterSyncError", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$AssignmentNotReturned;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ExpiredError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$NotAvailableError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ReservationNotFoundAfterSyncError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ReservationSyncError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$TimerExpiredError;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferReplacementError extends DataFailure implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$AssignmentNotReturned;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AssignmentNotReturned extends OfferReplacementError {
        public static final AssignmentNotReturned INSTANCE = new AssignmentNotReturned();
        public static final Parcelable.Creator<AssignmentNotReturned> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AssignmentNotReturned> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AssignmentNotReturned createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return AssignmentNotReturned.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AssignmentNotReturned[] newArray(int i2) {
                return new AssignmentNotReturned[i2];
            }
        }

        private AssignmentNotReturned() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ExpiredError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExpiredError extends OfferReplacementError {
        public static final ExpiredError INSTANCE = new ExpiredError();
        public static final Parcelable.Creator<ExpiredError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ExpiredError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ExpiredError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ExpiredError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ExpiredError[] newArray(int i2) {
                return new ExpiredError[i2];
            }
        }

        private ExpiredError() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$NotAvailableError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotAvailableError extends OfferReplacementError {
        public static final NotAvailableError INSTANCE = new NotAvailableError();
        public static final Parcelable.Creator<NotAvailableError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotAvailableError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotAvailableError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return NotAvailableError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotAvailableError[] newArray(int i2) {
                return new NotAvailableError[i2];
            }
        }

        private NotAvailableError() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ReservationNotFoundAfterSyncError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "scheduleAssignmentId", "", "<init>", "(Ljava/lang/String;)V", "getScheduleAssignmentId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReservationNotFoundAfterSyncError extends OfferReplacementError {
        private final String scheduleAssignmentId;
        public static final Parcelable.Creator<ReservationNotFoundAfterSyncError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReservationNotFoundAfterSyncError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationNotFoundAfterSyncError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ReservationNotFoundAfterSyncError(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationNotFoundAfterSyncError[] newArray(int i2) {
                return new ReservationNotFoundAfterSyncError[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReservationNotFoundAfterSyncError(String scheduleAssignmentId) {
            super(null);
            Intrinsics.checkNotNullParameter(scheduleAssignmentId, "scheduleAssignmentId");
            this.scheduleAssignmentId = scheduleAssignmentId;
        }

        public static /* synthetic */ ReservationNotFoundAfterSyncError copy$default(ReservationNotFoundAfterSyncError reservationNotFoundAfterSyncError, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = reservationNotFoundAfterSyncError.scheduleAssignmentId;
            }
            return reservationNotFoundAfterSyncError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScheduleAssignmentId() {
            return this.scheduleAssignmentId;
        }

        public final ReservationNotFoundAfterSyncError copy(String scheduleAssignmentId) {
            Intrinsics.checkNotNullParameter(scheduleAssignmentId, "scheduleAssignmentId");
            return new ReservationNotFoundAfterSyncError(scheduleAssignmentId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReservationNotFoundAfterSyncError) && Intrinsics.areEqual(this.scheduleAssignmentId, ((ReservationNotFoundAfterSyncError) other).scheduleAssignmentId);
        }

        public final String getScheduleAssignmentId() {
            return this.scheduleAssignmentId;
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public int hashCode() {
            return this.scheduleAssignmentId.hashCode();
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ReservationNotFoundAfterSyncError(scheduleAssignmentId=", this.scheduleAssignmentId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.scheduleAssignmentId);
        }
    }

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$ReservationSyncError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "scheduleAssignmentId", "", "<init>", "(Ljava/lang/String;)V", "getScheduleAssignmentId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReservationSyncError extends OfferReplacementError {
        private final String scheduleAssignmentId;
        public static final Parcelable.Creator<ReservationSyncError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReservationSyncError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationSyncError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ReservationSyncError(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationSyncError[] newArray(int i2) {
                return new ReservationSyncError[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ReservationSyncError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ReservationSyncError(String str) {
            super(null);
            this.scheduleAssignmentId = str;
        }

        public /* synthetic */ ReservationSyncError(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str);
        }

        public static /* synthetic */ ReservationSyncError copy$default(ReservationSyncError reservationSyncError, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = reservationSyncError.scheduleAssignmentId;
            }
            return reservationSyncError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScheduleAssignmentId() {
            return this.scheduleAssignmentId;
        }

        public final ReservationSyncError copy(String scheduleAssignmentId) {
            return new ReservationSyncError(scheduleAssignmentId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReservationSyncError) && Intrinsics.areEqual(this.scheduleAssignmentId, ((ReservationSyncError) other).scheduleAssignmentId);
        }

        public final String getScheduleAssignmentId() {
            return this.scheduleAssignmentId;
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public int hashCode() {
            String str = this.scheduleAssignmentId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // com.amazon.flex.scheduling.shared.models.OfferReplacementError
        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ReservationSyncError(scheduleAssignmentId=", this.scheduleAssignmentId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.scheduleAssignmentId);
        }
    }

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError$TimerExpiredError;", "Lcom/amazon/flex/scheduling/shared/models/OfferReplacementError;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TimerExpiredError extends OfferReplacementError {
        public static final TimerExpiredError INSTANCE = new TimerExpiredError();
        public static final Parcelable.Creator<TimerExpiredError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TimerExpiredError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimerExpiredError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return TimerExpiredError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimerExpiredError[] newArray(int i2) {
                return new TimerExpiredError[i2];
            }
        }

        private TimerExpiredError() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    private OfferReplacementError() {
        super(false, 1, null);
    }

    public /* synthetic */ OfferReplacementError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean equals(Object other) {
        return other != null && (other instanceof OfferReplacementError) && getClass() == other.getClass();
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
