package com.amazon.switchyard.logging.dagger.multibindings;

import com.amazon.switchyard.logging.dagger.MapKey;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes18.dex */
@Target({ElementType.METHOD})
@MapKey
@Documented
public @interface ClassKey {
    Class<?> value();
}
