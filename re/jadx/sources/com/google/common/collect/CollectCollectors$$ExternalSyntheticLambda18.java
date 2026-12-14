package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda18 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        ImmutableRangeSet.Builder builder = (ImmutableRangeSet.Builder) obj;
        builder.getClass();
        for (Range range : ((ImmutableRangeSet.Builder) obj2).ranges) {
            Preconditions.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
            builder.ranges.add(range);
        }
        return builder;
    }
}
