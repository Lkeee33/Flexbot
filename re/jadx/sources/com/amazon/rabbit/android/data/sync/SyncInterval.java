package com.amazon.rabbit.android.data.sync;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SyncIntervalFactory.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SyncInterval;", "", "startDelay", "", "interval", "priorityInterval", "<init>", "(JJJ)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SyncInterval {
    public static final int $stable = 0;
    public final long interval;
    public final long priorityInterval;
    public final long startDelay;

    public SyncInterval(long j2, long j3, long j4) {
        this.startDelay = j2;
        this.interval = j3;
        this.priorityInterval = j4;
    }

    public static /* synthetic */ SyncInterval copy$default(SyncInterval syncInterval, long j2, long j3, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = syncInterval.startDelay;
        }
        long j5 = j2;
        if ((i2 & 2) != 0) {
            j3 = syncInterval.interval;
        }
        long j6 = j3;
        if ((i2 & 4) != 0) {
            j4 = syncInterval.priorityInterval;
        }
        return syncInterval.copy(j5, j6, j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartDelay() {
        return this.startDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInterval() {
        return this.interval;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPriorityInterval() {
        return this.priorityInterval;
    }

    public final SyncInterval copy(long startDelay, long interval, long priorityInterval) {
        return new SyncInterval(startDelay, interval, priorityInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncInterval)) {
            return false;
        }
        SyncInterval syncInterval = (SyncInterval) other;
        return this.startDelay == syncInterval.startDelay && this.interval == syncInterval.interval && this.priorityInterval == syncInterval.priorityInterval;
    }

    public int hashCode() {
        return Long.hashCode(this.priorityInterval) + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.startDelay) * 31, 31, this.interval);
    }

    public String toString() {
        long j2 = this.startDelay;
        long j3 = this.interval;
        long j4 = this.priorityInterval;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "SyncInterval(startDelay=", ", interval=");
        sbM.append(j3);
        return F$$ExternalSyntheticOutline2.m(j4, ", priorityInterval=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
