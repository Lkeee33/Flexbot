package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingExtension.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "<init>", "()V", "AcceptOfferActionModification", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SchedulingActionExtension extends ParcelableSchedulingExtension {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension$AcceptOfferActionModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "action", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension$AcceptOfferActionModification$ActionType;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension$AcceptOfferActionModification$ActionType;)V", "getAction", "()Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension$AcceptOfferActionModification$ActionType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ActionType", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AcceptOfferActionModification extends ParcelableSchedulingExtension {
        private final ActionType action;
        public static final Parcelable.Creator<AcceptOfferActionModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingActionExtension$AcceptOfferActionModification$ActionType;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT_REPLACEMENT_OFFER", "ACCEPT_WORK_OFFER", "ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER", "ACCEPT_AVAILABLE_NOW_OFFER", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ActionType {
            ACCEPT_REPLACEMENT_OFFER,
            ACCEPT_WORK_OFFER,
            ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER,
            ACCEPT_AVAILABLE_NOW_OFFER;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ActionType> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AcceptOfferActionModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AcceptOfferActionModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AcceptOfferActionModification(ActionType.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AcceptOfferActionModification[] newArray(int i2) {
                return new AcceptOfferActionModification[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AcceptOfferActionModification(ActionType action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ AcceptOfferActionModification copy$default(AcceptOfferActionModification acceptOfferActionModification, ActionType actionType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                actionType = acceptOfferActionModification.action;
            }
            return acceptOfferActionModification.copy(actionType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ActionType getAction() {
            return this.action;
        }

        public final AcceptOfferActionModification copy(ActionType action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new AcceptOfferActionModification(action);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AcceptOfferActionModification) && this.action == ((AcceptOfferActionModification) other).action;
        }

        public final ActionType getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "AcceptOfferActionModification(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.action.name());
        }
    }

    private SchedulingActionExtension() {
        super(null);
    }

    public /* synthetic */ SchedulingActionExtension(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
