package com.google.common.collect;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda21 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        ImmutableList.Builder builder = (ImmutableList.Builder) obj;
        ImmutableList.Builder builder2 = (ImmutableList.Builder) obj2;
        builder.getClass();
        Object[] objArr = builder2.contents;
        int i2 = builder2.size;
        ObjectArrays.checkElementsNotNull(objArr, i2);
        builder.ensureRoomFor(i2);
        System.arraycopy(objArr, 0, builder.contents, builder.size, i2);
        builder.size += i2;
        return builder;
    }
}
