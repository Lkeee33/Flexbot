package com.amazon.lmmaps.poisearch;

import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: PoiSearchServiceStub.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"randomInRange", "", "first", "second", "LMMapsPoiSearch-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PoiSearchServiceStubKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final double randomInRange(double d2, double d3) {
        double dCoerceAtMost = RangesKt___RangesKt.coerceAtMost(d2, d3);
        return AttributeData$$ExternalSyntheticOutline0.m(RangesKt___RangesKt.coerceAtLeast(d2, d3), dCoerceAtMost, Math.random(), dCoerceAtMost);
    }
}
