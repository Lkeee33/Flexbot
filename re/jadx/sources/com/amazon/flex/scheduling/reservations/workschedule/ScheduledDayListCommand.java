package com.amazon.flex.scheduling.reservations.workschedule;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.reservations.workschedule.data.ScheduledAssignmentModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledDayListInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand;", "", "<init>", "()V", "GetScheduleAttributes", "ObserveScheduledAssignments", "Refresh", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$GetScheduleAttributes;", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$ObserveScheduledAssignments;", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$Refresh;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScheduledDayListCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScheduledDayListInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$GetScheduleAttributes;", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand;", "assignmentModel", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "<init>", "(Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;)V", "getAssignmentModel", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetScheduleAttributes extends ScheduledDayListCommand {
        public static final int $stable = 8;
        private final ScheduledAssignmentModel assignmentModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetScheduleAttributes(ScheduledAssignmentModel assignmentModel) {
            super(null);
            Intrinsics.checkNotNullParameter(assignmentModel, "assignmentModel");
            this.assignmentModel = assignmentModel;
        }

        public static /* synthetic */ GetScheduleAttributes copy$default(GetScheduleAttributes getScheduleAttributes, ScheduledAssignmentModel scheduledAssignmentModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scheduledAssignmentModel = getScheduleAttributes.assignmentModel;
            }
            return getScheduleAttributes.copy(scheduledAssignmentModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScheduledAssignmentModel getAssignmentModel() {
            return this.assignmentModel;
        }

        public final GetScheduleAttributes copy(ScheduledAssignmentModel assignmentModel) {
            Intrinsics.checkNotNullParameter(assignmentModel, "assignmentModel");
            return new GetScheduleAttributes(assignmentModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetScheduleAttributes) && Intrinsics.areEqual(this.assignmentModel, ((GetScheduleAttributes) other).assignmentModel);
        }

        public final ScheduledAssignmentModel getAssignmentModel() {
            return this.assignmentModel;
        }

        public int hashCode() {
            return this.assignmentModel.hashCode();
        }

        public String toString() {
            return "GetScheduleAttributes(assignmentModel=" + this.assignmentModel + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScheduledDayListInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$ObserveScheduledAssignments;", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ObserveScheduledAssignments extends ScheduledDayListCommand {
        public static final int $stable = 0;
        public static final ObserveScheduledAssignments INSTANCE = new ObserveScheduledAssignments();

        private ObserveScheduledAssignments() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScheduledDayListInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand$Refresh;", "Lcom/amazon/flex/scheduling/reservations/workschedule/ScheduledDayListCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Refresh extends ScheduledDayListCommand {
        public static final int $stable = 0;
        public static final Refresh INSTANCE = new Refresh();

        private Refresh() {
            super(null);
        }
    }

    private ScheduledDayListCommand() {
    }

    public /* synthetic */ ScheduledDayListCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
