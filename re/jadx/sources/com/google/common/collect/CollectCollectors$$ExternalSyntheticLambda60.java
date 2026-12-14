package com.google.common.collect;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda60 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        ImmutableListMultimap.Builder builder = (ImmutableListMultimap.Builder) obj;
        builder.combine((ImmutableListMultimap.Builder) obj2);
        return builder;
    }
}
