package com.amazon.flex.scheduling.reservations.workschedule.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.breaks.business.BreaksMetricsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\n\u000b\f\r\u000e\u000f\u0010B\u0015\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\t\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "Landroid/os/Parcelable;", "statusAlert", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "<init>", "(Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;)V", "withAlert", "", BreaksMetricsHelper.ALERT_METRIC_TAG, "getAlert", "Open", "PendingOnTime", "PendingGraceTime", "PendingExpired", "SubstitutedSender", "SubstitutedReceiver", "Unavailable", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$Open;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingExpired;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingGraceTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingOnTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$SubstitutedReceiver;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$SubstitutedSender;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$Unavailable;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SubstitutionAvailabilityStatus implements Parcelable {
    public static final int $stable = 8;
    private SubstitutionStatusAlert statusAlert;

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$Open;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Open extends SubstitutionAvailabilityStatus {
        public static final Open INSTANCE = new Open();
        public static final Parcelable.Creator<Open> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Open> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Open createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Open.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Open[] newArray(int i2) {
                return new Open[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Open() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingExpired;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PendingExpired extends SubstitutionAvailabilityStatus {
        public static final PendingExpired INSTANCE = new PendingExpired();
        public static final Parcelable.Creator<PendingExpired> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PendingExpired> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingExpired createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PendingExpired.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingExpired[] newArray(int i2) {
                return new PendingExpired[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PendingExpired() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingGraceTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PendingGraceTime extends SubstitutionAvailabilityStatus {
        public static final PendingGraceTime INSTANCE = new PendingGraceTime();
        public static final Parcelable.Creator<PendingGraceTime> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PendingGraceTime> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingGraceTime createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PendingGraceTime.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingGraceTime[] newArray(int i2) {
                return new PendingGraceTime[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PendingGraceTime() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$PendingOnTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PendingOnTime extends SubstitutionAvailabilityStatus {
        public static final PendingOnTime INSTANCE = new PendingOnTime();
        public static final Parcelable.Creator<PendingOnTime> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PendingOnTime> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingOnTime createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PendingOnTime.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingOnTime[] newArray(int i2) {
                return new PendingOnTime[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PendingOnTime() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$SubstitutedReceiver;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubstitutedReceiver extends SubstitutionAvailabilityStatus {
        public static final SubstitutedReceiver INSTANCE = new SubstitutedReceiver();
        public static final Parcelable.Creator<SubstitutedReceiver> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SubstitutedReceiver> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedReceiver createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return SubstitutedReceiver.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedReceiver[] newArray(int i2) {
                return new SubstitutedReceiver[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private SubstitutedReceiver() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$SubstitutedSender;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubstitutedSender extends SubstitutionAvailabilityStatus {
        public static final SubstitutedSender INSTANCE = new SubstitutedSender();
        public static final Parcelable.Creator<SubstitutedSender> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SubstitutedSender> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedSender createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return SubstitutedSender.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedSender[] newArray(int i2) {
                return new SubstitutedSender[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private SubstitutedSender() {
            super(null, 1, 0 == true ? 1 : 0);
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

    /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus$Unavailable;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionAvailabilityStatus;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unavailable extends SubstitutionAvailabilityStatus {
        public static final Unavailable INSTANCE = new Unavailable();
        public static final Parcelable.Creator<Unavailable> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionAvailabilityStatus.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Unavailable> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Unavailable createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Unavailable.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Unavailable[] newArray(int i2) {
                return new Unavailable[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Unavailable() {
            super(null, 1, 0 == true ? 1 : 0);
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

    private SubstitutionAvailabilityStatus(SubstitutionStatusAlert substitutionStatusAlert) {
        this.statusAlert = substitutionStatusAlert;
    }

    public /* synthetic */ SubstitutionAvailabilityStatus(SubstitutionStatusAlert substitutionStatusAlert, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : substitutionStatusAlert, null);
    }

    public /* synthetic */ SubstitutionAvailabilityStatus(SubstitutionStatusAlert substitutionStatusAlert, DefaultConstructorMarker defaultConstructorMarker) {
        this(substitutionStatusAlert);
    }

    /* JADX INFO: renamed from: getAlert, reason: from getter */
    public final SubstitutionStatusAlert getStatusAlert() {
        return this.statusAlert;
    }

    public final void withAlert(SubstitutionStatusAlert alert) {
        Intrinsics.checkNotNullParameter(alert, "alert");
        this.statusAlert = alert;
    }
}
