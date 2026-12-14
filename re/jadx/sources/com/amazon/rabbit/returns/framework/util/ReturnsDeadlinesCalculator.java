package com.amazon.rabbit.returns.framework.util;

import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsDeadlinesCalculator.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/framework/util/ReturnsDeadlinesCalculator;", "", "isPackageDeadlineOverdue", "", "deadlineMillis", "", "computeOnTimeDeadline", "plannedBlockStartMillis", "plannedBlockEndMillis", "timeZone", "Ljava/util/TimeZone;", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnsDeadlinesCalculator {

    /* JADX INFO: compiled from: ReturnsDeadlinesCalculator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ long computeOnTimeDeadline$default(ReturnsDeadlinesCalculator returnsDeadlinesCalculator, long j2, long j3, TimeZone timeZone, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeOnTimeDeadline");
        }
        if ((i2 & 4) != 0) {
            timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
        }
        return returnsDeadlinesCalculator.computeOnTimeDeadline(j2, j3, timeZone);
    }

    long computeOnTimeDeadline(long plannedBlockStartMillis, long plannedBlockEndMillis, TimeZone timeZone);

    boolean isPackageDeadlineOverdue(long deadlineMillis);
}
