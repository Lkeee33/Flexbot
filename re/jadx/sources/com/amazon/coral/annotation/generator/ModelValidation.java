package com.amazon.coral.annotation.generator;

/* JADX INFO: loaded from: classes23.dex */
public @interface ModelValidation {
    public static final String AwsCompliance = "aws";
    public static final String Basic = "basic";
    public static final String OneWayCompliance = "oneway";

    String[] value() default {};
}
