package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda28 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ImmutableRangeSet.Builder builder = (ImmutableRangeSet.Builder) obj;
        Range range = (Range) obj2;
        builder.getClass();
        Preconditions.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
        builder.ranges.add(range);
    }
}
