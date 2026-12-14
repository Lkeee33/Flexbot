package com.amazon.switchyard.logging.javax.inject;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes18.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Qualifier
public @interface Named {
    String value() default "";
}
