package aws.smithy.kotlin.runtime.io.middleware;

import aws.smithy.kotlin.runtime.io.Handler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Middleware.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MiddlewareLambda<Request, Response> implements Middleware<Request, Response> {
    public final Function3<Request, Handler<? super Request, ? extends Response>, Continuation<? super Response>, Object> fn;

    /* JADX WARN: Multi-variable type inference failed */
    public MiddlewareLambda(Function3<? super Request, ? super Handler<? super Request, ? extends Response>, ? super Continuation<? super Response>, ? extends Object> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        this.fn = fn;
    }

    public static MiddlewareLambda copy$default(MiddlewareLambda middlewareLambda, Function3 fn, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fn = middlewareLambda.fn;
        }
        middlewareLambda.getClass();
        Intrinsics.checkNotNullParameter(fn, "fn");
        return new MiddlewareLambda(fn);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MiddlewareLambda) && Intrinsics.areEqual(this.fn, ((MiddlewareLambda) obj).fn);
    }

    @Override // aws.smithy.kotlin.runtime.io.middleware.Middleware
    public final Object handle(Object obj, Handler handler, ContinuationImpl continuationImpl) {
        return this.fn.invoke(obj, handler, continuationImpl);
    }

    public final int hashCode() {
        return this.fn.hashCode();
    }

    public final String toString() {
        return "MiddlewareLambda(fn=" + this.fn + ')';
    }
}
