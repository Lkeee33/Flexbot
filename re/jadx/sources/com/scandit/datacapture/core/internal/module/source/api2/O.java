package com.scandit.datacapture.core.internal.module.source.api2;

import android.util.Range;
import kotlin.ranges.ClosedRange;

/* JADX INFO: loaded from: classes19.dex */
public final class O implements ClosedRange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Range f6478a;

    public O(Range range) {
        this.f6478a = range;
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean contains(Comparable comparable) {
        return ClosedRange.DefaultImpls.contains(this, comparable);
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getEndInclusive() {
        return this.f6478a.getUpper();
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getStart() {
        return this.f6478a.getLower();
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        return ClosedRange.DefaultImpls.isEmpty(this);
    }
}
