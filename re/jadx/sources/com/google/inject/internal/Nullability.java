package com.google.inject.internal;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes15.dex */
public class Nullability {
    private Nullability() {
    }

    public static boolean hasNullableAnnotation(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if ("Nullable".equals(annotation.annotationType().getSimpleName())) {
                return true;
            }
        }
        return false;
    }
}
