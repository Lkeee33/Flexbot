package com.amazon.coral.annotation;

import com.amazon.coral.annotation.converters.AwsErrorTypeFieldConverter;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.annotation.customtrait.ValueConverter;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes23.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AwsSoap12Error {
    @TraitProperty(name = EzetapConstants.CODE)
    String code() default "N/A";

    @TraitProperty(name = "httpresponsecode")
    int httpCode() default 400;

    @ValueConverter(AwsErrorTypeFieldConverter.class)
    @TraitProperty(name = "senderfault")
    AwsErrorType type() default AwsErrorType.Sender;
}
