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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState;", "", "<init>", "()V", "NoOperation", "DisplayTakeOverProgressDialog", "DisplayErrorBanner", "DisplaySubstituteConfirmationDialog", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplayErrorBanner;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplaySubstituteConfirmationDialog;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplayTakeOverProgressDialog;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$NoOperation;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TransferReservationViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplayErrorBanner;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "<init>", "(Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;)V", "getFailure", "()Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayErrorBanner extends TransferReservationViewState {
        public static final int $stable = 8;
        private final ReservationFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayErrorBanner(ReservationFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ DisplayErrorBanner copy$default(DisplayErrorBanner displayErrorBanner, ReservationFailure reservationFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reservationFailure = displayErrorBanner.failure;
            }
            return displayErrorBanner.copy(reservationFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReservationFailure getFailure() {
            return this.failure;
        }

        public final DisplayErrorBanner copy(ReservationFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new DisplayErrorBanner(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayErrorBanner) && Intrinsics.areEqual(this.failure, ((DisplayErrorBanner) other).failure);
        }

        public final ReservationFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "DisplayErrorBanner(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplaySubstituteConfirmationDialog;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState;", "email", "Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "<init>", "(Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;)V", "getEmail", "()Lcom/amazon/flex/scheduling/data/customtypes/SensitiveString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplaySubstituteConfirmationDialog extends TransferReservationViewState {
        public static final int $stable = 0;
        private final SensitiveString email;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplaySubstituteConfirmationDialog(SensitiveString email) {
            super(null);
            Intrinsics.checkNotNullParameter(email, "email");
            this.email = email;
        }

        public static /* synthetic */ DisplaySubstituteConfirmationDialog copy$default(DisplaySubstituteConfirmationDialog displaySubstituteConfirmationDialog, SensitiveString sensitiveString, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sensitiveString = displaySubstituteConfirmationDialog.email;
            }
            return displaySubstituteConfirmationDialog.copy(sensitiveString);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SensitiveString getEmail() {
            return this.email;
        }

        public final DisplaySubstituteConfirmationDialog copy(SensitiveString email) {
            Intrinsics.checkNotNullParameter(email, "email");
            return new DisplaySubstituteConfirmationDialog(email);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplaySubstituteConfirmationDialog) && Intrinsics.areEqual(this.email, ((DisplaySubstituteConfirmationDialog) other).email);
        }

        public final SensitiveString getEmail() {
            return this.email;
        }

        public int hashCode() {
            return this.email.hashCode();
        }

        public String toString() {
            return "DisplaySubstituteConfirmationDialog(email=" + this.email + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$DisplayTakeOverProgressDialog;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayTakeOverProgressDialog extends TransferReservationViewState {
        public static final int $stable = 0;
        public static final DisplayTakeOverProgressDialog INSTANCE = new DisplayTakeOverProgressDialog();

        private DisplayTakeOverProgressDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransferReservationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState$NoOperation;", "Lcom/amazon/flex/scheduling/reservations/transfers/TransferReservationViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoOperation extends TransferReservationViewState {
        public static final int $stable = 0;
        public static final NoOperation INSTANCE = new NoOperation();

        private NoOperation() {
            super(null);
        }
    }

    private TransferReservationViewState() {
    }

    public /* synthetic */ TransferReservationViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
