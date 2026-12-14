package com.google.common.collect;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda52 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return ((ImmutableMap.Builder) obj).combine((ImmutableMap.Builder) obj2);
    }
}
