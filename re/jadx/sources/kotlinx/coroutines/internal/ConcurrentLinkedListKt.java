package kotlinx.coroutines.internal;

import com.amazon.transportstops.model.TransportVectorState;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConcurrentLinkedListKt {
    private static final Symbol CLOSED = new Symbol(TransportVectorState.CLOSED);
    private static final int POINTERS_SHIFT = 16;

    private static final /* synthetic */ boolean addConditionally$atomicfu$ATOMIC_ARRAY$Int(AtomicIntegerArray atomicIntegerArray, int i2, int i3, Function1<? super Integer, Boolean> function1) {
        int i4;
        do {
            i4 = atomicIntegerArray.get(i2);
            if (!function1.invoke(Integer.valueOf(i4)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerArray.compareAndSet(i2, i4, i4 + i3));
        return true;
    }

    private static final /* synthetic */ boolean addConditionally$atomicfu$ATOMIC_FIELD_UPDATER$Int(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, Object obj, int i2, Function1<? super Integer, Boolean> function1) {
        int i3;
        do {
            i3 = atomicIntegerFieldUpdater.get(obj);
            if (!function1.invoke(Integer.valueOf(i3)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i3, i3 + i2));
        return true;
    }

    private static final /* synthetic */ boolean addConditionally$atomicfu$BOXED_ATOMIC$Int(AtomicInteger atomicInteger, int i2, Function1<? super Integer, Boolean> function1) {
        int i3;
        do {
            i3 = atomicInteger.get();
            if (!function1.invoke(Integer.valueOf(i3)).booleanValue()) {
                return false;
            }
        } while (!atomicInteger.compareAndSet(i3, i3 + i2));
        return true;
    }

    public static final <N extends ConcurrentLinkedListNode<N>> N close(N n2) {
        while (true) {
            Object objAccess$getNextOrClosed = ConcurrentLinkedListNode.access$getNextOrClosed(n2);
            if (objAccess$getNextOrClosed == CLOSED) {
                return n2;
            }
            ConcurrentLinkedListNode concurrentLinkedListNode = (ConcurrentLinkedListNode) objAccess$getNextOrClosed;
            if (concurrentLinkedListNode != null) {
                n2 = (N) concurrentLinkedListNode;
            } else if (n2.markAsClosed()) {
                return n2;
            }
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> Object findSegmentAndMoveForward$atomicfu$ATOMIC_ARRAY$Any(AtomicReferenceArray atomicReferenceArray, int i2, long j2, S s2, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            Object objFindSegmentInternal = findSegmentInternal(s2, j2, function2);
            if (SegmentOrClosed.m22939isClosedimpl(objFindSegmentInternal)) {
                return objFindSegmentInternal;
            }
            Segment segmentM22937getSegmentimpl = SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
            while (true) {
                Segment segment = (Segment) atomicReferenceArray.get(i2);
                if (segment.id >= segmentM22937getSegmentimpl.id) {
                    return objFindSegmentInternal;
                }
                if (!segmentM22937getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (atomicReferenceArray.compareAndSet(i2, segment, segmentM22937getSegmentimpl)) {
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                    return objFindSegmentInternal;
                }
                if (segmentM22937getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                    segmentM22937getSegmentimpl.remove();
                }
            }
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> Object findSegmentAndMoveForward$atomicfu$ATOMIC_FIELD_UPDATER$Any(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, long j2, S s2, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            Object objFindSegmentInternal = findSegmentInternal(s2, j2, function2);
            if (SegmentOrClosed.m22939isClosedimpl(objFindSegmentInternal)) {
                return objFindSegmentInternal;
            }
            Segment segmentM22937getSegmentimpl = SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
            while (true) {
                Segment segment = (Segment) atomicReferenceFieldUpdater.get(obj);
                if (segment.id >= segmentM22937getSegmentimpl.id) {
                    return objFindSegmentInternal;
                }
                if (!segmentM22937getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (atomicReferenceFieldUpdater.compareAndSet(obj, segment, segmentM22937getSegmentimpl)) {
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                    return objFindSegmentInternal;
                }
                if (segmentM22937getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                    segmentM22937getSegmentimpl.remove();
                }
            }
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> Object findSegmentAndMoveForward$atomicfu$BOXED_ATOMIC$Any(AtomicReference atomicReference, long j2, S s2, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            Object objFindSegmentInternal = findSegmentInternal(s2, j2, function2);
            if (SegmentOrClosed.m22939isClosedimpl(objFindSegmentInternal)) {
                return objFindSegmentInternal;
            }
            Segment segmentM22937getSegmentimpl = SegmentOrClosed.m22937getSegmentimpl(objFindSegmentInternal);
            while (true) {
                Segment segment = (Segment) atomicReference.get();
                if (segment.id >= segmentM22937getSegmentimpl.id) {
                    return objFindSegmentInternal;
                }
                if (!segmentM22937getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (atomicReference.compareAndSet(segment, segmentM22937getSegmentimpl)) {
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                    return objFindSegmentInternal;
                }
                if (segmentM22937getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                    segmentM22937getSegmentimpl.remove();
                }
            }
        }
    }

    public static final <S extends Segment<S>> Object findSegmentInternal(S s2, long j2, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s2.id >= j2 && !s2.isRemoved()) {
                return SegmentOrClosed.m22934constructorimpl(s2);
            }
            Object objAccess$getNextOrClosed = ConcurrentLinkedListNode.access$getNextOrClosed(s2);
            if (objAccess$getNextOrClosed == CLOSED) {
                return SegmentOrClosed.m22934constructorimpl(CLOSED);
            }
            S sInvoke = (S) ((ConcurrentLinkedListNode) objAccess$getNextOrClosed);
            if (sInvoke == null) {
                sInvoke = function2.invoke(Long.valueOf(s2.id + 1), s2);
                if (s2.trySetNext(sInvoke)) {
                    if (s2.isRemoved()) {
                        s2.remove();
                    }
                }
            }
            s2 = (Object) sInvoke;
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> boolean moveForward$atomicfu$ATOMIC_ARRAY$Any(AtomicReferenceArray atomicReferenceArray, int i2, S s2) {
        while (true) {
            Segment segment = (Segment) atomicReferenceArray.get(i2);
            if (segment.id >= s2.id) {
                return true;
            }
            if (!s2.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (atomicReferenceArray.compareAndSet(i2, segment, s2)) {
                if (segment.decPointers$kotlinx_coroutines_core()) {
                    segment.remove();
                }
                return true;
            }
            if (s2.decPointers$kotlinx_coroutines_core()) {
                s2.remove();
            }
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> boolean moveForward$atomicfu$ATOMIC_FIELD_UPDATER$Any(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, S s2) {
        while (true) {
            Segment segment = (Segment) atomicReferenceFieldUpdater.get(obj);
            if (segment.id >= s2.id) {
                return true;
            }
            if (!s2.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (atomicReferenceFieldUpdater.compareAndSet(obj, segment, s2)) {
                if (segment.decPointers$kotlinx_coroutines_core()) {
                    segment.remove();
                }
                return true;
            }
            if (s2.decPointers$kotlinx_coroutines_core()) {
                s2.remove();
            }
        }
    }

    public static final /* synthetic */ <S extends Segment<S>> boolean moveForward$atomicfu$BOXED_ATOMIC$Any(AtomicReference atomicReference, S s2) {
        while (true) {
            Segment segment = (Segment) atomicReference.get();
            if (segment.id >= s2.id) {
                return true;
            }
            if (!s2.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (atomicReference.compareAndSet(segment, s2)) {
                if (segment.decPointers$kotlinx_coroutines_core()) {
                    segment.remove();
                }
                return true;
            }
            if (s2.decPointers$kotlinx_coroutines_core()) {
                s2.remove();
            }
        }
    }
}
