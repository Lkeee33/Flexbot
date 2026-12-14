package com.amazon.coral.profiler;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.TYPE})
@Deprecated
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface DoNotTraceMethod {
}
