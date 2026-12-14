package kotlinx.coroutines.test.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: TestMainDispatcher.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TestMainDispatcher extends MainCoroutineDispatcher implements Delay {
    public static final Companion Companion = new Companion(0);
    public final NonConcurrentlyModifiable<CoroutineDispatcher> delegate = new NonConcurrentlyModifiable<>();
    public final Lazy mainDispatcher$delegate;

    /* JADX INFO: compiled from: TestMainDispatcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/test/internal/TestMainDispatcher$Companion;", "", "<init>", "()V", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: TestMainDispatcher.kt */
    public static final class NonConcurrentlyModifiable<T> {
        private volatile /* synthetic */ Object _value$volatile = null;
        private volatile /* synthetic */ Object exceptionWhenReading$volatile;
        private volatile /* synthetic */ Object reader$volatile;
        private volatile /* synthetic */ int readers$volatile;
        private volatile /* synthetic */ Object writer$volatile;
        private static final /* synthetic */ AtomicReferenceFieldUpdater reader$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "reader$volatile");
        private static final /* synthetic */ AtomicIntegerFieldUpdater readers$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, "readers$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater writer$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "writer$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater exceptionWhenReading$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "exceptionWhenReading$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater _value$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(NonConcurrentlyModifiable.class, Object.class, "_value$volatile");

        public final T getValue() {
            reader$volatile$FU.set(this, new Throwable("reader location"));
            readers$volatile$FU.incrementAndGet(this);
            Throwable th = (Throwable) writer$volatile$FU.get(this);
            if (th != null) {
                exceptionWhenReading$volatile$FU.set(this, new IllegalStateException("Dispatchers.Main is used concurrently with setting it", th));
            }
            T t2 = (T) _value$volatile$FU.get(this);
            readers$volatile$FU.decrementAndGet(this);
            return t2;
        }
    }

    public TestMainDispatcher(TestMainDispatcherFactory$$ExternalSyntheticLambda1 testMainDispatcherFactory$$ExternalSyntheticLambda1) {
        this.mainDispatcher$delegate = LazyKt.lazy(testMainDispatcherFactory$$ExternalSyntheticLambda1);
    }

    private static final CoroutineDispatcher _init_$lambda$0(CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        getDispatcher$1().dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        getDispatcher$1().dispatchYield(coroutineContext, runnable);
    }

    public final CoroutineDispatcher getDispatcher$1() {
        CoroutineDispatcher value = this.delegate.getValue();
        return value == null ? (CoroutineDispatcher) this.mainDispatcher$delegate.getValue() : value;
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher
    public final MainCoroutineDispatcher getImmediate() {
        MainCoroutineDispatcher immediate;
        CoroutineDispatcher dispatcher$1 = getDispatcher$1();
        MainCoroutineDispatcher mainCoroutineDispatcher = dispatcher$1 instanceof MainCoroutineDispatcher ? (MainCoroutineDispatcher) dispatcher$1 : null;
        return (mainCoroutineDispatcher == null || (immediate = mainCoroutineDispatcher.getImmediate()) == null) ? this : immediate;
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle invokeOnTimeout(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        ContinuationInterceptor dispatcher$1 = getDispatcher$1();
        Delay defaultDelay = dispatcher$1 instanceof Delay ? (Delay) dispatcher$1 : null;
        if (defaultDelay == null) {
            defaultDelay = DefaultExecutorKt.getDefaultDelay();
        }
        return defaultDelay.invokeOnTimeout(j2, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return getDispatcher$1().isDispatchNeeded(coroutineContext);
    }

    @Override // kotlinx.coroutines.Delay
    public final void scheduleResumeAfterDelay(long j2, CancellableContinuationImpl cancellableContinuationImpl) {
        ContinuationInterceptor dispatcher$1 = getDispatcher$1();
        Delay defaultDelay = dispatcher$1 instanceof Delay ? (Delay) dispatcher$1 : null;
        if (defaultDelay == null) {
            defaultDelay = DefaultExecutorKt.getDefaultDelay();
        }
        defaultDelay.scheduleResumeAfterDelay(j2, cancellableContinuationImpl);
    }
}
