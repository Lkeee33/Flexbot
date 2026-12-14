package com.amazon.flex.scheduling.data.schedule.failures;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReservationFailure.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0082\u0004\u0082\u0001\b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "Landroid/os/Parcelable;", "<init>", "()V", "toString", "", "equals", "", "other", "", "ConnectivityError", "ServiceError", "ThrottlingError", "BadRequest", "InvalidEmail", "ReservationNotFound", "UnknownHttpError", "UnknownHttpException", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$BadRequest;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ConnectivityError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$InvalidEmail;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ReservationNotFound;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ServiceError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ThrottlingError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$UnknownHttpError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$UnknownHttpException;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReservationFailure implements Parcelable {

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$BadRequest;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BadRequest extends ReservationFailure {
        public static final BadRequest INSTANCE = new BadRequest();
        public static final Parcelable.Creator<BadRequest> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BadRequest> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BadRequest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return BadRequest.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BadRequest[] newArray(int i2) {
                return new BadRequest[i2];
            }
        }

        private BadRequest() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ConnectivityError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConnectivityError extends ReservationFailure {
        public static final ConnectivityError INSTANCE = new ConnectivityError();
        public static final Parcelable.Creator<ConnectivityError> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ConnectivityError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConnectivityError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ConnectivityError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConnectivityError[] newArray(int i2) {
                return new ConnectivityError[i2];
            }
        }

        private ConnectivityError() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$InvalidEmail;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidEmail extends ReservationFailure {
        public static final InvalidEmail INSTANCE = new InvalidEmail();
        public static final Parcelable.Creator<InvalidEmail> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InvalidEmail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvalidEmail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return InvalidEmail.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvalidEmail[] newArray(int i2) {
                return new InvalidEmail[i2];
            }
        }

        private InvalidEmail() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ReservationNotFound;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReservationNotFound extends ReservationFailure {
        public static final ReservationNotFound INSTANCE = new ReservationNotFound();
        public static final Parcelable.Creator<ReservationNotFound> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReservationNotFound> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationNotFound createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ReservationNotFound.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReservationNotFound[] newArray(int i2) {
                return new ReservationNotFound[i2];
            }
        }

        private ReservationNotFound() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ServiceError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ServiceError extends ReservationFailure {
        public static final ServiceError INSTANCE = new ServiceError();
        public static final Parcelable.Creator<ServiceError> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ServiceError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ServiceError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ServiceError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ServiceError[] newArray(int i2) {
                return new ServiceError[i2];
            }
        }

        private ServiceError() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$ThrottlingError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ThrottlingError extends ReservationFailure {
        public static final ThrottlingError INSTANCE = new ThrottlingError();
        public static final Parcelable.Creator<ThrottlingError> CREATOR = new Creator();

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ThrottlingError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThrottlingError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ThrottlingError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThrottlingError[] newArray(int i2) {
                return new ThrottlingError[i2];
            }
        }

        private ThrottlingError() {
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

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$UnknownHttpError;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/Integer;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnknownHttpError extends ReservationFailure {
        public static final Parcelable.Creator<UnknownHttpError> CREATOR = new Creator();
        private final Integer code;

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UnknownHttpError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UnknownHttpError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UnknownHttpError(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UnknownHttpError[] newArray(int i2) {
                return new UnknownHttpError[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UnknownHttpError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public UnknownHttpError(Integer num) {
            super(null);
            this.code = num;
        }

        public /* synthetic */ UnknownHttpError(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final Integer getCode() {
            return this.code;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Integer num = this.code;
            if (num == null) {
                dest.writeInt(0);
            } else {
                EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
            }
        }
    }

    /* JADX INFO: compiled from: ReservationFailure.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure$UnknownHttpException;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnknownHttpException extends ReservationFailure {
        public static final Parcelable.Creator<UnknownHttpException> CREATOR = new Creator();
        private final String message;

        /* JADX INFO: compiled from: ReservationFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UnknownHttpException> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UnknownHttpException createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UnknownHttpException(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UnknownHttpException[] newArray(int i2) {
                return new UnknownHttpException[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UnknownHttpException() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public UnknownHttpException(String str) {
            super(null);
            this.message = str;
        }

        public /* synthetic */ UnknownHttpException(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String getMessage() {
            return this.message;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.message);
        }
    }

    private ReservationFailure() {
    }

    public /* synthetic */ ReservationFailure(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean equals(Object other) {
        return other != null && (other instanceof ReservationFailure) && getClass() == other.getClass();
    }

    public String toString() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
