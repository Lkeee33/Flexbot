package kotlinx.coroutines.sync;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes20.dex */
public class SemaphoreAndMutexImpl {
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 onCancellationRelease;
    public final int permits;
    private volatile /* synthetic */ Object tail$volatile;
    private static final /* synthetic */ AtomicReferenceFieldUpdater head$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "head$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater deqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "deqIdx$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater tail$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "tail$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater enqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "enqIdx$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater _availablePermits$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "_availablePermits$volatile");

    /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.SemaphoreAndMutexImpl$$ExternalSyntheticLambda0] */
    public SemaphoreAndMutexImpl(int i2, int i3) {
        this.permits = i2;
        if (i2 <= 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i3 < 0 || i3 > i2) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "The number of acquired permits should be in 0..").toString());
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head$volatile = semaphoreSegment;
        this.tail$volatile = semaphoreSegment;
        this._availablePermits$volatile = i2 - i3;
        this.onCancellationRelease = new Function3() { // from class: kotlinx.coroutines.sync.SemaphoreAndMutexImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SemaphoreAndMutexImpl.onCancellationRelease$lambda$2(this.f$0, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCancellationRelease$lambda$2(SemaphoreAndMutexImpl semaphoreAndMutexImpl, Throwable th, Unit unit, CoroutineContext coroutineContext) {
        semaphoreAndMutexImpl.release();
        return Unit.INSTANCE;
    }

    public final Object acquire(Continuation<? super Unit> continuation) {
        int andDecrement;
        Object objAcquireSlowPath;
        do {
            andDecrement = _availablePermits$volatile$FU.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return (andDecrement <= 0 && (objAcquireSlowPath = acquireSlowPath(continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAcquireSlowPath : Unit.INSTANCE;
    }

    public final void acquire(CancellableContinuation<? super Unit> cancellableContinuation) {
        while (true) {
            int andDecrement = _availablePermits$volatile$FU.getAndDecrement(this);
            if (andDecrement <= this.permits) {
                if (andDecrement > 0) {
                    cancellableContinuation.resume(Unit.INSTANCE, this.onCancellationRelease);
                    return;
                } else {
                    Intrinsics.checkNotNull(cancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
                    if (addAcquireToQueue((Waiter) cancellableContinuation)) {
                        return;
                    }
                }
            }
        }
    }

    public final Object acquireSlowPath(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        try {
            if (!addAcquireToQueue(orCreateCancellableContinuation)) {
                while (true) {
                    int andDecrement = _availablePermits$volatile$FU.getAndDecrement(this);
                    if (andDecrement <= this.permits) {
                        if (andDecrement > 0) {
                            orCreateCancellableContinuation.resume(Unit.INSTANCE, this.onCancellationRelease);
                            break;
                        }
                        Intrinsics.checkNotNull(orCreateCancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
                        if (addAcquireToQueue(orCreateCancellableContinuation)) {
                            break;
                        }
                    }
                }
            }
            Object result = orCreateCancellableContinuation.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    public final boolean addAcquireToQueue(Waiter waiter) {
        Object objFindSegmentInternal;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) tail$volatile$FU.get(this);
        long andIncrement = enqIdx$volatile$FU.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tail$volatile$FU;
        long j2 = andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE);
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment, j2, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.m22939isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM22937getSegmentimpl = SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM22937getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM22937getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentM22937getSegmentimpl)) {
                        if (!segment.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        segment.remove();
                        break loop0;
                    }
                    if (segmentM22937getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        segmentM22937getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
        int i2 = (int) (andIncrement % ((long) SemaphoreKt.SEGMENT_SIZE));
        if (semaphoreSegment2.acquirers.compareAndSet(i2, null, waiter)) {
            waiter.invokeOnCancellation(semaphoreSegment2, i2);
            return true;
        }
        if (!semaphoreSegment2.acquirers.compareAndSet(i2, SemaphoreKt.PERMIT, SemaphoreKt.TAKEN)) {
            return false;
        }
        if (waiter instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((CancellableContinuation) waiter).resume(Unit.INSTANCE, this.onCancellationRelease);
            return true;
        }
        if (waiter instanceof SelectInstance) {
            ((SelectInstance) waiter).selectInRegistrationPhase(Unit.INSTANCE);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + waiter).toString());
    }

    public final int getAvailablePermits() {
        return Math.max(_availablePermits$volatile$FU.get(this), 0);
    }

    public final void release() {
        int i2;
        Object objFindSegmentInternal;
        boolean zTrySelect;
        do {
            int andIncrement = _availablePermits$volatile$FU.getAndIncrement(this);
            int i3 = this.permits;
            if (andIncrement >= i3) {
                do {
                    i2 = _availablePermits$volatile$FU.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!_availablePermits$volatile$FU.compareAndSet(this, i2, i3));
                throw new IllegalStateException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m(i3, "The number of released permits cannot be greater than "));
            }
            if (andIncrement >= 0) {
                return;
            }
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) head$volatile$FU.get(this);
            long andIncrement2 = deqIdx$volatile$FU.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) SemaphoreKt.SEGMENT_SIZE);
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = head$volatile$FU;
            while (true) {
                objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(semaphoreSegment, j2, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!SegmentOrClosed.m22939isClosedimpl(objFindSegmentInternal)) {
                    Segment segmentM22937getSegmentimpl = SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
                    while (true) {
                        Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                        if (segment.id >= segmentM22937getSegmentimpl.id) {
                            break;
                        }
                        if (!segmentM22937getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentM22937getSegmentimpl)) {
                            if (!segment.decPointers$kotlinx_coroutines_core()) {
                                break;
                            }
                            segment.remove();
                            break;
                        } else if (segmentM22937getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                            segmentM22937getSegmentimpl.remove();
                        }
                    }
                } else {
                    break;
                }
            }
            SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
            semaphoreSegment2.cleanPrev();
            AtomicReferenceArray atomicReferenceArray = semaphoreSegment2.acquirers;
            zTrySelect = false;
            int i4 = 0;
            zTrySelect = false;
            zTrySelect = false;
            if (semaphoreSegment2.id <= j2) {
                int i5 = (int) (andIncrement2 % ((long) SemaphoreKt.SEGMENT_SIZE));
                Object andSet = atomicReferenceArray.getAndSet(i5, SemaphoreKt.PERMIT);
                if (andSet == null) {
                    int i6 = SemaphoreKt.MAX_SPIN_CYCLES;
                    while (true) {
                        if (i4 >= i6) {
                            zTrySelect = !atomicReferenceArray.compareAndSet(i5, SemaphoreKt.PERMIT, SemaphoreKt.BROKEN);
                            break;
                        } else {
                            if (atomicReferenceArray.get(i5) == SemaphoreKt.TAKEN) {
                                zTrySelect = true;
                                break;
                            }
                            i4++;
                        }
                    }
                } else if (andSet != SemaphoreKt.CANCELLED) {
                    if (andSet instanceof CancellableContinuation) {
                        Intrinsics.checkNotNull(andSet, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                        Symbol symbolTryResume = cancellableContinuation.tryResume((Object) Unit.INSTANCE, (Function3) this.onCancellationRelease);
                        if (symbolTryResume != null) {
                            cancellableContinuation.completeResume(symbolTryResume);
                            zTrySelect = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof SelectInstance)) {
                            throw new IllegalStateException(ProduceFrameSignal$$ExternalSyntheticOutline0.m(andSet, "unexpected: "));
                        }
                        zTrySelect = ((SelectInstance) andSet).trySelect(this, Unit.INSTANCE);
                    }
                }
            }
        } while (!zTrySelect);
    }

    public final boolean tryAcquire() {
        int i2;
        while (true) {
            int i3 = _availablePermits$volatile$FU.get(this);
            int i4 = this.permits;
            if (i3 > i4) {
                do {
                    i2 = _availablePermits$volatile$FU.get(this);
                    if (i2 <= i4) {
                        break;
                    }
                } while (!_availablePermits$volatile$FU.compareAndSet(this, i2, i4));
            } else {
                if (i3 <= 0) {
                    return false;
                }
                if (_availablePermits$volatile$FU.compareAndSet(this, i3, i3 - 1)) {
                    return true;
                }
            }
        }
    }
}
