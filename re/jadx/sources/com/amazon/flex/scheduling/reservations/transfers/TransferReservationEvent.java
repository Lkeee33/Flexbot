package com.amazon.flex.scheduling.reservations.transfers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.customtypes.SensitiveString;
import com.amazon.flex.scheduling.data.schedule.failures.ReservationFailure;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransferReservationInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", "", "<init>", "()V", "OnConfirmSubstitutionButtonPress", "OnSubstituteButtonPress", "OnSubstitutionFailure", "SetLiveDataObservers", "LaunchSubstitutionFAQs", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$LaunchSubstitutionFAQs;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnConfirmSubstitutionButtonPress;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnSubstituteButtonPress;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnSubstitutionFailure;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$SetLiveDataObservers;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TransferReservationEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$LaunchSubstitutionFAQs;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchSubstitutionFAQs extends TransferReservationEvent {
        public static final int $stable = 0;
        public static final LaunchSubstitutionFAQs INSTANCE = new LaunchSubstitutionFAQs();

        private LaunchSubstitutionFAQs() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnConfirmSubstitutionButtonPress;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", "email", "Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "<init>", "(Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;)V", "getEmail", "()Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnConfirmSubstitutionButtonPress extends TransferReservationEvent {
        public static final int $stable = 0;
        private final SensitiveString email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnConfirmSubstitutionButtonPress(SensitiveString email) {
            super(null);
            Intrinsics.checkNotNullParameter(email, "email");
            this.email = email;
        }

        public static /* synthetic */ OnConfirmSubstitutionButtonPress copy$default(OnConfirmSubstitutionButtonPress onConfirmSubstitutionButtonPress, SensitiveString sensitiveString, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sensitiveString = onConfirmSubstitutionButtonPress.email;
            }
            return onConfirmSubstitutionButtonPress.copy(sensitiveString);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SensitiveString getEmail() {
            return this.email;
        }

        public final OnConfirmSubstitutionButtonPress copy(SensitiveString email) {
            Intrinsics.checkNotNullParameter(email, "email");
            return new OnConfirmSubstitutionButtonPress(email);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnConfirmSubstitutionButtonPress) && Intrinsics.areEqual(this.email, ((OnConfirmSubstitutionButtonPress) other).email);
        }

        public final SensitiveString getEmail() {
            return this.email;
        }

        public int hashCode() {
            return this.email.hashCode();
        }

        public String toString() {
            return "OnConfirmSubstitutionButtonPress(email=" + this.email + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnSubstituteButtonPress;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", "email", "Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "<init>", "(Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;)V", "getEmail", "()Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnSubstituteButtonPress extends TransferReservationEvent {
        public static final int $stable = 0;
        private final SensitiveString email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSubstituteButtonPress(SensitiveString email) {
            super(null);
            Intrinsics.checkNotNullParameter(email, "email");
            this.email = email;
        }

        public static /* synthetic */ OnSubstituteButtonPress copy$default(OnSubstituteButtonPress onSubstituteButtonPress, SensitiveString sensitiveString, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sensitiveString = onSubstituteButtonPress.email;
            }
            return onSubstituteButtonPress.copy(sensitiveString);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SensitiveString getEmail() {
            return this.email;
        }

        public final OnSubstituteButtonPress copy(SensitiveString email) {
            Intrinsics.checkNotNullParameter(email, "email");
            return new OnSubstituteButtonPress(email);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnSubstituteButtonPress) && Intrinsics.areEqual(this.email, ((OnSubstituteButtonPress) other).email);
        }

        public final SensitiveString getEmail() {
            return this.email;
        }

        public int hashCode() {
            return this.email.hashCode();
        }

        public String toString() {
            return "OnSubstituteButtonPress(email=" + this.email + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$OnSubstitutionFailure;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "(Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;)V", "getFailure", "()Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnSubstitutionFailure extends TransferReservationEvent {
        public static final int $stable = 8;
        private final ReservationFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSubstitutionFailure(ReservationFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ OnSubstitutionFailure copy$default(OnSubstitutionFailure onSubstitutionFailure, ReservationFailure reservationFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reservationFailure = onSubstitutionFailure.failure;
            }
            return onSubstitutionFailure.copy(reservationFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReservationFailure getFailure() {
            return this.failure;
        }

        public final OnSubstitutionFailure copy(ReservationFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new OnSubstitutionFailure(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnSubstitutionFailure) && Intrinsics.areEqual(this.failure, ((OnSubstitutionFailure) other).failure);
        }

        public final ReservationFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "OnSubstitutionFailure(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent$SetLiveDataObservers;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetLiveDataObservers extends TransferReservationEvent {
        public static final int $stable = 0;
        public static final SetLiveDataObservers INSTANCE = new SetLiveDataObservers();

        private SetLiveDataObservers() {
            super(null);
        }
    }

    private TransferReservationEvent() {
    }

    public /* synthetic */ TransferReservationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
