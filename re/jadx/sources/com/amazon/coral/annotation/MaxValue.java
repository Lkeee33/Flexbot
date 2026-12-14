package com.amazon.coral.annotation;

import com.amazon.coral.annotation.customtrait.RequiredProperty;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MaxValue {
    @RequiredProperty
    @TraitProperty(name = "max")
    String value();
}
