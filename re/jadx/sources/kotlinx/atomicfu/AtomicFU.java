package kotlinx.atomicfu;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class AtomicFU {
    public static final AtomicBoolean atomic(boolean z2) {
        return atomic(z2, TraceBase.None.INSTANCE);
    }

    public static final AtomicBoolean atomic(boolean z2, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new AtomicBoolean(z2, trace);
    }

    public static final AtomicInt atomic(int i2) {
        return atomic(i2, (TraceBase) TraceBase.None.INSTANCE);
    }

    public static final AtomicInt atomic(int i2, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new AtomicInt(i2, trace);
    }

    public static final AtomicLong atomic(long j2) {
        return atomic(j2, TraceBase.None.INSTANCE);
    }

    public static final AtomicLong atomic(long j2, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new AtomicLong(j2, trace);
    }

    public static final <T> AtomicRef<T> atomic(T t2) {
        return atomic(t2, TraceBase.None.INSTANCE);
    }

    public static final <T> AtomicRef<T> atomic(T t2, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new AtomicRef<>(t2, trace);
    }

    public static /* synthetic */ AtomicBoolean atomic$default(boolean z2, TraceBase traceBase, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            traceBase = TraceBase.None.INSTANCE;
        }
        return atomic(z2, traceBase);
    }

    public static /* synthetic */ AtomicInt atomic$default(int i2, TraceBase traceBase, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            traceBase = TraceBase.None.INSTANCE;
        }
        return atomic(i2, traceBase);
    }

    public static /* synthetic */ AtomicLong atomic$default(long j2, TraceBase traceBase, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            traceBase = TraceBase.None.INSTANCE;
        }
        return atomic(j2, traceBase);
    }

    public static /* synthetic */ AtomicRef atomic$default(Object obj, TraceBase traceBase, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            traceBase = TraceBase.None.INSTANCE;
        }
        return atomic(obj, traceBase);
    }
}
