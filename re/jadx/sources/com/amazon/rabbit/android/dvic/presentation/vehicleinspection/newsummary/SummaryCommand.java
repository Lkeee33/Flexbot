package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTaskStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewSummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand;", "", "<init>", "()V", "UserConfirmed", "UserBackPressed", "CheckListCategorySelected", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$CheckListCategorySelected;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$UserConfirmed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SummaryCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: NewSummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$CheckListCategorySelected;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand;", "issueIds", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/IssueIds;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/IssueIds;)V", "getIssueIds", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/IssueIds;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckListCategorySelected extends SummaryCommand {
        public static final int $stable = 0;
        private final IssueIds issueIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckListCategorySelected(IssueIds issueIds) {
            super(null);
            Intrinsics.checkNotNullParameter(issueIds, "issueIds");
            this.issueIds = issueIds;
        }

        public static /* synthetic */ CheckListCategorySelected copy$default(CheckListCategorySelected checkListCategorySelected, IssueIds issueIds, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                issueIds = checkListCategorySelected.issueIds;
            }
            return checkListCategorySelected.copy(issueIds);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IssueIds getIssueIds() {
            return this.issueIds;
        }

        public final CheckListCategorySelected copy(IssueIds issueIds) {
            Intrinsics.checkNotNullParameter(issueIds, "issueIds");
            return new CheckListCategorySelected(issueIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckListCategorySelected) && Intrinsics.areEqual(this.issueIds, ((CheckListCategorySelected) other).issueIds);
        }

        public final IssueIds getIssueIds() {
            return this.issueIds;
        }

        public int hashCode() {
            return this.issueIds.hashCode();
        }

        public String toString() {
            return "CheckListCategorySelected(issueIds=" + this.issueIds + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NewSummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserBackPressed extends SummaryCommand {
        public static final int $stable = 0;
        public static final UserBackPressed INSTANCE = new UserBackPressed();

        private UserBackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NewSummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand$UserConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryCommand;", "inspectionTaskStatus", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;)V", "getInspectionTaskStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTaskStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserConfirmed extends SummaryCommand {
        public static final int $stable = 0;
        private final InspectionTaskStatus inspectionTaskStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserConfirmed(InspectionTaskStatus inspectionTaskStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(inspectionTaskStatus, "inspectionTaskStatus");
            this.inspectionTaskStatus = inspectionTaskStatus;
        }

        public static /* synthetic */ UserConfirmed copy$default(UserConfirmed userConfirmed, InspectionTaskStatus inspectionTaskStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inspectionTaskStatus = userConfirmed.inspectionTaskStatus;
            }
            return userConfirmed.copy(inspectionTaskStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InspectionTaskStatus getInspectionTaskStatus() {
            return this.inspectionTaskStatus;
        }

        public final UserConfirmed copy(InspectionTaskStatus inspectionTaskStatus) {
            Intrinsics.checkNotNullParameter(inspectionTaskStatus, "inspectionTaskStatus");
            return new UserConfirmed(inspectionTaskStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserConfirmed) && this.inspectionTaskStatus == ((UserConfirmed) other).inspectionTaskStatus;
        }

        public final InspectionTaskStatus getInspectionTaskStatus() {
            return this.inspectionTaskStatus;
        }

        public int hashCode() {
            return this.inspectionTaskStatus.hashCode();
        }

        public String toString() {
            return "UserConfirmed(inspectionTaskStatus=" + this.inspectionTaskStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SummaryCommand() {
    }

    public /* synthetic */ SummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
