package com.amazon.rabbit.android.robot.data;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotMissionStateUpdate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/robot/data/RobotMissionStateUpdate;", "", "missionId", "", "robotTransporterId", "missionUpdate", "failureReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMissionId", "()Ljava/lang/String;", "getRobotTransporterId", "getMissionUpdate", "getFailureReason", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RobotMissionStateUpdate {
    private final String failureReason;
    private final String missionId;
    private final String missionUpdate;
    private final String robotTransporterId;

    public RobotMissionStateUpdate(String missionId, String robotTransporterId, String missionUpdate, String str) {
        Intrinsics.checkNotNullParameter(missionId, "missionId");
        Intrinsics.checkNotNullParameter(robotTransporterId, "robotTransporterId");
        Intrinsics.checkNotNullParameter(missionUpdate, "missionUpdate");
        this.missionId = missionId;
        this.robotTransporterId = robotTransporterId;
        this.missionUpdate = missionUpdate;
        this.failureReason = str;
    }

    public /* synthetic */ RobotMissionStateUpdate(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ RobotMissionStateUpdate copy$default(RobotMissionStateUpdate robotMissionStateUpdate, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = robotMissionStateUpdate.missionId;
        }
        if ((i2 & 2) != 0) {
            str2 = robotMissionStateUpdate.robotTransporterId;
        }
        if ((i2 & 4) != 0) {
            str3 = robotMissionStateUpdate.missionUpdate;
        }
        if ((i2 & 8) != 0) {
            str4 = robotMissionStateUpdate.failureReason;
        }
        return robotMissionStateUpdate.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMissionId() {
        return this.missionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMissionUpdate() {
        return this.missionUpdate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    public final RobotMissionStateUpdate copy(String missionId, String robotTransporterId, String missionUpdate, String failureReason) {
        Intrinsics.checkNotNullParameter(missionId, "missionId");
        Intrinsics.checkNotNullParameter(robotTransporterId, "robotTransporterId");
        Intrinsics.checkNotNullParameter(missionUpdate, "missionUpdate");
        return new RobotMissionStateUpdate(missionId, robotTransporterId, missionUpdate, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMissionStateUpdate)) {
            return false;
        }
        RobotMissionStateUpdate robotMissionStateUpdate = (RobotMissionStateUpdate) other;
        return Intrinsics.areEqual(this.missionId, robotMissionStateUpdate.missionId) && Intrinsics.areEqual(this.robotTransporterId, robotMissionStateUpdate.robotTransporterId) && Intrinsics.areEqual(this.missionUpdate, robotMissionStateUpdate.missionUpdate) && Intrinsics.areEqual(this.failureReason, robotMissionStateUpdate.failureReason);
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final String getMissionUpdate() {
        return this.missionUpdate;
    }

    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.missionId.hashCode() * 31, 31, this.robotTransporterId), 31, this.missionUpdate);
        String str = this.failureReason;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.missionId;
        String str2 = this.robotTransporterId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RobotMissionStateUpdate(missionId=", str, ", robotTransporterId=", str2, ", missionUpdate="), this.missionUpdate, ", failureReason=", this.failureReason, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
