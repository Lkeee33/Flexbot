package com.amazon.android.yatagarasu;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ServiceInfo {
    String baseUrlOverride() default "";

    Class<? extends Converter.Factory> converterFactoryClass() default Converter.Factory.class;

    String endpointName();
}
