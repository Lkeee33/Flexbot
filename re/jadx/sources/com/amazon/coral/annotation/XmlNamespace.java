package com.amazon.coral.annotation;

import com.amazon.coral.annotation.customtrait.TraitProperty;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface XmlNamespace {
    @TraitProperty(name = "namespace")
    String value() default "";
}
