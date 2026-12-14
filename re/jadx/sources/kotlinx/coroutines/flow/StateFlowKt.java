package kotlinx.coroutines.flow;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class StateFlowKt {
    private static final Symbol NONE = new Symbol("NONE");
    private static final Symbol PENDING = new Symbol("PENDING");

    public static final <T> MutableStateFlow<T> MutableStateFlow(T t2) {
        if (t2 == null) {
            t2 = (T) NullSurrogateKt.NULL;
        }
        return new StateFlowImpl(t2);
    }

    public static final <T> Flow<T> fuseStateFlow(StateFlow<? extends T> stateFlow, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? SharedFlowKt.fuseSharedFlow(stateFlow, coroutineContext, i2, bufferOverflow) : stateFlow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    public static final <T> T getAndUpdate(MutableStateFlow<T> mutableStateFlow, Function1<? super T, ? extends T> function1) {
        ?? r0;
        do {
            r0 = (Object) mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(r0, function1.invoke(r0)));
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void update(MutableStateFlow<T> mutableStateFlow, Function1<? super T, ? extends T> function1) {
        GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0 galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
        do {
            galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0 = (Object) mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0, function1.invoke(galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T updateAndGet(MutableStateFlow<T> mutableStateFlow, Function1<? super T, ? extends T> function1) {
        GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0 galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
        T tInvoke;
        do {
            galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0 = (Object) mutableStateFlow.getValue();
            tInvoke = function1.invoke(galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0);
        } while (!mutableStateFlow.compareAndSet(galleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0, tInvoke));
        return tInvoke;
    }
}
