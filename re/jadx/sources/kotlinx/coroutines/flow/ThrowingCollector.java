package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ThrowingCollector implements FlowCollector<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f8936e;

    public ThrowingCollector(Throwable th) {
        this.f8936e = th;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation<? super Unit> continuation) throws Throwable {
        throw this.f8936e;
    }
}
