package com.amazon.rabbit.platform.aspects;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PlatformAspectHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\"\u0010\u0004\u001a\u00028\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/InterceptAspectHandler;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/amazon/rabbit/platform/aspects/PlatformAspectHandler;", "execute", "interceptPoint", "Lcom/amazon/rabbit/platform/aspects/InterceptorInput;", "(Lcom/amazon/rabbit/platform/aspects/InterceptorInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InterceptAspectHandler<T, R> extends PlatformAspectHandler {
    Object execute(InterceptorInput<T, R> interceptorInput, Continuation<? super R> continuation);
}
