package com.iloq.lock.communication.sdk.api.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class LockProgrammingTask {
    public final LogType logType;
    public final String logicalLockId;
    public final String packetData;

    public LockProgrammingTask(String str, String str2, LogType logType) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.logicalLockId = str;
        this.packetData = str2;
        this.logType = logType;
    }

    public /* synthetic */ LockProgrammingTask(String str, String str2, LogType logType, int i2) {
        this((i2 & 1) != 0 ? null : str, str2, (i2 & 4) != 0 ? null : logType);
    }

    public static LockProgrammingTask copy$default(LockProgrammingTask lockProgrammingTask, String str, String str2, LogType logType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lockProgrammingTask.logicalLockId;
        }
        if ((i2 & 2) != 0) {
            str2 = lockProgrammingTask.packetData;
        }
        if ((i2 & 4) != 0) {
            logType = lockProgrammingTask.logType;
        }
        lockProgrammingTask.getClass();
        Intrinsics.checkNotNullParameter(str2, "");
        return new LockProgrammingTask(str, str2, logType);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LockProgrammingTask)) {
            return false;
        }
        LockProgrammingTask lockProgrammingTask = (LockProgrammingTask) obj;
        return Intrinsics.areEqual(this.logicalLockId, lockProgrammingTask.logicalLockId) && Intrinsics.areEqual(this.packetData, lockProgrammingTask.packetData) && this.logType == lockProgrammingTask.logType;
    }

    public final int hashCode() {
        String str = this.logicalLockId;
        int iHashCode = (this.packetData.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        LogType logType = this.logType;
        return iHashCode + (logType != null ? logType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LockProgrammingTask(logicalLockId=", this.logicalLockId, ", packetData=", this.packetData, ", logType=");
        sbM.append(this.logType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
