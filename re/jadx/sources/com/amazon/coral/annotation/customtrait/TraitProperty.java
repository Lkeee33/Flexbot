package com.amazon.coral.annotation.customtrait;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface TraitProperty {
    String attributeName() default "value";

    boolean emitIfNull() default true;

    String name();
}
