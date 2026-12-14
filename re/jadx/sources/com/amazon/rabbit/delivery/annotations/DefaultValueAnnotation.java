package com.amazon.rabbit.delivery.annotations;

import com.amazon.coral.annotation.customtrait.TraitAnnotation;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.rabbit.delivery.DefaultValueTrait;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes26.dex */
@Target({ElementType.METHOD})
@TraitAnnotation(target = DefaultValueTrait.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface DefaultValueAnnotation {
    @TraitProperty(name = "default")
    String getDefaultValue();
}
