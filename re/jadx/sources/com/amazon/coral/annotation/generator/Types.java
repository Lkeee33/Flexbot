package com.amazon.coral.annotation.generator;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({})
@Retention(RetentionPolicy.SOURCE)
public @interface Types {
    boolean fluentBuilders() default true;
}
