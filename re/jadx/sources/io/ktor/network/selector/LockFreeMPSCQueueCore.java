package io.ktor.network.selector;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockFreeMPSCQueue.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LockFreeMPSCQueueCore<E> {
    public static final int ADD_CLOSED = 2;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_SUCCESS = 0;
    private static final int CAPACITY_BITS = 30;
    private static final long CLOSED_MASK = 2305843009213693952L;
    private static final int CLOSED_SHIFT = 61;
    private static final long FROZEN_MASK = 1152921504606846976L;
    private static final int FROZEN_SHIFT = 60;
    private static final long HEAD_MASK = 1073741823;
    private static final int HEAD_SHIFT = 0;
    public static final int INITIAL_CAPACITY = 8;
    private static final int MAX_CAPACITY_MASK = 1073741823;
    private static final long TAIL_MASK = 1152921503533105152L;
    private static final int TAIL_SHIFT = 30;
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;
    public final AtomicReferenceArray<Object> array;
    public final int capacity;
    public final int mask;
    public static final Companion Companion = new Companion(0);
    public static final Object REMOVE_FROZEN = new Object() { // from class: io.ktor.network.selector.LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1
        public final String toString() {
            return "REMOVE_FROZEN";
        }
    };
    private static final /* synthetic */ AtomicReferenceFieldUpdater _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, Object.class, "_next");
    private static final /* synthetic */ AtomicLongFieldUpdater _state$FU = AtomicLongFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, "_state");

    /* JADX INFO: compiled from: LockFreeMPSCQueue.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Companion;", "", "<init>", "()V", "", "ADD_CLOSED", "I", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "", "CLOSED_MASK", "J", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "REMOVE_FROZEN", "Ljava/lang/Object;", "TAIL_MASK", "TAIL_SHIFT", "ktor-network"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final int access$addFailReason(Companion companion, long j2) {
            companion.getClass();
            return (j2 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public static final long access$updateHead(Companion companion, long j2, int i2) {
            companion.getClass();
            return (j2 & (-1073741824)) | ((long) i2);
        }

        public static final long access$updateTail(Companion companion, long j2, int i2) {
            companion.getClass();
            return (j2 & (-1152921503533105153L)) | (((long) i2) << 30);
        }

        public static final long access$wo(Companion companion, long j2, long j3) {
            companion.getClass();
            return j2 & (~j3);
        }
    }

    /* JADX INFO: compiled from: LockFreeMPSCQueue.kt */
    public static final class Placeholder {
    }

    public LockFreeMPSCQueueCore(int i2) {
        this.capacity = i2;
        int i3 = i2 - 1;
        this.mask = i3;
        this.array = new AtomicReferenceArray<>(i2);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i2 & i3) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final boolean close() {
        while (true) {
            long j2 = this._state;
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = this;
            if (_state$FU.compareAndSet(lockFreeMPSCQueueCore, j2, j2 | 2305843009213693952L)) {
                return true;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    public final boolean isEmpty() {
        long j2 = this._state;
        return ((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30));
    }

    public final LockFreeMPSCQueueCore<E> next() {
        long j2;
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore;
        while (true) {
            j2 = this._state;
            if ((j2 & 1152921504606846976L) != 0) {
                lockFreeMPSCQueueCore = this;
                break;
            }
            long j3 = j2 | 1152921504606846976L;
            lockFreeMPSCQueueCore = this;
            if (_state$FU.compareAndSet(lockFreeMPSCQueueCore, j2, j3)) {
                j2 = j3;
                break;
            }
            this = lockFreeMPSCQueueCore;
        }
        while (true) {
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore2 = (LockFreeMPSCQueueCore) lockFreeMPSCQueueCore._next;
            if (lockFreeMPSCQueueCore2 != null) {
                return lockFreeMPSCQueueCore2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$FU;
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore3 = new LockFreeMPSCQueueCore(lockFreeMPSCQueueCore.capacity * 2);
            int i2 = (int) (1073741823 & j2);
            int i3 = (int) ((1152921503533105152L & j2) >> 30);
            while (true) {
                int i4 = lockFreeMPSCQueueCore.mask;
                int i5 = i2 & i4;
                if (i5 != (i4 & i3)) {
                    AtomicReferenceArray<Object> atomicReferenceArray = lockFreeMPSCQueueCore3.array;
                    int i6 = lockFreeMPSCQueueCore3.mask & i2;
                    Object placeholder = lockFreeMPSCQueueCore.array.get(i5);
                    if (placeholder == null) {
                        placeholder = new Placeholder();
                    }
                    atomicReferenceArray.set(i6, placeholder);
                    i2++;
                }
            }
            lockFreeMPSCQueueCore3._state = Companion.access$wo(Companion, j2, 1152921504606846976L);
            atomicReferenceFieldUpdater.compareAndSet(lockFreeMPSCQueueCore, null, lockFreeMPSCQueueCore3);
        }
    }

    public final Object removeFirstOrNull() {
        Object obj;
        LockFreeMPSCQueueCore<E> next = this;
        long j2 = next._state;
        if ((j2 & 1152921504606846976L) != 0) {
            return REMOVE_FROZEN;
        }
        int i2 = (int) (j2 & 1073741823);
        int i3 = (int) ((1152921503533105152L & j2) >> 30);
        int i4 = next.mask;
        if ((i3 & i4) == (i2 & i4) || (obj = next.array.get(i4 & i2)) == null || (obj instanceof Placeholder)) {
            return null;
        }
        int i5 = (i2 + 1) & 1073741823;
        if (_state$FU.compareAndSet(next, j2, Companion.access$updateHead(Companion, j2, i5))) {
            next.array.set(next.mask & i2, null);
            return obj;
        }
        while (true) {
            long j3 = next._state;
            int i6 = (int) (j3 & 1073741823);
            if (i6 != i2) {
                throw new IllegalStateException("This queue can have only one consumer");
            }
            if ((j3 & 1152921504606846976L) != 0) {
                next = next.next();
            } else {
                LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = next;
                if (_state$FU.compareAndSet(lockFreeMPSCQueueCore, j3, Companion.access$updateHead(Companion, j3, i5))) {
                    lockFreeMPSCQueueCore.array.set(i6 & lockFreeMPSCQueueCore.mask, null);
                    next = null;
                } else {
                    next = lockFreeMPSCQueueCore;
                }
            }
            if (next == null) {
                return obj;
            }
        }
    }
}
