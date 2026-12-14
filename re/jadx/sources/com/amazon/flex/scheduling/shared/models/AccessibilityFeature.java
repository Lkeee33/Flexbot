package com.amazon.flex.scheduling.shared.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessibilityInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature;", "Landroid/os/Parcelable;", "<init>", "()V", "FloorLevels", "Ramp", "Elevator", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$Elevator;", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$FloorLevels;", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$Ramp;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AccessibilityFeature implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AccessibilityInfo.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$Elevator;", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature;", "isAvailable", "", "<init>", "(Z)V", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Elevator extends AccessibilityFeature {
        private final boolean isAvailable;
        public static final Parcelable.Creator<Elevator> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: AccessibilityInfo.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Elevator> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Elevator createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Elevator(parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Elevator[] newArray(int i2) {
                return new Elevator[i2];
            }
        }

        public Elevator(boolean z2) {
            super(null);
            this.isAvailable = z2;
        }

        public static /* synthetic */ Elevator copy$default(Elevator elevator, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = elevator.isAvailable;
            }
            return elevator.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }

        public final Elevator copy(boolean isAvailable) {
            return new Elevator(isAvailable);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Elevator) && this.isAvailable == ((Elevator) other).isAvailable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAvailable);
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Elevator(isAvailable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAvailable);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isAvailable ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: AccessibilityInfo.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0005J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$FloorLevels;", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature;", "hasMultipleLevels", "", "levels", "", "<init>", "(ZI)V", "getHasMultipleLevels", "()Z", "getLevels", "()I", "component1", "component2", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FloorLevels extends AccessibilityFeature {
        private final boolean hasMultipleLevels;
        private final int levels;
        public static final Parcelable.Creator<FloorLevels> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: AccessibilityInfo.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FloorLevels> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FloorLevels createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FloorLevels(parcel.readInt() != 0, parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FloorLevels[] newArray(int i2) {
                return new FloorLevels[i2];
            }
        }

        public FloorLevels(boolean z2, int i2) {
            super(null);
            this.hasMultipleLevels = z2;
            this.levels = i2;
        }

        public /* synthetic */ FloorLevels(boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i3 & 2) != 0 ? 0 : i2);
        }

        public static /* synthetic */ FloorLevels copy$default(FloorLevels floorLevels, boolean z2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z2 = floorLevels.hasMultipleLevels;
            }
            if ((i3 & 2) != 0) {
                i2 = floorLevels.levels;
            }
            return floorLevels.copy(z2, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHasMultipleLevels() {
            return this.hasMultipleLevels;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLevels() {
            return this.levels;
        }

        public final FloorLevels copy(boolean hasMultipleLevels, int levels) {
            return new FloorLevels(hasMultipleLevels, levels);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FloorLevels)) {
                return false;
            }
            FloorLevels floorLevels = (FloorLevels) other;
            return this.hasMultipleLevels == floorLevels.hasMultipleLevels && this.levels == floorLevels.levels;
        }

        public final boolean getHasMultipleLevels() {
            return this.hasMultipleLevels;
        }

        public final int getLevels() {
            return this.levels;
        }

        public int hashCode() {
            return Integer.hashCode(this.levels) + (Boolean.hashCode(this.hasMultipleLevels) * 31);
        }

        public String toString() {
            return "FloorLevels(hasMultipleLevels=" + this.hasMultipleLevels + ", levels=" + this.levels + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.hasMultipleLevels ? 1 : 0);
            dest.writeInt(this.levels);
        }
    }

    /* JADX INFO: compiled from: AccessibilityInfo.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature$Ramp;", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature;", "isAvailable", "", "<init>", "(Z)V", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ramp extends AccessibilityFeature {
        private final boolean isAvailable;
        public static final Parcelable.Creator<Ramp> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: AccessibilityInfo.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Ramp> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Ramp createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Ramp(parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Ramp[] newArray(int i2) {
                return new Ramp[i2];
            }
        }

        public Ramp(boolean z2) {
            super(null);
            this.isAvailable = z2;
        }

        public static /* synthetic */ Ramp copy$default(Ramp ramp, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = ramp.isAvailable;
            }
            return ramp.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }

        public final Ramp copy(boolean isAvailable) {
            return new Ramp(isAvailable);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ramp) && this.isAvailable == ((Ramp) other).isAvailable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAvailable);
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Ramp(isAvailable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAvailable);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isAvailable ? 1 : 0);
        }
    }

    private AccessibilityFeature() {
    }

    public /* synthetic */ AccessibilityFeature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
