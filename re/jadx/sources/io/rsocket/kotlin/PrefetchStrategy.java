package io.rsocket.kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RequestStrategy.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PrefetchStrategy implements RequestStrategy {

    /* JADX INFO: compiled from: RequestStrategy.kt */
    public static final class Element implements RequestStrategy.Element {
        public int requested;

        @Override // io.rsocket.kotlin.RequestStrategy.Element
        public final Integer firstRequest() {
            return Boxing.boxInt(64);
        }

        @Override // io.rsocket.kotlin.RequestStrategy.Element
        public final Integer nextRequest() {
            int i2 = this.requested;
            int i3 = i2 - 1;
            this.requested = i3;
            if (i3 != 16) {
                return Boxing.boxInt(0);
            }
            this.requested = i2 + 63;
            return Boxing.boxInt(64);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r2, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) RequestStrategy.DefaultImpls.fold(this, r2, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) RequestStrategy.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return RequestStrategy.DefaultImpls.getKey(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return RequestStrategy.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return RequestStrategy.DefaultImpls.plus(this, coroutineContext);
    }

    @Override // io.rsocket.kotlin.RequestStrategy
    public final Element provide() {
        Element element = new Element();
        element.requested = 64;
        return element;
    }
}
