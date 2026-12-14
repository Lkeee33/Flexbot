package com.google.inject.internal;

import com.amplifyframework.util.FieldFinder$$ExternalSyntheticLambda1;
import com.google.common.collect.LexicographicalOrdering;
import com.google.common.collect.Ordering;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes15.dex */
public final class DeclaredMembers {
    private DeclaredMembers() {
    }

    public static Field[] getDeclaredFields(Class<?> cls) {
        return (Field[]) Arrays.stream(cls.getDeclaredFields()).sorted(Comparator.comparing(new FieldFinder$$ExternalSyntheticLambda1()).thenComparing(new DeclaredMembers$$ExternalSyntheticLambda5(), Comparator.comparing(new DeclaredMembers$$ExternalSyntheticLambda2()))).toArray(new DeclaredMembers$$ExternalSyntheticLambda6());
    }

    public static Method[] getDeclaredMethods(Class<?> cls) {
        Stream stream = Arrays.stream(cls.getDeclaredMethods());
        Comparator comparatorThenComparing = Comparator.comparing(new DeclaredMembers$$ExternalSyntheticLambda0()).thenComparing(new DeclaredMembers$$ExternalSyntheticLambda1(), Comparator.comparing(new DeclaredMembers$$ExternalSyntheticLambda2()));
        DeclaredMembers$$ExternalSyntheticLambda3 declaredMembers$$ExternalSyntheticLambda3 = new DeclaredMembers$$ExternalSyntheticLambda3();
        Ordering orderingFrom = Ordering.from(Comparator.comparing(new DeclaredMembers$$ExternalSyntheticLambda2()));
        orderingFrom.getClass();
        return (Method[]) stream.sorted(comparatorThenComparing.thenComparing(declaredMembers$$ExternalSyntheticLambda3, new LexicographicalOrdering(orderingFrom))).toArray(new DeclaredMembers$$ExternalSyntheticLambda4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Field[] lambda$getDeclaredFields$0(int i2) {
        return new Field[i2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getDeclaredMethods$1(Method method) {
        return Arrays.asList(method.getParameterTypes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Method[] lambda$getDeclaredMethods$2(int i2) {
        return new Method[i2];
    }
}
