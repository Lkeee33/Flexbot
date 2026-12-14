package com.amazon.eva.core.utils;

import kotlin.Metadata;
import kotlin.time.ComparableTimeMark;
import kotlin.time.MonotonicTimeSource;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/eva/core/utils/RealTimeProvider;", "Lcom/amazon/eva/core/utils/TimeProvider;", "<init>", "()V", "now", "Lkotlin/time/ComparableTimeMark;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RealTimeProvider implements TimeProvider {
    @Override // com.amazon.eva.core.utils.TimeProvider
    public ComparableTimeMark now() {
        TimeSource.Monotonic.INSTANCE.getClass();
        return TimeSource.Monotonic.ValueTimeMark.m22857boximpl(MonotonicTimeSource.INSTANCE.m22854markNowz9LOYto());
    }
}
