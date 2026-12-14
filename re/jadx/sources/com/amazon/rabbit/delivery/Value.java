package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.TraitAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes26.dex */
@Target({ElementType.TYPE})
@TraitAnnotation(target = ValueTrait.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface Value {
}
