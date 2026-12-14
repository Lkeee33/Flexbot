package aws.smithy.kotlin.runtime.io.middleware;

import aws.smithy.kotlin.runtime.io.Handler;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Middleware.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DecoratedHandler<Request, Response> implements Handler<Request, Response> {
    public final Handler<Request, Response> handler;
    public final Middleware<Request, Response> with;

    /* JADX WARN: Multi-variable type inference failed */
    public DecoratedHandler(Handler<? super Request, ? extends Response> handler, Middleware<Request, Response> with) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(with, "with");
        this.handler = handler;
        this.with = with;
    }

    public static DecoratedHandler copy$default(DecoratedHandler decoratedHandler, Handler handler, Middleware with, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            handler = decoratedHandler.handler;
        }
        if ((i2 & 2) != 0) {
            with = decoratedHandler.with;
        }
        decoratedHandler.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(with, "with");
        return new DecoratedHandler(handler, with);
    }

    @Override // aws.smithy.kotlin.runtime.io.Handler
    public final Object call(Object obj, ContinuationImpl continuationImpl) {
        return this.with.handle(obj, this.handler, continuationImpl);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecoratedHandler)) {
            return false;
        }
        DecoratedHandler decoratedHandler = (DecoratedHandler) obj;
        return Intrinsics.areEqual(this.handler, decoratedHandler.handler) && Intrinsics.areEqual(this.with, decoratedHandler.with);
    }

    public final int hashCode() {
        return this.with.hashCode() + (this.handler.hashCode() * 31);
    }

    public final String toString() {
        return "DecoratedHandler(handler=" + this.handler + ", with=" + this.with + ')';
    }
}
