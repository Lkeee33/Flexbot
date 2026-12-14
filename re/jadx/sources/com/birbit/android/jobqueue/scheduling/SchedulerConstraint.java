package com.birbit.android.jobqueue.scheduling;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes26.dex */
public final class SchedulerConstraint {
    public long delayInMs;
    public int networkStatus;
    public Long overrideDeadlineInMs;
    public String uuid;

    public final String toString() {
        StringBuilder sb = new StringBuilder("SchedulerConstraint{uuid='");
        sb.append(this.uuid);
        sb.append("', delayInMs=");
        sb.append(this.delayInMs);
        sb.append(", networkStatus=");
        sb.append(this.networkStatus);
        sb.append(", overrideDeadlineInMs=");
        return j$a$$ExternalSyntheticOutline0.m(sb, this.overrideDeadlineInMs, ", data=null}");
    }
}
