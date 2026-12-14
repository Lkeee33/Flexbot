package com.amazon.coral.profiler;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.PACKAGE, ElementType.TYPE})
@Deprecated
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface ProfilerCategory {
    public static final String CORAL_ACTIVITY = "CoralActivity";
    public static final String CORAL_FRAMEWORK = "CoralFramework";
    public static final String OTHER = "Other";
    public static final String SHARED_FRAMEWORK = "SharedFramework";
    public static final String UNKNOWN = "?";

    String value() default "Other";
}
