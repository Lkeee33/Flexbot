package com.google.inject.internal;

import java.lang.annotation.Annotation;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes15.dex */
public interface KotlinSupportInterface {
    Annotation[] getAnnotations();

    Predicate getIsParameterKotlinNullablePredicate();

    Predicate getIsParameterKotlinNullablePredicate$1();
}
