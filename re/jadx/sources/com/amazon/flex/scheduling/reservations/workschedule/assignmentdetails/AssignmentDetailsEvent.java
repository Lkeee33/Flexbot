package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "", "<init>", "()V", "OnFAQClick", "OnForfeitButtonPress", "OnSubstituteButtonPress", "OnConfirmDialogForfeit", "OnCancelDialogForfeit", "OnConfirmDialogForfeitAction", "DisplayAssignmentDetails", "OnConfirmSubstitute", "LaunchServiceTypeMoreInfoDialog", "OnDismissServiceTypeInfoDialog", "LaunchFAQInBrowser", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$DisplayAssignmentDetails;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$LaunchFAQInBrowser;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$LaunchServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnCancelDialogForfeit;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmDialogForfeit;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmDialogForfeitAction;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmSubstitute;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnDismissServiceTypeInfoDialog;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnFAQClick;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnForfeitButtonPress;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnSubstituteButtonPress;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignmentDetailsEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$DisplayAssignmentDetails;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayAssignmentDetails extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final DisplayAssignmentDetails INSTANCE = new DisplayAssignmentDetails();

        private DisplayAssignmentDetails() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$LaunchFAQInBrowser;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchFAQInBrowser extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final LaunchFAQInBrowser INSTANCE = new LaunchFAQInBrowser();

        private LaunchFAQInBrowser() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$LaunchServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchServiceTypeMoreInfoDialog extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final LaunchServiceTypeMoreInfoDialog INSTANCE = new LaunchServiceTypeMoreInfoDialog();

        private LaunchServiceTypeMoreInfoDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnCancelDialogForfeit;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCancelDialogForfeit extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnCancelDialogForfeit INSTANCE = new OnCancelDialogForfeit();

        private OnCancelDialogForfeit() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmDialogForfeit;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConfirmDialogForfeit extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnConfirmDialogForfeit INSTANCE = new OnConfirmDialogForfeit();

        private OnConfirmDialogForfeit() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmDialogForfeitAction;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConfirmDialogForfeitAction extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnConfirmDialogForfeitAction INSTANCE = new OnConfirmDialogForfeitAction();

        private OnConfirmDialogForfeitAction() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnConfirmSubstitute;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConfirmSubstitute extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnConfirmSubstitute INSTANCE = new OnConfirmSubstitute();

        private OnConfirmSubstitute() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnDismissServiceTypeInfoDialog;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnDismissServiceTypeInfoDialog extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnDismissServiceTypeInfoDialog INSTANCE = new OnDismissServiceTypeInfoDialog();

        private OnDismissServiceTypeInfoDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnFAQClick;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFAQClick extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnFAQClick INSTANCE = new OnFAQClick();

        private OnFAQClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnForfeitButtonPress;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnForfeitButtonPress extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnForfeitButtonPress INSTANCE = new OnForfeitButtonPress();

        private OnForfeitButtonPress() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent$OnSubstituteButtonPress;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnSubstituteButtonPress extends AssignmentDetailsEvent {
        public static final int $stable = 0;
        public static final OnSubstituteButtonPress INSTANCE = new OnSubstituteButtonPress();

        private OnSubstituteButtonPress() {
            super(null);
        }
    }

    private AssignmentDetailsEvent() {
    }

    public /* synthetic */ AssignmentDetailsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
