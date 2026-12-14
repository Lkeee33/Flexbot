package com.amazon.lmmaps.poisearch;

import kotlin.Metadata;

/* JADX INFO: compiled from: CdaPoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lmmaps/poisearch/TimestampProvider;", "", "epochTimeInMilliseconds", "", "getEpochTimeInMilliseconds", "()J", "utcOffsetInHours", "", "getUtcOffsetInHours", "()D", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TimestampProvider {
    long getEpochTimeInMilliseconds();

    double getUtcOffsetInHours();
}
