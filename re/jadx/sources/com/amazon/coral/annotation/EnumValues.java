package com.amazon.coral.annotation;

import com.amazon.coral.annotation.converters.StringIterableConverter;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.annotation.customtrait.ValueConverter;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface EnumValues {
    @ValueConverter(StringIterableConverter.class)
    @TraitProperty(name = "EnumValues")
    String[] value();
}
