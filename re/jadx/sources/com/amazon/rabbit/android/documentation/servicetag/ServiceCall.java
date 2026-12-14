package com.amazon.rabbit.android.documentation.servicetag;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ServiceCall {
    Class<?> requestType() default Object.class;

    Class<?> responseType() default Object.class;
}
