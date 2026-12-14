package com.amazon.rabbit.android.robot.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotMissionStatus.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"isComplete", "", "Lcom/amazon/rabbit/android/robot/data/RobotMissionStatus;", "(Lcom/amazon/rabbit/android/robot/data/RobotMissionStatus;)Z", "isInProgress", "progressPercent", "", "getProgressPercent", "(Lcom/amazon/rabbit/android/robot/data/RobotMissionStatus;)I", "PERCENTAGE_POINTS", "RabbitRobotDelivery-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RobotMissionStatusKt {
    private static final int PERCENTAGE_POINTS = 100;

    /* JADX INFO: compiled from: RobotMissionStatus.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RobotMissionStatus.values().length];
            try {
                iArr[RobotMissionStatus.FAILURE_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int getProgressPercent(RobotMissionStatus robotMissionStatus) {
        Intrinsics.checkNotNullParameter(robotMissionStatus, "<this>");
        if (WhenMappings.$EnumSwitchMapping$0[robotMissionStatus.ordinal()] == 1) {
            return 0;
        }
        return (robotMissionStatus.ordinal() * 100) / RobotMissionStatus.MISSION_COMPLETE.ordinal();
    }

    public static final boolean isComplete(RobotMissionStatus robotMissionStatus) {
        Intrinsics.checkNotNullParameter(robotMissionStatus, "<this>");
        return robotMissionStatus == RobotMissionStatus.RETURNING || robotMissionStatus == RobotMissionStatus.MISSION_COMPLETE;
    }

    public static final boolean isInProgress(RobotMissionStatus robotMissionStatus) {
        Intrinsics.checkNotNullParameter(robotMissionStatus, "<this>");
        return (robotMissionStatus == RobotMissionStatus.NOT_STARTED || robotMissionStatus == RobotMissionStatus.FAILURE_DETECTED) ? false : true;
    }
}
