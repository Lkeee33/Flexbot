package com.amazon.flex.scheduling.reservations.workschedule.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "Landroid/os/Parcelable;", "<init>", "()V", "Pending", "PendingGraceTime", "PendingNotAccepted", "SubstitutedSender", "SubstitutedReceiver", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$Pending;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$PendingGraceTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$PendingNotAccepted;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$SubstitutedReceiver;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$SubstitutedSender;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SubstitutionStatusAlert implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$Pending;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Pending extends SubstitutionStatusAlert {
        public static final Pending INSTANCE = new Pending();
        public static final Parcelable.Creator<Pending> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Pending> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Pending createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Pending.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Pending[] newArray(int i2) {
                return new Pending[i2];
            }
        }

        private Pending() {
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

    /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$PendingGraceTime;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "graceTime", "", "<init>", "(J)V", "getGraceTime", "()J", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PendingGraceTime extends SubstitutionStatusAlert {
        private final long graceTime;
        public static final Parcelable.Creator<PendingGraceTime> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PendingGraceTime> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingGraceTime createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PendingGraceTime(parcel.readLong());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingGraceTime[] newArray(int i2) {
                return new PendingGraceTime[i2];
            }
        }

        public PendingGraceTime(long j2) {
            super(null);
            this.graceTime = j2;
        }

        public static /* synthetic */ PendingGraceTime copy$default(PendingGraceTime pendingGraceTime, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = pendingGraceTime.graceTime;
            }
            return pendingGraceTime.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getGraceTime() {
            return this.graceTime;
        }

        public final PendingGraceTime copy(long graceTime) {
            return new PendingGraceTime(graceTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PendingGraceTime) && this.graceTime == ((PendingGraceTime) other).graceTime;
        }

        public final long getGraceTime() {
            return this.graceTime;
        }

        public int hashCode() {
            return Long.hashCode(this.graceTime);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.graceTime, "PendingGraceTime(graceTime=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeLong(this.graceTime);
        }
    }

    /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$PendingNotAccepted;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PendingNotAccepted extends SubstitutionStatusAlert {
        public static final PendingNotAccepted INSTANCE = new PendingNotAccepted();
        public static final Parcelable.Creator<PendingNotAccepted> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PendingNotAccepted> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingNotAccepted createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PendingNotAccepted.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PendingNotAccepted[] newArray(int i2) {
                return new PendingNotAccepted[i2];
            }
        }

        private PendingNotAccepted() {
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

    /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$SubstitutedReceiver;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubstitutedReceiver extends SubstitutionStatusAlert {
        public static final SubstitutedReceiver INSTANCE = new SubstitutedReceiver();
        public static final Parcelable.Creator<SubstitutedReceiver> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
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

        private SubstitutedReceiver() {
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

    /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert$SubstitutedSender;", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "forfeitTime", "", "forfeitEmail", "", "<init>", "(JLjava/lang/String;)V", "getForfeitTime", "()J", "getForfeitEmail", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstitutedSender extends SubstitutionStatusAlert {
        private final String forfeitEmail;
        private final long forfeitTime;
        public static final Parcelable.Creator<SubstitutedSender> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SubstitutionStatusAlert.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SubstitutedSender> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedSender createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SubstitutedSender(parcel.readLong(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SubstitutedSender[] newArray(int i2) {
                return new SubstitutedSender[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubstitutedSender(long j2, String forfeitEmail) {
            super(null);
            Intrinsics.checkNotNullParameter(forfeitEmail, "forfeitEmail");
            this.forfeitTime = j2;
            this.forfeitEmail = forfeitEmail;
        }

        public static /* synthetic */ SubstitutedSender copy$default(SubstitutedSender substitutedSender, long j2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = substitutedSender.forfeitTime;
            }
            if ((i2 & 2) != 0) {
                str = substitutedSender.forfeitEmail;
            }
            return substitutedSender.copy(j2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getForfeitTime() {
            return this.forfeitTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getForfeitEmail() {
            return this.forfeitEmail;
        }

        public final SubstitutedSender copy(long forfeitTime, String forfeitEmail) {
            Intrinsics.checkNotNullParameter(forfeitEmail, "forfeitEmail");
            return new SubstitutedSender(forfeitTime, forfeitEmail);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubstitutedSender)) {
                return false;
            }
            SubstitutedSender substitutedSender = (SubstitutedSender) other;
            return this.forfeitTime == substitutedSender.forfeitTime && Intrinsics.areEqual(this.forfeitEmail, substitutedSender.forfeitEmail);
        }

        public final String getForfeitEmail() {
            return this.forfeitEmail;
        }

        public final long getForfeitTime() {
            return this.forfeitTime;
        }

        public int hashCode() {
            return this.forfeitEmail.hashCode() + (Long.hashCode(this.forfeitTime) * 31);
        }

        public String toString() {
            StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(this.forfeitTime, "SubstitutedSender(forfeitTime=", ", forfeitEmail=", this.forfeitEmail);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeLong(this.forfeitTime);
            dest.writeString(this.forfeitEmail);
        }
    }

    private SubstitutionStatusAlert() {
    }

    public /* synthetic */ SubstitutionStatusAlert(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
