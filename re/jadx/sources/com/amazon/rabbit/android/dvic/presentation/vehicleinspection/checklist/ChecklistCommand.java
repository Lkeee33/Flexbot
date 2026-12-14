package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.checklist;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "", "<init>", "()V", "UserProceed", "UserBackPressed", "ReturnToSummary", "ReloadTitle", "UserCheckedIssue", "UserUnCheckedIssue", "InitializeNaviDialog", "AttachNaviDialog", "DetachNaviDialog", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$ReturnToSummary;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserCheckedIssue;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserProceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserUnCheckedIssue;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChecklistCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachNaviDialog extends ChecklistCommand {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachNaviDialog extends ChecklistCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitializeNaviDialog extends ChecklistCommand {
        public static final int $stable = 0;
        public static final InitializeNaviDialog INSTANCE = new InitializeNaviDialog();

        private InitializeNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReloadTitle extends ChecklistCommand {
        public static final int $stable = 0;
        public static final ReloadTitle INSTANCE = new ReloadTitle();

        private ReloadTitle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReloadTitle);
        }

        public int hashCode() {
            return 1319196052;
        }

        public String toString() {
            return "ReloadTitle";
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$ReturnToSummary;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnToSummary extends ChecklistCommand {
        public static final int $stable = 0;
        public static final ReturnToSummary INSTANCE = new ReturnToSummary();

        private ReturnToSummary() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReturnToSummary);
        }

        public int hashCode() {
            return -1979870160;
        }

        public String toString() {
            return "ReturnToSummary";
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserBackPressed extends ChecklistCommand {
        public static final int $stable = 0;
        public static final UserBackPressed INSTANCE = new UserBackPressed();

        private UserBackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserBackPressed);
        }

        public int hashCode() {
            return -91154619;
        }

        public String toString() {
            return "UserBackPressed";
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserCheckedIssue;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "checkListDescription", "", "checklistItemId", "photoId", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "getCheckListDescription", "()Ljava/lang/String;", "getChecklistItemId", "getPhotoId", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserCheckedIssue extends ChecklistCommand {
        public static final int $stable = 8;
        private final String checkListDescription;
        private final String checklistItemId;
        private final UUID photoId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserCheckedIssue(String checkListDescription, String checklistItemId, UUID uuid) {
            super(null);
            Intrinsics.checkNotNullParameter(checkListDescription, "checkListDescription");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            this.checkListDescription = checkListDescription;
            this.checklistItemId = checklistItemId;
            this.photoId = uuid;
        }

        public static /* synthetic */ UserCheckedIssue copy$default(UserCheckedIssue userCheckedIssue, String str, String str2, UUID uuid, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = userCheckedIssue.checkListDescription;
            }
            if ((i2 & 2) != 0) {
                str2 = userCheckedIssue.checklistItemId;
            }
            if ((i2 & 4) != 0) {
                uuid = userCheckedIssue.photoId;
            }
            return userCheckedIssue.copy(str, str2, uuid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCheckListDescription() {
            return this.checkListDescription;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UUID getPhotoId() {
            return this.photoId;
        }

        public final UserCheckedIssue copy(String checkListDescription, String checklistItemId, UUID photoId) {
            Intrinsics.checkNotNullParameter(checkListDescription, "checkListDescription");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            return new UserCheckedIssue(checkListDescription, checklistItemId, photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserCheckedIssue)) {
                return false;
            }
            UserCheckedIssue userCheckedIssue = (UserCheckedIssue) other;
            return Intrinsics.areEqual(this.checkListDescription, userCheckedIssue.checkListDescription) && Intrinsics.areEqual(this.checklistItemId, userCheckedIssue.checklistItemId) && Intrinsics.areEqual(this.photoId, userCheckedIssue.photoId);
        }

        public final String getCheckListDescription() {
            return this.checkListDescription;
        }

        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        public final UUID getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.checkListDescription.hashCode() * 31, 31, this.checklistItemId);
            UUID uuid = this.photoId;
            return iM + (uuid == null ? 0 : uuid.hashCode());
        }

        public String toString() {
            String str = this.checkListDescription;
            String str2 = this.checklistItemId;
            UUID uuid = this.photoId;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UserCheckedIssue(checkListDescription=", str, ", checklistItemId=", str2, ", photoId=");
            sbM.append(uuid);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserProceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserProceed extends ChecklistCommand {
        public static final int $stable = 0;
        public static final UserProceed INSTANCE = new UserProceed();

        private UserProceed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserProceed);
        }

        public int hashCode() {
            return 690719672;
        }

        public String toString() {
            return "UserProceed";
        }
    }

    /* JADX INFO: compiled from: ChecklistContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand$UserUnCheckedIssue;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/checklist/ChecklistCommand;", ViewProps.POSITION, "", "checkListDescription", "", "checklistItemId", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getPosition", "()I", "getCheckListDescription", "()Ljava/lang/String;", "getChecklistItemId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserUnCheckedIssue extends ChecklistCommand {
        public static final int $stable = 0;
        private final String checkListDescription;
        private final String checklistItemId;
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserUnCheckedIssue(int i2, String checkListDescription, String checklistItemId) {
            super(null);
            Intrinsics.checkNotNullParameter(checkListDescription, "checkListDescription");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            this.position = i2;
            this.checkListDescription = checkListDescription;
            this.checklistItemId = checklistItemId;
        }

        public static /* synthetic */ UserUnCheckedIssue copy$default(UserUnCheckedIssue userUnCheckedIssue, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = userUnCheckedIssue.position;
            }
            if ((i3 & 2) != 0) {
                str = userUnCheckedIssue.checkListDescription;
            }
            if ((i3 & 4) != 0) {
                str2 = userUnCheckedIssue.checklistItemId;
            }
            return userUnCheckedIssue.copy(i2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCheckListDescription() {
            return this.checkListDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        public final UserUnCheckedIssue copy(int position, String checkListDescription, String checklistItemId) {
            Intrinsics.checkNotNullParameter(checkListDescription, "checkListDescription");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            return new UserUnCheckedIssue(position, checkListDescription, checklistItemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserUnCheckedIssue)) {
                return false;
            }
            UserUnCheckedIssue userUnCheckedIssue = (UserUnCheckedIssue) other;
            return this.position == userUnCheckedIssue.position && Intrinsics.areEqual(this.checkListDescription, userUnCheckedIssue.checkListDescription) && Intrinsics.areEqual(this.checklistItemId, userUnCheckedIssue.checklistItemId);
        }

        public final String getCheckListDescription() {
            return this.checkListDescription;
        }

        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return this.checklistItemId.hashCode() + c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.position) * 31, 31, this.checkListDescription);
        }

        public String toString() {
            int i2 = this.position;
            String str = this.checkListDescription;
            return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "UserUnCheckedIssue(position=", ", checkListDescription=", str, ", checklistItemId="), this.checklistItemId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ChecklistCommand() {
    }

    public /* synthetic */ ChecklistCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
