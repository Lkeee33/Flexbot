package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen;", "", "<init>", "()V", "ListScreen", "CalendarScreen", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen$CalendarScreen;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen$ListScreen;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReservationsScreen {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen$CalendarScreen;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CalendarScreen extends ReservationsScreen {
        public static final int $stable = 0;
        public static final CalendarScreen INSTANCE = new CalendarScreen();

        private CalendarScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen$ListScreen;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/ReservationsScreen;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ListScreen extends ReservationsScreen {
        public static final int $stable = 0;
        public static final ListScreen INSTANCE = new ListScreen();

        private ListScreen() {
            super(null);
        }
    }

    private ReservationsScreen() {
    }

    public /* synthetic */ ReservationsScreen(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
