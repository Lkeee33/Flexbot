package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotMissionStateUpdate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RobotMissionStateUpdate;", "", "missionId", "", "missionUpdate", "Lcom/amazon/helperdomainservice/messagebus/RobotMissionStatus;", "robotTransporterId", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/MissionFailureReason;", "(Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/RobotMissionStatus;Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/MissionFailureReason;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/MissionFailureReason;", "getMissionId", "()Ljava/lang/String;", "getMissionUpdate", "()Lcom/amazon/helperdomainservice/messagebus/RobotMissionStatus;", "getRobotTransporterId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RobotMissionStateUpdate {
    private final MissionFailureReason failureReason;
    private final String missionId;
    private final RobotMissionStatus missionUpdate;
    private final String robotTransporterId;

    public RobotMissionStateUpdate(String str, RobotMissionStatus robotMissionStatus, String str2) {
        this(str, robotMissionStatus, str2, null, 8, null);
    }

    public RobotMissionStateUpdate(String missionId, RobotMissionStatus missionUpdate, String robotTransporterId, MissionFailureReason missionFailureReason) {
        Intrinsics.checkParameterIsNotNull(missionId, "missionId");
        Intrinsics.checkParameterIsNotNull(missionUpdate, "missionUpdate");
        Intrinsics.checkParameterIsNotNull(robotTransporterId, "robotTransporterId");
        this.missionId = missionId;
        this.missionUpdate = missionUpdate;
        this.robotTransporterId = robotTransporterId;
        this.failureReason = missionFailureReason;
    }

    public /* synthetic */ RobotMissionStateUpdate(String str, RobotMissionStatus robotMissionStatus, String str2, MissionFailureReason missionFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, robotMissionStatus, str2, (i2 & 8) != 0 ? null : missionFailureReason);
    }

    public static /* synthetic */ RobotMissionStateUpdate copy$default(RobotMissionStateUpdate robotMissionStateUpdate, String str, RobotMissionStatus robotMissionStatus, String str2, MissionFailureReason missionFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = robotMissionStateUpdate.missionId;
        }
        if ((i2 & 2) != 0) {
            robotMissionStatus = robotMissionStateUpdate.missionUpdate;
        }
        if ((i2 & 4) != 0) {
            str2 = robotMissionStateUpdate.robotTransporterId;
        }
        if ((i2 & 8) != 0) {
            missionFailureReason = robotMissionStateUpdate.failureReason;
        }
        return robotMissionStateUpdate.copy(str, robotMissionStatus, str2, missionFailureReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMissionId() {
        return this.missionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RobotMissionStatus getMissionUpdate() {
        return this.missionUpdate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MissionFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final RobotMissionStateUpdate copy(String missionId, RobotMissionStatus missionUpdate, String robotTransporterId, MissionFailureReason failureReason) {
        Intrinsics.checkParameterIsNotNull(missionId, "missionId");
        Intrinsics.checkParameterIsNotNull(missionUpdate, "missionUpdate");
        Intrinsics.checkParameterIsNotNull(robotTransporterId, "robotTransporterId");
        return new RobotMissionStateUpdate(missionId, missionUpdate, robotTransporterId, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMissionStateUpdate)) {
            return false;
        }
        RobotMissionStateUpdate robotMissionStateUpdate = (RobotMissionStateUpdate) other;
        return Intrinsics.areEqual(this.missionId, robotMissionStateUpdate.missionId) && Intrinsics.areEqual(this.missionUpdate, robotMissionStateUpdate.missionUpdate) && Intrinsics.areEqual(this.robotTransporterId, robotMissionStateUpdate.robotTransporterId) && Intrinsics.areEqual(this.failureReason, robotMissionStateUpdate.failureReason);
    }

    public final MissionFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final RobotMissionStatus getMissionUpdate() {
        return this.missionUpdate;
    }

    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    public int hashCode() {
        String str = this.missionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        RobotMissionStatus robotMissionStatus = this.missionUpdate;
        int iHashCode2 = (iHashCode + (robotMissionStatus != null ? robotMissionStatus.hashCode() : 0)) * 31;
        String str2 = this.robotTransporterId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        MissionFailureReason missionFailureReason = this.failureReason;
        return iHashCode3 + (missionFailureReason != null ? missionFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "RobotMissionStateUpdate(missionId=" + this.missionId + ", missionUpdate=" + this.missionUpdate + ", robotTransporterId=" + this.robotTransporterId + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
