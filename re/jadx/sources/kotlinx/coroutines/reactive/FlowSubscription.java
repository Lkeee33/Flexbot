package kotlinx.coroutines.reactive;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.intrinsics.CancellableKt;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: compiled from: ReactiveFlow.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FlowSubscription<T> extends AbstractCoroutine<Unit> implements Subscription {
    private volatile boolean cancellationRequested;
    public final Flow<T> flow;
    private volatile /* synthetic */ Object producer$volatile;
    private volatile /* synthetic */ long requested$volatile;
    public final Subscriber<? super T> subscriber;
    private static final /* synthetic */ AtomicLongFieldUpdater requested$volatile$FU = AtomicLongFieldUpdater.newUpdater(FlowSubscription.class, "requested$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater producer$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(FlowSubscription.class, Object.class, "producer$volatile");

    /* JADX WARN: Multi-variable type inference failed */
    public FlowSubscription(Flow<? extends T> flow, Subscriber<? super T> subscriber, CoroutineContext coroutineContext) {
        super(coroutineContext, false, true);
        this.flow = flow;
        this.subscriber = subscriber;
        final CoroutineContext coroutineContext2 = this.context;
        this.producer$volatile = new Continuation<Unit>() { // from class: kotlinx.coroutines.reactive.FlowSubscription$createInitialContinuation$$inlined$Continuation$1
            @Override // kotlin.coroutines.Continuation
            public final CoroutineContext getContext() {
                return coroutineContext2;
            }

            @Override // kotlin.coroutines.Continuation
            public final void resumeWith(Object obj) {
                FlowSubscription flowSubscription = this;
                CancellableKt.startCoroutineCancellable(new FlowSubscription$createInitialContinuation$1$1(1, flowSubscription, FlowSubscription.class, "flowProcessing", "flowProcessing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), flowSubscription);
            }
        };
    }

    public static final Object access$consumeFlow(FlowSubscription flowSubscription, Continuation continuation) {
        Object objCollect = flowSubscription.flow.collect(new FlowSubscription$consumeFlow$2(flowSubscription), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object access$flowProcessing(FlowSubscription flowSubscription, Continuation continuation) {
        FlowSubscription$flowProcessing$1 flowSubscription$flowProcessing$1;
        flowSubscription.getClass();
        if (continuation instanceof FlowSubscription$flowProcessing$1) {
            flowSubscription$flowProcessing$1 = (FlowSubscription$flowProcessing$1) continuation;
            int i2 = flowSubscription$flowProcessing$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowSubscription$flowProcessing$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(flowSubscription, continuation);
            }
        } else {
            flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(flowSubscription, continuation);
        }
        Object obj = flowSubscription$flowProcessing$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = flowSubscription$flowProcessing$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                flowSubscription$flowProcessing$1.L$0 = flowSubscription;
                flowSubscription$flowProcessing$1.label = 1;
                Object objCollect = flowSubscription.flow.collect(new FlowSubscription$consumeFlow$2(flowSubscription), flowSubscription$flowProcessing$1);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowSubscription = flowSubscription$flowProcessing$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                flowSubscription.subscriber.onComplete();
            } catch (Throwable th) {
                CoroutineExceptionHandlerKt.handleCoroutineException(flowSubscription.context, th);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            if (!flowSubscription.cancellationRequested || flowSubscription.isActive() || th2 != flowSubscription.getCancellationException()) {
                try {
                    flowSubscription.subscriber.onError(th2);
                } catch (Throwable th3) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(th2, th3);
                    CoroutineExceptionHandlerKt.handleCoroutineException(flowSubscription.context, th2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // org.reactivestreams.Subscription
    @Deprecated
    public final /* synthetic */ void cancel() {
        this.cancellationRequested = true;
        cancel((CancellationException) null);
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j2) {
        long j3;
        FlowSubscription<T> flowSubscription;
        Continuation continuation;
        if (j2 <= 0) {
            return;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = requested$volatile$FU;
        while (true) {
            j3 = atomicLongFieldUpdater.get(this);
            long j4 = j3 + j2;
            if (j4 <= 0) {
                j4 = Long.MAX_VALUE;
            }
            flowSubscription = this;
            if (atomicLongFieldUpdater.compareAndSet(flowSubscription, j3, j4)) {
                break;
            } else {
                this = flowSubscription;
            }
        }
        if (j3 <= 0) {
            do {
                continuation = (Continuation) producer$volatile$FU.getAndSet(flowSubscription, null);
            } while (continuation == null);
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m21538constructorimpl(Unit.INSTANCE));
        }
    }
}
