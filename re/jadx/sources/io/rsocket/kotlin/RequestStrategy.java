package io.rsocket.kotlin;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestStrategy.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface RequestStrategy extends CoroutineContext.Element {
    public static final Key Key = Key.$$INSTANCE;

    /* JADX INFO: compiled from: RequestStrategy.kt */
    public static final class DefaultImpls {
        public static <R> R fold(RequestStrategy requestStrategy, R r2, Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) CoroutineContext.Element.DefaultImpls.fold(requestStrategy, r2, operation);
        }

        public static <E extends CoroutineContext.Element> E get(RequestStrategy requestStrategy, CoroutineContext.Key<E> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (E) CoroutineContext.Element.DefaultImpls.get(requestStrategy, key);
        }

        public static CoroutineContext.Key<?> getKey(RequestStrategy requestStrategy) {
            return RequestStrategy.Key;
        }

        public static CoroutineContext minusKey(RequestStrategy requestStrategy, CoroutineContext.Key<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return CoroutineContext.Element.DefaultImpls.minusKey(requestStrategy, key);
        }

        public static CoroutineContext plus(RequestStrategy requestStrategy, CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CoroutineContext.Element.DefaultImpls.plus(requestStrategy, context);
        }
    }

    /* JADX INFO: compiled from: RequestStrategy.kt */
    public interface Element {
        Integer firstRequest();

        Integer nextRequest();
    }

    /* JADX INFO: compiled from: RequestStrategy.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/rsocket/kotlin/RequestStrategy$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lio/rsocket/kotlin/RequestStrategy;", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<RequestStrategy> {
        static final /* synthetic */ Key $$INSTANCE = new Key();

        private Key() {
        }
    }

    PrefetchStrategy.Element provide();
}
