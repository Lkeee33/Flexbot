package com.amazon.coral.annotation.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.PACKAGE})
@Retention(RetentionPolicy.SOURCE)
public @interface CoralGenerate {
    Client[] client() default {};

    Config[] configs() default {};

    Event[] event() default {};

    Explorer[] explorer() default {};

    Index[] index() default {};

    ModelValidation[] modelValidation() default {};

    Models[] models() default {};

    SdkClient[] sdkClient() default {};

    Server[] server() default {};

    Types[] types() default {};
}
