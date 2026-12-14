package com.google.inject.spi;

import java.lang.reflect.Constructor;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class InjectionPoint$$ExternalSyntheticLambda2 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return InjectionPoint.lambda$forConstructorOf$2((Constructor) obj);
    }
}
