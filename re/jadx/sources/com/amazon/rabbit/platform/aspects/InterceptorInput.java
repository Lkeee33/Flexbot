package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntegrationPoint.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B9\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJR\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042$\b\u0002\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR3\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/InterceptorInput;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", AspectsInterpreter.INTEGRATION_POINT, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "proceed", "<init>", "(Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;Lkotlin/jvm/functions/Function2;)V", "component1", "()Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", "component2", "()Lkotlin/jvm/functions/Function2;", "copy", "(Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;Lkotlin/jvm/functions/Function2;)Lcom/amazon/rabbit/platform/aspects/InterceptorInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", "getIntegrationPoint", "Lkotlin/jvm/functions/Function2;", "getProceed", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InterceptorInput<T, R> {
    public static final int $stable = 8;
    private final IntegrationPointInput<T> integrationPoint;
    private final Function2<T, Continuation<? super R>, Object> proceed;

    /* JADX WARN: Multi-variable type inference failed */
    public InterceptorInput(IntegrationPointInput<T> integrationPoint, Function2<? super T, ? super Continuation<? super R>, ? extends Object> proceed) {
        Intrinsics.checkNotNullParameter(integrationPoint, "integrationPoint");
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        this.integrationPoint = integrationPoint;
        this.proceed = proceed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterceptorInput copy$default(InterceptorInput interceptorInput, IntegrationPointInput integrationPointInput, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            integrationPointInput = interceptorInput.integrationPoint;
        }
        if ((i2 & 2) != 0) {
            function2 = interceptorInput.proceed;
        }
        return interceptorInput.copy(integrationPointInput, function2);
    }

    public final IntegrationPointInput<T> component1() {
        return this.integrationPoint;
    }

    public final Function2<T, Continuation<? super R>, Object> component2() {
        return this.proceed;
    }

    public final InterceptorInput<T, R> copy(IntegrationPointInput<T> integrationPoint, Function2<? super T, ? super Continuation<? super R>, ? extends Object> proceed) {
        Intrinsics.checkNotNullParameter(integrationPoint, "integrationPoint");
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        return new InterceptorInput<>(integrationPoint, proceed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptorInput)) {
            return false;
        }
        InterceptorInput interceptorInput = (InterceptorInput) other;
        return Intrinsics.areEqual(this.integrationPoint, interceptorInput.integrationPoint) && Intrinsics.areEqual(this.proceed, interceptorInput.proceed);
    }

    public final IntegrationPointInput<T> getIntegrationPoint() {
        return this.integrationPoint;
    }

    public final Function2<T, Continuation<? super R>, Object> getProceed() {
        return this.proceed;
    }

    public int hashCode() {
        return this.proceed.hashCode() + (this.integrationPoint.hashCode() * 31);
    }

    public String toString() {
        return "InterceptorInput(integrationPoint=" + this.integrationPoint + ", proceed=" + this.proceed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
