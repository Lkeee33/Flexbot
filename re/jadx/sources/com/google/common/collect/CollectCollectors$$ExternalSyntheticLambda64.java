package com.google.common.collect;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda64 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        ImmutableSetMultimap.Builder builder = (ImmutableSetMultimap.Builder) obj;
        builder.combine((ImmutableSetMultimap.Builder) obj2);
        return builder;
    }
}
