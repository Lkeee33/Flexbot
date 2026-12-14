package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface MutableSharedFlow<T> extends SharedFlow<T>, FlowCollector<T> {
    @Override // kotlinx.coroutines.flow.FlowCollector
    Object emit(T t2, Continuation<? super Unit> continuation);

    SubscriptionCountStateFlow getSubscriptionCount();

    void resetReplayCache();

    boolean tryEmit(T t2);
}
