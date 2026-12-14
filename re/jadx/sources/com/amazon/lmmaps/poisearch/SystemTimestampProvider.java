package com.amazon.lmmaps.poisearch;

import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: SystemTimestampProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lmmaps/poisearch/SystemTimestampProvider;", "Lcom/amazon/lmmaps/poisearch/TimestampProvider;", "<init>", "()V", "epochTimeInMilliseconds", "", "getEpochTimeInMilliseconds", "()J", "utcOffsetInHours", "", "getUtcOffsetInHours", "()D", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SystemTimestampProvider implements TimestampProvider {
    @Override // com.amazon.lmmaps.poisearch.TimestampProvider
    public long getEpochTimeInMilliseconds() {
        return System.currentTimeMillis();
    }

    @Override // com.amazon.lmmaps.poisearch.TimestampProvider
    public double getUtcOffsetInHours() {
        return ((((double) TimeZone.getDefault().getRawOffset()) / 1000.0d) / 60.0d) / 60.0d;
    }
}
