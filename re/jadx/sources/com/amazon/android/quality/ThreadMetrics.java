package com.amazon.android.quality;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThreadMetrics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/android/quality/ThreadMetrics;", "Lcom/amazon/android/quality/QualityMetrics;", "threadTotalCount", "", "topThreadCounts", "", "Lkotlin/Pair;", "", "<init>", "(ILjava/util/List;)V", "getThreadTotalCount", "()I", "getTopThreadCounts", "()Ljava/util/List;", "sum", "other", "max", "component1", "component2", "copy", "equals", "", "", "hashCode", "toString", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThreadMetrics implements QualityMetrics<ThreadMetrics> {
    private final int threadTotalCount;
    private final List<Pair<String, Integer>> topThreadCounts;

    public ThreadMetrics(int i2, List<Pair<String, Integer>> topThreadCounts) {
        Intrinsics.checkNotNullParameter(topThreadCounts, "topThreadCounts");
        this.threadTotalCount = i2;
        this.topThreadCounts = topThreadCounts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThreadMetrics copy$default(ThreadMetrics threadMetrics, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = threadMetrics.threadTotalCount;
        }
        if ((i3 & 2) != 0) {
            list = threadMetrics.topThreadCounts;
        }
        return threadMetrics.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getThreadTotalCount() {
        return this.threadTotalCount;
    }

    public final List<Pair<String, Integer>> component2() {
        return this.topThreadCounts;
    }

    public final ThreadMetrics copy(int threadTotalCount, List<Pair<String, Integer>> topThreadCounts) {
        Intrinsics.checkNotNullParameter(topThreadCounts, "topThreadCounts");
        return new ThreadMetrics(threadTotalCount, topThreadCounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThreadMetrics)) {
            return false;
        }
        ThreadMetrics threadMetrics = (ThreadMetrics) other;
        return this.threadTotalCount == threadMetrics.threadTotalCount && Intrinsics.areEqual(this.topThreadCounts, threadMetrics.topThreadCounts);
    }

    public final int getThreadTotalCount() {
        return this.threadTotalCount;
    }

    public final List<Pair<String, Integer>> getTopThreadCounts() {
        return this.topThreadCounts;
    }

    public int hashCode() {
        return this.topThreadCounts.hashCode() + (Integer.hashCode(this.threadTotalCount) * 31);
    }

    @Override // com.amazon.android.quality.QualityMetrics
    public ThreadMetrics max(ThreadMetrics other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.threadTotalCount > other.threadTotalCount ? this : other;
    }

    @Override // com.amazon.android.quality.QualityMetrics
    public ThreadMetrics sum(ThreadMetrics other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other;
    }

    public String toString() {
        return "ThreadMetrics(threadTotalCount=" + this.threadTotalCount + ", topThreadCounts=" + this.topThreadCounts + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
