package com.amazon.rabbit.platform.aspects;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.brics.dependency.DependencyContext;
import com.amazon.rabbit.platform.aspects.PlatformAspectHandler;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformAspectHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\r\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/AspectHandlerBuilder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/aspects/PlatformAspectHandler;", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/rabbit/platform/aspects/PlatformAspectHandler;", "context", "Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AspectHandlerBuilder<T extends PlatformAspectHandler> {

    /* JADX INFO: compiled from: PlatformAspectHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T extends PlatformAspectHandler> DependencyContext context(AspectHandlerBuilder<T> aspectHandlerBuilder) {
            return AspectHandlerBuilder.super.context();
        }
    }

    T build();

    default DependencyContext context() {
        return null;
    }
}
