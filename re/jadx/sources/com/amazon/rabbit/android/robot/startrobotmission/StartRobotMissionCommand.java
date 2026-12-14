package com.amazon.rabbit.android.robot.startrobotmission;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.Q$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.StringRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.speedtracker.protocols.UserActionTrigger;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "", "<init>", "()V", "LoadData", "RequestStartMission", "RequestAbortMission", "LaunchTrackRobotMission", "LaunchWayfindingSelection", "PostTechnicalError", "ClearMission", "EnableStartMissionButton", "PostNoInternet", "ShowWaitingModal", "ShowOperationFailedModal", "ShowPermanentFailureModal", "DismissModal", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ClearMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$DismissModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$EnableStartMissionButton;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LaunchTrackRobotMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LaunchWayfindingSelection;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LoadData;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$PostNoInternet;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$PostTechnicalError;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$RequestAbortMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$RequestStartMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowOperationFailedModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowPermanentFailureModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowWaitingModal;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StartRobotMissionCommand {

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ClearMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "substopId", "", "<init>", "(Ljava/lang/String;)V", "getSubstopId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClearMission extends StartRobotMissionCommand {
        private final String substopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearMission(String substopId) {
            super(null);
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            this.substopId = substopId;
        }

        public static /* synthetic */ ClearMission copy$default(ClearMission clearMission, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = clearMission.substopId;
            }
            return clearMission.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        public final ClearMission copy(String substopId) {
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            return new ClearMission(substopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClearMission) && Intrinsics.areEqual(this.substopId, ((ClearMission) other).substopId);
        }

        public final String getSubstopId$RabbitRobotDelivery_Kotlin_release() {
            return this.substopId;
        }

        public int hashCode() {
            return this.substopId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ClearMission(substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$DismissModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DismissModal extends StartRobotMissionCommand {
        public static final DismissModal INSTANCE = new DismissModal();

        private DismissModal() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DismissModal);
        }

        public int hashCode() {
            return -1060880282;
        }

        public String toString() {
            return "DismissModal";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$EnableStartMissionButton;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EnableStartMissionButton extends StartRobotMissionCommand {
        public static final EnableStartMissionButton INSTANCE = new EnableStartMissionButton();

        private EnableStartMissionButton() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EnableStartMissionButton);
        }

        public int hashCode() {
            return 1827586850;
        }

        public String toString() {
            return "EnableStartMissionButton";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LaunchTrackRobotMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchTrackRobotMission extends StartRobotMissionCommand {
        public static final LaunchTrackRobotMission INSTANCE = new LaunchTrackRobotMission();

        private LaunchTrackRobotMission() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LaunchTrackRobotMission);
        }

        public int hashCode() {
            return -713637065;
        }

        public String toString() {
            return "LaunchTrackRobotMission";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LaunchWayfindingSelection;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "trigger", "Lcom/amazon/rabbit/speedtracker/protocols/UserActionTrigger;", "refresh", "", "<init>", "(Lcom/amazon/rabbit/speedtracker/protocols/UserActionTrigger;Z)V", "getTrigger$RabbitRobotDelivery_Kotlin_release", "()Lcom/amazon/rabbit/speedtracker/protocols/UserActionTrigger;", "getRefresh$RabbitRobotDelivery_Kotlin_release", "()Z", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchWayfindingSelection extends StartRobotMissionCommand {
        private final boolean refresh;
        private final UserActionTrigger trigger;

        /* JADX WARN: Multi-variable type inference failed */
        public LaunchWayfindingSelection() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchWayfindingSelection(UserActionTrigger trigger, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.trigger = trigger;
            this.refresh = z2;
        }

        public /* synthetic */ LaunchWayfindingSelection(UserActionTrigger userActionTrigger, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? UserActionTrigger.AUTO_ADVANCE : userActionTrigger, (i2 & 2) != 0 ? true : z2);
        }

        public static /* synthetic */ LaunchWayfindingSelection copy$default(LaunchWayfindingSelection launchWayfindingSelection, UserActionTrigger userActionTrigger, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                userActionTrigger = launchWayfindingSelection.trigger;
            }
            if ((i2 & 2) != 0) {
                z2 = launchWayfindingSelection.refresh;
            }
            return launchWayfindingSelection.copy(userActionTrigger, z2);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final UserActionTrigger getTrigger() {
            return this.trigger;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final boolean getRefresh() {
            return this.refresh;
        }

        public final LaunchWayfindingSelection copy(UserActionTrigger trigger, boolean refresh) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return new LaunchWayfindingSelection(trigger, refresh);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LaunchWayfindingSelection)) {
                return false;
            }
            LaunchWayfindingSelection launchWayfindingSelection = (LaunchWayfindingSelection) other;
            return this.trigger == launchWayfindingSelection.trigger && this.refresh == launchWayfindingSelection.refresh;
        }

        public final boolean getRefresh$RabbitRobotDelivery_Kotlin_release() {
            return this.refresh;
        }

        public final UserActionTrigger getTrigger$RabbitRobotDelivery_Kotlin_release() {
            return this.trigger;
        }

        public int hashCode() {
            return Boolean.hashCode(this.refresh) + (this.trigger.hashCode() * 31);
        }

        public String toString() {
            return "LaunchWayfindingSelection(trigger=" + this.trigger + ", refresh=" + this.refresh + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$LoadData;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "stopId", "", "substopId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStopId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "getSubstopId$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadData extends StartRobotMissionCommand {
        private final String stopId;
        private final String substopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadData(String stopId, String substopId) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            this.stopId = stopId;
            this.substopId = substopId;
        }

        public static /* synthetic */ LoadData copy$default(LoadData loadData, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = loadData.stopId;
            }
            if ((i2 & 2) != 0) {
                str2 = loadData.substopId;
            }
            return loadData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        public final LoadData copy(String stopId, String substopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            return new LoadData(stopId, substopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadData)) {
                return false;
            }
            LoadData loadData = (LoadData) other;
            return Intrinsics.areEqual(this.stopId, loadData.stopId) && Intrinsics.areEqual(this.substopId, loadData.substopId);
        }

        public final String getStopId$RabbitRobotDelivery_Kotlin_release() {
            return this.stopId;
        }

        public final String getSubstopId$RabbitRobotDelivery_Kotlin_release() {
            return this.substopId;
        }

        public int hashCode() {
            return this.substopId.hashCode() + (this.stopId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("LoadData(stopId=", this.stopId, ", substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$PostNoInternet;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostNoInternet extends StartRobotMissionCommand {
        public static final PostNoInternet INSTANCE = new PostNoInternet();

        private PostNoInternet() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PostNoInternet);
        }

        public int hashCode() {
            return -1695024571;
        }

        public String toString() {
            return "PostNoInternet";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$PostTechnicalError;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostTechnicalError extends StartRobotMissionCommand {
        public static final PostTechnicalError INSTANCE = new PostTechnicalError();

        private PostTechnicalError() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PostTechnicalError);
        }

        public int hashCode() {
            return 771882318;
        }

        public String toString() {
            return "PostTechnicalError";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b#J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÀ\u0003¢\u0006\u0002\b%J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÀ\u0003¢\u0006\u0002\b'J[\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0007HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$RequestAbortMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "awaitResponse", "", "timeoutMillis", "", "stopId", "", "substopId", "addressId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "<init>", "(ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAwaitResponse$RabbitRobotDelivery_Kotlin_release", "()Z", "getTimeoutMillis$RabbitRobotDelivery_Kotlin_release", "()J", "getStopId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "getSubstopId$RabbitRobotDelivery_Kotlin_release", "getAddressId$RabbitRobotDelivery_Kotlin_release", "getTrIds$RabbitRobotDelivery_Kotlin_release", "()Ljava/util/List;", "getScannableIds$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "component3", "component3$RabbitRobotDelivery_Kotlin_release", "component4", "component4$RabbitRobotDelivery_Kotlin_release", "component5", "component5$RabbitRobotDelivery_Kotlin_release", "component6", "component6$RabbitRobotDelivery_Kotlin_release", "component7", "component7$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestAbortMission extends StartRobotMissionCommand {
        private final String addressId;
        private final boolean awaitResponse;
        private final List<String> scannableIds;
        private final String stopId;
        private final String substopId;
        private final long timeoutMillis;
        private final List<String> trIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestAbortMission(boolean z2, long j2, String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            this.awaitResponse = z2;
            this.timeoutMillis = j2;
            this.stopId = stopId;
            this.substopId = substopId;
            this.addressId = addressId;
            this.trIds = trIds;
            this.scannableIds = scannableIds;
        }

        public /* synthetic */ RequestAbortMission(boolean z2, long j2, String str, String str2, String str3, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? 0L : j2, str, str2, str3, list, list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestAbortMission copy$default(RequestAbortMission requestAbortMission, boolean z2, long j2, String str, String str2, String str3, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = requestAbortMission.awaitResponse;
            }
            if ((i2 & 2) != 0) {
                j2 = requestAbortMission.timeoutMillis;
            }
            if ((i2 & 4) != 0) {
                str = requestAbortMission.stopId;
            }
            if ((i2 & 8) != 0) {
                str2 = requestAbortMission.substopId;
            }
            if ((i2 & 16) != 0) {
                str3 = requestAbortMission.addressId;
            }
            if ((i2 & 32) != 0) {
                list = requestAbortMission.trIds;
            }
            if ((i2 & 64) != 0) {
                list2 = requestAbortMission.scannableIds;
            }
            List list3 = list2;
            String str4 = str3;
            String str5 = str;
            return requestAbortMission.copy(z2, j2, str5, str2, str4, list, list3);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final boolean getAwaitResponse() {
            return this.awaitResponse;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final long getTimeoutMillis() {
            return this.timeoutMillis;
        }

        /* JADX INFO: renamed from: component3$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component4$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        /* JADX INFO: renamed from: component5$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        public final List<String> component6$RabbitRobotDelivery_Kotlin_release() {
            return this.trIds;
        }

        public final List<String> component7$RabbitRobotDelivery_Kotlin_release() {
            return this.scannableIds;
        }

        public final RequestAbortMission copy(boolean awaitResponse, long timeoutMillis, String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            return new RequestAbortMission(awaitResponse, timeoutMillis, stopId, substopId, addressId, trIds, scannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestAbortMission)) {
                return false;
            }
            RequestAbortMission requestAbortMission = (RequestAbortMission) other;
            return this.awaitResponse == requestAbortMission.awaitResponse && this.timeoutMillis == requestAbortMission.timeoutMillis && Intrinsics.areEqual(this.stopId, requestAbortMission.stopId) && Intrinsics.areEqual(this.substopId, requestAbortMission.substopId) && Intrinsics.areEqual(this.addressId, requestAbortMission.addressId) && Intrinsics.areEqual(this.trIds, requestAbortMission.trIds) && Intrinsics.areEqual(this.scannableIds, requestAbortMission.scannableIds);
        }

        public final String getAddressId$RabbitRobotDelivery_Kotlin_release() {
            return this.addressId;
        }

        public final boolean getAwaitResponse$RabbitRobotDelivery_Kotlin_release() {
            return this.awaitResponse;
        }

        public final List<String> getScannableIds$RabbitRobotDelivery_Kotlin_release() {
            return this.scannableIds;
        }

        public final String getStopId$RabbitRobotDelivery_Kotlin_release() {
            return this.stopId;
        }

        public final String getSubstopId$RabbitRobotDelivery_Kotlin_release() {
            return this.substopId;
        }

        public final long getTimeoutMillis$RabbitRobotDelivery_Kotlin_release() {
            return this.timeoutMillis;
        }

        public final List<String> getTrIds$RabbitRobotDelivery_Kotlin_release() {
            return this.trIds;
        }

        public int hashCode() {
            return this.scannableIds.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Boolean.hashCode(this.awaitResponse) * 31, 31, this.timeoutMillis), 31, this.stopId), 31, this.substopId), 31, this.addressId), 31, this.trIds);
        }

        public String toString() {
            boolean z2 = this.awaitResponse;
            long j2 = this.timeoutMillis;
            String str = this.stopId;
            String str2 = this.substopId;
            String str3 = this.addressId;
            List<String> list = this.trIds;
            List<String> list2 = this.scannableIds;
            StringBuilder sb = new StringBuilder("RequestAbortMission(awaitResponse=");
            sb.append(z2);
            sb.append(", timeoutMillis=");
            sb.append(j2);
            MetricSchema$$ExternalSyntheticOutline3.m(sb, ", stopId=", str, ", substopId=", str2);
            sb.append(", addressId=");
            sb.append(str3);
            sb.append(", trIds=");
            sb.append(list);
            sb.append(", scannableIds=");
            sb.append(list2);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b#J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÀ\u0003¢\u0006\u0002\b%J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÀ\u0003¢\u0006\u0002\b'J[\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0007HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$RequestStartMission;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "awaitResponse", "", "timeoutMillis", "", "stopId", "", "substopId", "addressId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "<init>", "(ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAwaitResponse$RabbitRobotDelivery_Kotlin_release", "()Z", "getTimeoutMillis$RabbitRobotDelivery_Kotlin_release", "()J", "getStopId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "getSubstopId$RabbitRobotDelivery_Kotlin_release", "getAddressId$RabbitRobotDelivery_Kotlin_release", "getTrIds$RabbitRobotDelivery_Kotlin_release", "()Ljava/util/List;", "getScannableIds$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "component3", "component3$RabbitRobotDelivery_Kotlin_release", "component4", "component4$RabbitRobotDelivery_Kotlin_release", "component5", "component5$RabbitRobotDelivery_Kotlin_release", "component6", "component6$RabbitRobotDelivery_Kotlin_release", "component7", "component7$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestStartMission extends StartRobotMissionCommand {
        private final String addressId;
        private final boolean awaitResponse;
        private final List<String> scannableIds;
        private final String stopId;
        private final String substopId;
        private final long timeoutMillis;
        private final List<String> trIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestStartMission(boolean z2, long j2, String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            this.awaitResponse = z2;
            this.timeoutMillis = j2;
            this.stopId = stopId;
            this.substopId = substopId;
            this.addressId = addressId;
            this.trIds = trIds;
            this.scannableIds = scannableIds;
        }

        public /* synthetic */ RequestStartMission(boolean z2, long j2, String str, String str2, String str3, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? 0L : j2, str, str2, str3, list, list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestStartMission copy$default(RequestStartMission requestStartMission, boolean z2, long j2, String str, String str2, String str3, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = requestStartMission.awaitResponse;
            }
            if ((i2 & 2) != 0) {
                j2 = requestStartMission.timeoutMillis;
            }
            if ((i2 & 4) != 0) {
                str = requestStartMission.stopId;
            }
            if ((i2 & 8) != 0) {
                str2 = requestStartMission.substopId;
            }
            if ((i2 & 16) != 0) {
                str3 = requestStartMission.addressId;
            }
            if ((i2 & 32) != 0) {
                list = requestStartMission.trIds;
            }
            if ((i2 & 64) != 0) {
                list2 = requestStartMission.scannableIds;
            }
            List list3 = list2;
            String str4 = str3;
            String str5 = str;
            return requestStartMission.copy(z2, j2, str5, str2, str4, list, list3);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final boolean getAwaitResponse() {
            return this.awaitResponse;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final long getTimeoutMillis() {
            return this.timeoutMillis;
        }

        /* JADX INFO: renamed from: component3$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component4$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        /* JADX INFO: renamed from: component5$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        public final List<String> component6$RabbitRobotDelivery_Kotlin_release() {
            return this.trIds;
        }

        public final List<String> component7$RabbitRobotDelivery_Kotlin_release() {
            return this.scannableIds;
        }

        public final RequestStartMission copy(boolean awaitResponse, long timeoutMillis, String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            return new RequestStartMission(awaitResponse, timeoutMillis, stopId, substopId, addressId, trIds, scannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestStartMission)) {
                return false;
            }
            RequestStartMission requestStartMission = (RequestStartMission) other;
            return this.awaitResponse == requestStartMission.awaitResponse && this.timeoutMillis == requestStartMission.timeoutMillis && Intrinsics.areEqual(this.stopId, requestStartMission.stopId) && Intrinsics.areEqual(this.substopId, requestStartMission.substopId) && Intrinsics.areEqual(this.addressId, requestStartMission.addressId) && Intrinsics.areEqual(this.trIds, requestStartMission.trIds) && Intrinsics.areEqual(this.scannableIds, requestStartMission.scannableIds);
        }

        public final String getAddressId$RabbitRobotDelivery_Kotlin_release() {
            return this.addressId;
        }

        public final boolean getAwaitResponse$RabbitRobotDelivery_Kotlin_release() {
            return this.awaitResponse;
        }

        public final List<String> getScannableIds$RabbitRobotDelivery_Kotlin_release() {
            return this.scannableIds;
        }

        public final String getStopId$RabbitRobotDelivery_Kotlin_release() {
            return this.stopId;
        }

        public final String getSubstopId$RabbitRobotDelivery_Kotlin_release() {
            return this.substopId;
        }

        public final long getTimeoutMillis$RabbitRobotDelivery_Kotlin_release() {
            return this.timeoutMillis;
        }

        public final List<String> getTrIds$RabbitRobotDelivery_Kotlin_release() {
            return this.trIds;
        }

        public int hashCode() {
            return this.scannableIds.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Boolean.hashCode(this.awaitResponse) * 31, 31, this.timeoutMillis), 31, this.stopId), 31, this.substopId), 31, this.addressId), 31, this.trIds);
        }

        public String toString() {
            boolean z2 = this.awaitResponse;
            long j2 = this.timeoutMillis;
            String str = this.stopId;
            String str2 = this.substopId;
            String str3 = this.addressId;
            List<String> list = this.trIds;
            List<String> list2 = this.scannableIds;
            StringBuilder sb = new StringBuilder("RequestStartMission(awaitResponse=");
            sb.append(z2);
            sb.append(", timeoutMillis=");
            sb.append(j2);
            MetricSchema$$ExternalSyntheticOutline3.m(sb, ", stopId=", str, ", substopId=", str2);
            sb.append(", addressId=");
            sb.append(str3);
            sb.append(", trIds=");
            sb.append(list);
            sb.append(", scannableIds=");
            sb.append(list2);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001bJ;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowOperationFailedModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "alertMessage", "", "primaryButtonText", "secondaryButtonText", "primaryEvent", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;", "secondaryEvent", "<init>", "(IIILcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;)V", "getAlertMessage$RabbitRobotDelivery_Kotlin_release", "()I", "getPrimaryButtonText$RabbitRobotDelivery_Kotlin_release", "getSecondaryButtonText$RabbitRobotDelivery_Kotlin_release", "getPrimaryEvent$RabbitRobotDelivery_Kotlin_release", "()Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;", "getSecondaryEvent$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "component3", "component3$RabbitRobotDelivery_Kotlin_release", "component4", "component4$RabbitRobotDelivery_Kotlin_release", "component5", "component5$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowOperationFailedModal extends StartRobotMissionCommand {

        @StringRes
        private final int alertMessage;

        @StringRes
        private final int primaryButtonText;
        private final StartRobotMissionEvent primaryEvent;

        @StringRes
        private final int secondaryButtonText;
        private final StartRobotMissionEvent secondaryEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowOperationFailedModal(int i2, int i3, int i4, StartRobotMissionEvent primaryEvent, StartRobotMissionEvent secondaryEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryEvent, "primaryEvent");
            Intrinsics.checkNotNullParameter(secondaryEvent, "secondaryEvent");
            this.alertMessage = i2;
            this.primaryButtonText = i3;
            this.secondaryButtonText = i4;
            this.primaryEvent = primaryEvent;
            this.secondaryEvent = secondaryEvent;
        }

        public static /* synthetic */ ShowOperationFailedModal copy$default(ShowOperationFailedModal showOperationFailedModal, int i2, int i3, int i4, StartRobotMissionEvent startRobotMissionEvent, StartRobotMissionEvent startRobotMissionEvent2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = showOperationFailedModal.alertMessage;
            }
            if ((i5 & 2) != 0) {
                i3 = showOperationFailedModal.primaryButtonText;
            }
            if ((i5 & 4) != 0) {
                i4 = showOperationFailedModal.secondaryButtonText;
            }
            if ((i5 & 8) != 0) {
                startRobotMissionEvent = showOperationFailedModal.primaryEvent;
            }
            if ((i5 & 16) != 0) {
                startRobotMissionEvent2 = showOperationFailedModal.secondaryEvent;
            }
            StartRobotMissionEvent startRobotMissionEvent3 = startRobotMissionEvent2;
            int i6 = i4;
            return showOperationFailedModal.copy(i2, i3, i6, startRobotMissionEvent, startRobotMissionEvent3);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getAlertMessage() {
            return this.alertMessage;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component3$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getSecondaryButtonText() {
            return this.secondaryButtonText;
        }

        /* JADX INFO: renamed from: component4$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final StartRobotMissionEvent getPrimaryEvent() {
            return this.primaryEvent;
        }

        /* JADX INFO: renamed from: component5$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final StartRobotMissionEvent getSecondaryEvent() {
            return this.secondaryEvent;
        }

        public final ShowOperationFailedModal copy(int alertMessage, int primaryButtonText, int secondaryButtonText, StartRobotMissionEvent primaryEvent, StartRobotMissionEvent secondaryEvent) {
            Intrinsics.checkNotNullParameter(primaryEvent, "primaryEvent");
            Intrinsics.checkNotNullParameter(secondaryEvent, "secondaryEvent");
            return new ShowOperationFailedModal(alertMessage, primaryButtonText, secondaryButtonText, primaryEvent, secondaryEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowOperationFailedModal)) {
                return false;
            }
            ShowOperationFailedModal showOperationFailedModal = (ShowOperationFailedModal) other;
            return this.alertMessage == showOperationFailedModal.alertMessage && this.primaryButtonText == showOperationFailedModal.primaryButtonText && this.secondaryButtonText == showOperationFailedModal.secondaryButtonText && Intrinsics.areEqual(this.primaryEvent, showOperationFailedModal.primaryEvent) && Intrinsics.areEqual(this.secondaryEvent, showOperationFailedModal.secondaryEvent);
        }

        public final int getAlertMessage$RabbitRobotDelivery_Kotlin_release() {
            return this.alertMessage;
        }

        public final int getPrimaryButtonText$RabbitRobotDelivery_Kotlin_release() {
            return this.primaryButtonText;
        }

        public final StartRobotMissionEvent getPrimaryEvent$RabbitRobotDelivery_Kotlin_release() {
            return this.primaryEvent;
        }

        public final int getSecondaryButtonText$RabbitRobotDelivery_Kotlin_release() {
            return this.secondaryButtonText;
        }

        public final StartRobotMissionEvent getSecondaryEvent$RabbitRobotDelivery_Kotlin_release() {
            return this.secondaryEvent;
        }

        public int hashCode() {
            return this.secondaryEvent.hashCode() + ((this.primaryEvent.hashCode() + F$$ExternalSyntheticOutline0.m(this.secondaryButtonText, F$$ExternalSyntheticOutline0.m(this.primaryButtonText, Integer.hashCode(this.alertMessage) * 31, 31), 31)) * 31);
        }

        public String toString() {
            int i2 = this.alertMessage;
            int i3 = this.primaryButtonText;
            int i4 = this.secondaryButtonText;
            StartRobotMissionEvent startRobotMissionEvent = this.primaryEvent;
            StartRobotMissionEvent startRobotMissionEvent2 = this.secondaryEvent;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("ShowOperationFailedModal(alertMessage=", i2, ", primaryButtonText=", i3, ", secondaryButtonText=");
            sbM.append(i4);
            sbM.append(", primaryEvent=");
            sbM.append(startRobotMissionEvent);
            sbM.append(", secondaryEvent=");
            sbM.append(startRobotMissionEvent2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowPermanentFailureModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "titleMessage", "", "alertMessage", "primaryButtonText", "primaryEvent", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;", "<init>", "(IIILcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;)V", "getTitleMessage$RabbitRobotDelivery_Kotlin_release", "()I", "getAlertMessage$RabbitRobotDelivery_Kotlin_release", "getPrimaryButtonText$RabbitRobotDelivery_Kotlin_release", "getPrimaryEvent$RabbitRobotDelivery_Kotlin_release", "()Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionEvent;", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "component3", "component3$RabbitRobotDelivery_Kotlin_release", "component4", "component4$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowPermanentFailureModal extends StartRobotMissionCommand {

        @StringRes
        private final int alertMessage;

        @StringRes
        private final int primaryButtonText;
        private final StartRobotMissionEvent primaryEvent;

        @StringRes
        private final int titleMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowPermanentFailureModal(int i2, int i3, int i4, StartRobotMissionEvent primaryEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryEvent, "primaryEvent");
            this.titleMessage = i2;
            this.alertMessage = i3;
            this.primaryButtonText = i4;
            this.primaryEvent = primaryEvent;
        }

        public static /* synthetic */ ShowPermanentFailureModal copy$default(ShowPermanentFailureModal showPermanentFailureModal, int i2, int i3, int i4, StartRobotMissionEvent startRobotMissionEvent, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = showPermanentFailureModal.titleMessage;
            }
            if ((i5 & 2) != 0) {
                i3 = showPermanentFailureModal.alertMessage;
            }
            if ((i5 & 4) != 0) {
                i4 = showPermanentFailureModal.primaryButtonText;
            }
            if ((i5 & 8) != 0) {
                startRobotMissionEvent = showPermanentFailureModal.primaryEvent;
            }
            return showPermanentFailureModal.copy(i2, i3, i4, startRobotMissionEvent);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getTitleMessage() {
            return this.titleMessage;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getAlertMessage() {
            return this.alertMessage;
        }

        /* JADX INFO: renamed from: component3$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final int getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component4$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final StartRobotMissionEvent getPrimaryEvent() {
            return this.primaryEvent;
        }

        public final ShowPermanentFailureModal copy(int titleMessage, int alertMessage, int primaryButtonText, StartRobotMissionEvent primaryEvent) {
            Intrinsics.checkNotNullParameter(primaryEvent, "primaryEvent");
            return new ShowPermanentFailureModal(titleMessage, alertMessage, primaryButtonText, primaryEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowPermanentFailureModal)) {
                return false;
            }
            ShowPermanentFailureModal showPermanentFailureModal = (ShowPermanentFailureModal) other;
            return this.titleMessage == showPermanentFailureModal.titleMessage && this.alertMessage == showPermanentFailureModal.alertMessage && this.primaryButtonText == showPermanentFailureModal.primaryButtonText && Intrinsics.areEqual(this.primaryEvent, showPermanentFailureModal.primaryEvent);
        }

        public final int getAlertMessage$RabbitRobotDelivery_Kotlin_release() {
            return this.alertMessage;
        }

        public final int getPrimaryButtonText$RabbitRobotDelivery_Kotlin_release() {
            return this.primaryButtonText;
        }

        public final StartRobotMissionEvent getPrimaryEvent$RabbitRobotDelivery_Kotlin_release() {
            return this.primaryEvent;
        }

        public final int getTitleMessage$RabbitRobotDelivery_Kotlin_release() {
            return this.titleMessage;
        }

        public int hashCode() {
            return this.primaryEvent.hashCode() + F$$ExternalSyntheticOutline0.m(this.primaryButtonText, F$$ExternalSyntheticOutline0.m(this.alertMessage, Integer.hashCode(this.titleMessage) * 31, 31), 31);
        }

        public String toString() {
            int i2 = this.titleMessage;
            int i3 = this.alertMessage;
            int i4 = this.primaryButtonText;
            StartRobotMissionEvent startRobotMissionEvent = this.primaryEvent;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("ShowPermanentFailureModal(titleMessage=", i2, ", alertMessage=", i3, ", primaryButtonText=");
            sbM.append(i4);
            sbM.append(", primaryEvent=");
            sbM.append(startRobotMissionEvent);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand$ShowWaitingModal;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionCommand;", "timeoutMillis", "", "<init>", "(J)V", "getTimeoutMillis$RabbitRobotDelivery_Kotlin_release", "()J", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowWaitingModal extends StartRobotMissionCommand {
        private final long timeoutMillis;

        public ShowWaitingModal(long j2) {
            super(null);
            this.timeoutMillis = j2;
        }

        public static /* synthetic */ ShowWaitingModal copy$default(ShowWaitingModal showWaitingModal, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = showWaitingModal.timeoutMillis;
            }
            return showWaitingModal.copy(j2);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final long getTimeoutMillis() {
            return this.timeoutMillis;
        }

        public final ShowWaitingModal copy(long timeoutMillis) {
            return new ShowWaitingModal(timeoutMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowWaitingModal) && this.timeoutMillis == ((ShowWaitingModal) other).timeoutMillis;
        }

        public final long getTimeoutMillis$RabbitRobotDelivery_Kotlin_release() {
            return this.timeoutMillis;
        }

        public int hashCode() {
            return Long.hashCode(this.timeoutMillis);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.timeoutMillis, "ShowWaitingModal(timeoutMillis=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private StartRobotMissionCommand() {
    }

    public /* synthetic */ StartRobotMissionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
