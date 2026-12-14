package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LockFreeTaskQueueCore<E> {
    public static final int ADD_CLOSED = 2;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_SUCCESS = 0;
    public static final int CAPACITY_BITS = 30;
    public static final long CLOSED_MASK = 2305843009213693952L;
    public static final int CLOSED_SHIFT = 61;
    public static final long FROZEN_MASK = 1152921504606846976L;
    public static final int FROZEN_SHIFT = 60;
    public static final long HEAD_MASK = 1073741823;
    public static final int HEAD_SHIFT = 0;
    public static final int INITIAL_CAPACITY = 8;
    public static final int MAX_CAPACITY_MASK = 1073741823;
    public static final int MIN_ADD_SPIN_CAPACITY = 1024;
    public static final long TAIL_MASK = 1152921503533105152L;
    public static final int TAIL_SHIFT = 30;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final /* synthetic */ AtomicReferenceArray array;
    public final int capacity;
    public final int mask;
    public final boolean singleConsumer;
    public static final Companion Companion = new Companion(null);
    private static final /* synthetic */ AtomicReferenceFieldUpdater _next$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater _state$volatile$FU = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state$volatile");
    public static final Symbol REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;", "", "<init>", "()V", "", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "MIN_ADD_SPIN_CAPACITY", "Lkotlinx/coroutines/internal/Symbol;", "REMOVE_FROZEN", "Lkotlinx/coroutines/internal/Symbol;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    public static final class Placeholder {
        public final int index;

        public Placeholder(int i2) {
            this.index = i2;
        }
    }

    public LockFreeTaskQueueCore(int i2, boolean z2) {
        this.capacity = i2;
        this.singleConsumer = z2;
        int i3 = i2 - 1;
        this.mask = i3;
        this.array = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i2 & i3) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int addLast(E e2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) != 0) {
                Companion.getClass();
                return (CLOSED_MASK & j2) != 0 ? 2 : 1;
            }
            int i2 = (int) (HEAD_MASK & j2);
            int i3 = (int) ((TAIL_MASK & j2) >> 30);
            int i4 = this.mask;
            if (((i3 + 2) & i4) == (i2 & i4)) {
                return 1;
            }
            boolean z2 = this.singleConsumer;
            AtomicReferenceArray atomicReferenceArray = this.array;
            if (z2 || atomicReferenceArray.get(i3 & i4) == null) {
                int i5 = (i3 + 1) & MAX_CAPACITY_MASK;
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = _state$volatile$FU;
                Companion.getClass();
                LockFreeTaskQueueCore<E> lockFreeTaskQueueCore = this;
                if (atomicLongFieldUpdater2.compareAndSet(lockFreeTaskQueueCore, j2, (((long) i5) << 30) | ((-1152921503533105153L) & j2))) {
                    atomicReferenceArray.set(i3 & i4, e2);
                    LockFreeTaskQueueCore<E> next = lockFreeTaskQueueCore;
                    while ((_state$volatile$FU.get(next) & FROZEN_MASK) != 0) {
                        next = next.next();
                        AtomicReferenceArray atomicReferenceArray2 = next.array;
                        int i6 = next.mask & i3;
                        Object obj = atomicReferenceArray2.get(i6);
                        if ((obj instanceof Placeholder) && ((Placeholder) obj).index == i3) {
                            atomicReferenceArray2.set(i6, e2);
                        } else {
                            next = null;
                        }
                        if (next == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = lockFreeTaskQueueCore;
            } else {
                int i7 = this.capacity;
                if (i7 < 1024 || ((i3 - i2) & MAX_CAPACITY_MASK) > (i7 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean close() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & CLOSED_MASK) != 0) {
                return true;
            }
            if ((FROZEN_MASK & j2) != 0) {
                return false;
            }
            LockFreeTaskQueueCore<E> lockFreeTaskQueueCore = this;
            if (atomicLongFieldUpdater.compareAndSet(lockFreeTaskQueueCore, j2, CLOSED_MASK | j2)) {
                return true;
            }
            this = lockFreeTaskQueueCore;
        }
    }

    public final int getSize() {
        long j2 = _state$volatile$FU.get(this);
        return 1073741823 & (((int) ((j2 & TAIL_MASK) >> 30)) - ((int) (HEAD_MASK & j2)));
    }

    public final boolean isEmpty() {
        long j2 = _state$volatile$FU.get(this);
        return ((int) (HEAD_MASK & j2)) == ((int) ((j2 & TAIL_MASK) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LockFreeTaskQueueCore<E> next() {
        long j2;
        LockFreeTaskQueueCore<E> lockFreeTaskQueueCore;
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & FROZEN_MASK) != 0) {
                lockFreeTaskQueueCore = this;
                break;
            }
            long j3 = FROZEN_MASK | j2;
            lockFreeTaskQueueCore = this;
            if (atomicLongFieldUpdater.compareAndSet(lockFreeTaskQueueCore, j2, j3)) {
                j2 = j3;
                break;
            }
            this = lockFreeTaskQueueCore;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
        while (true) {
            LockFreeTaskQueueCore<E> lockFreeTaskQueueCore2 = (LockFreeTaskQueueCore) atomicReferenceFieldUpdater.get(lockFreeTaskQueueCore);
            if (lockFreeTaskQueueCore2 != null) {
                return lockFreeTaskQueueCore2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _next$volatile$FU;
            LockFreeTaskQueueCore lockFreeTaskQueueCore3 = new LockFreeTaskQueueCore(lockFreeTaskQueueCore.capacity * 2, lockFreeTaskQueueCore.singleConsumer);
            int i2 = (int) (HEAD_MASK & j2);
            int i3 = (int) ((TAIL_MASK & j2) >> 30);
            while (true) {
                int i4 = lockFreeTaskQueueCore.mask;
                int i5 = i2 & i4;
                if (i5 != (i4 & i3)) {
                    Object placeholder = lockFreeTaskQueueCore.array.get(i5);
                    if (placeholder == null) {
                        placeholder = new Placeholder(i2);
                    }
                    lockFreeTaskQueueCore3.array.set(lockFreeTaskQueueCore3.mask & i2, placeholder);
                    i2++;
                }
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = _state$volatile$FU;
            Companion.getClass();
            atomicLongFieldUpdater2.set(lockFreeTaskQueueCore3, (-1152921504606846977L) & j2);
            atomicReferenceFieldUpdater2.compareAndSet(lockFreeTaskQueueCore, null, lockFreeTaskQueueCore3);
        }
    }

    public final Object removeFirstOrNull() {
        LockFreeTaskQueueCore<E> next = this;
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(next);
            if ((j2 & FROZEN_MASK) != 0) {
                return REMOVE_FROZEN;
            }
            int i2 = (int) (j2 & HEAD_MASK);
            int i3 = (int) ((TAIL_MASK & j2) >> 30);
            int i4 = next.mask;
            int i5 = i2 & i4;
            if ((i3 & i4) != i5) {
                AtomicReferenceArray atomicReferenceArray = next.array;
                Object obj = atomicReferenceArray.get(i5);
                boolean z2 = next.singleConsumer;
                if (obj == null) {
                    if (z2) {
                    }
                } else if (!(obj instanceof Placeholder)) {
                    int i6 = (i2 + 1) & MAX_CAPACITY_MASK;
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = _state$volatile$FU;
                    Companion.getClass();
                    long j3 = i6;
                    if (atomicLongFieldUpdater2.compareAndSet(next, j2, (j2 & (-1073741824)) | j3)) {
                        atomicReferenceArray.set(i5, null);
                        return obj;
                    }
                    next = this;
                    if (z2) {
                        do {
                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = _state$volatile$FU;
                            while (true) {
                                long j4 = atomicLongFieldUpdater3.get(next);
                                int i7 = (int) (j4 & HEAD_MASK);
                                if ((j4 & FROZEN_MASK) != 0) {
                                    next = next.next();
                                    break;
                                }
                                AtomicLongFieldUpdater atomicLongFieldUpdater4 = _state$volatile$FU;
                                Companion.getClass();
                                LockFreeTaskQueueCore<E> lockFreeTaskQueueCore = next;
                                if (atomicLongFieldUpdater4.compareAndSet(lockFreeTaskQueueCore, j4, (j4 & (-1073741824)) | j3)) {
                                    lockFreeTaskQueueCore.array.set(lockFreeTaskQueueCore.mask & i7, null);
                                    next = null;
                                    break;
                                }
                                next = lockFreeTaskQueueCore;
                            }
                        } while (next != null);
                        return obj;
                    }
                }
            }
            return null;
        }
    }
}
