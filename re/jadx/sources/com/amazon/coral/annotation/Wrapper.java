package com.amazon.coral.annotation;

import com.amazon.coral.annotation.converters.WrapperTypeFieldConverter;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.annotation.customtrait.ValueConverter;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Wrapper {
    @ValueConverter(WrapperTypeFieldConverter.class)
    @TraitProperty(name = InstructionFileId.DOT)
    WrapperType[] value() default {WrapperType.INPUT, WrapperType.OUTPUT};
}
