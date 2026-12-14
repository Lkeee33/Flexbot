package com.amazon.flex.scheduling.shared.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataFailure.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\rB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u00020\u0006H\u0096\u0080\u0004J\u0014\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0082\u0004J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004\u0082\u0001\u0001\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/InstantOfferError;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "Landroid/os/Parcelable;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "AvailabilityError", "Lcom/amazon/flex/scheduling/shared/models/InstantOfferError$AvailabilityError;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InstantOfferError extends DataFailure implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DataFailure.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/InstantOfferError$AvailabilityError;", "Lcom/amazon/flex/scheduling/shared/models/InstantOfferError;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AvailabilityError extends InstantOfferError {
        public static final AvailabilityError INSTANCE = new AvailabilityError();
        public static final Parcelable.Creator<AvailabilityError> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: DataFailure.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AvailabilityError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AvailabilityError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return AvailabilityError.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AvailabilityError[] newArray(int i2) {
                return new AvailabilityError[i2];
            }
        }

        private AvailabilityError() {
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

    private InstantOfferError() {
        super(false, 1, null);
    }

    public /* synthetic */ InstantOfferError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean equals(Object other) {
        return other != null && (other instanceof InstantOfferError) && getClass() == other.getClass();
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
