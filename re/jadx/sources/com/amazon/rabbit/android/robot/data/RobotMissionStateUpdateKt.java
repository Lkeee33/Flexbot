package com.amazon.rabbit.android.robot.data;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotMissionStateUpdate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toRobotMissionStatus", "Lcom/amazon/rabbit/android/robot/data/RobotMissionStatus;", "", "RabbitRobotDelivery-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RobotMissionStateUpdateKt {
    public static final RobotMissionStatus toRobotMissionStatus(String str) {
        RobotMissionStatus next;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Iterator<RobotMissionStatus> it = RobotMissionStatus.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(next.name(), str)) {
                return next;
            }
        }
        next = null;
        return next;
    }
}
