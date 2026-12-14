package com.amazon.coral.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NestedConstraints {
    EnumValues[] enumValues() default {};

    MaxLength[] maxLength() default {};

    MaxValue[] maxValue() default {};

    MinLength[] minLength() default {};

    MinValue[] minValue() default {};

    Pattern[] pattern() default {};

    Required[] required() default {};
}
