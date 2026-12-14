package com.amplifyframework.core.model.types;

import androidx.annotation.Nullable;
import com.amplifyframework.core.model.Model;
import com.amplifyframework.core.model.temporal.Temporal;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;

/* JADX INFO: loaded from: classes18.dex */
public enum JavaFieldType {
    BOOLEAN(Boolean.class),
    INTEGER(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    STRING(String.class),
    DATE(Temporal.Date.class),
    DATE_TIME(Temporal.DateTime.class),
    TIME(Temporal.Time.class),
    TIMESTAMP(Temporal.Timestamp.class),
    ENUM(Enum.class),
    MODEL(Model.class),
    CUSTOM_TYPE(Object.class);

    private final Class<?> javaFieldType;

    JavaFieldType(Class cls) {
        this.javaFieldType = cls;
    }

    public static JavaFieldType from(@Nullable Class<?> cls) {
        for (JavaFieldType javaFieldType : values()) {
            if (javaFieldType.javaFieldType.equals(cls)) {
                return javaFieldType;
            }
        }
        throw new IllegalArgumentException(MetricSchema$$ExternalSyntheticOutline3.m(cls, "Cannot create enum from ", " value."));
    }
}
