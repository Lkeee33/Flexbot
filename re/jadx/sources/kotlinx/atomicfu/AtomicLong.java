package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class AtomicLong {
    private static final Companion Companion = new Companion(0);
    private static final AtomicLongFieldUpdater<AtomicLong> FU = AtomicLongFieldUpdater.newUpdater(AtomicLong.class, "value");
    public final TraceBase trace;
    private volatile long value;

    /* JADX INFO: compiled from: AtomicFU.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R2\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlinx/atomicfu/AtomicLong$Companion;", "", "<init>", "()V", "FU", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "Lkotlinx/atomicfu/AtomicLong;", "kotlin.jvm.PlatformType", "atomicfu"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AtomicLong(long j2, TraceBase trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.trace = trace;
        this.value = j2;
    }

    @Deprecated
    public static /* synthetic */ void getTrace$annotations() {
    }

    public final void addAndGet(long j2) {
        long jAddAndGet = FU.addAndGet(this, j2);
        TraceBase.None none = TraceBase.None.INSTANCE;
        TraceBase traceBase = this.trace;
        if (traceBase != none) {
            StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "addAndGet(", "):");
            sbM.append(jAddAndGet);
            String string = sbM.toString();
            traceBase.getClass();
            TraceBase.append(string);
        }
    }

    public final boolean compareAndSet(long j2, long j3) {
        boolean zCompareAndSet = FU.compareAndSet(this, j2, j3);
        if (zCompareAndSet) {
            TraceBase.None none = TraceBase.None.INSTANCE;
            TraceBase traceBase = this.trace;
            if (traceBase != none) {
                StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "CAS(", ", ");
                sbM.append(j3);
                sbM.append(')');
                String string = sbM.toString();
                traceBase.getClass();
                TraceBase.append(string);
            }
        }
        return zCompareAndSet;
    }

    public final long getAndAdd(long j2) {
        long andAdd = FU.getAndAdd(this, j2);
        TraceBase.None none = TraceBase.None.INSTANCE;
        TraceBase traceBase = this.trace;
        if (traceBase != none) {
            StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "getAndAdd(", "):");
            sbM.append(andAdd);
            String string = sbM.toString();
            traceBase.getClass();
            TraceBase.append(string);
        }
        return andAdd;
    }

    public final long getValue() {
        return this.value;
    }

    public final long incrementAndGet() {
        long jIncrementAndGet = FU.incrementAndGet(this);
        TraceBase.None none = TraceBase.None.INSTANCE;
        TraceBase traceBase = this.trace;
        if (traceBase != none) {
            traceBase.getClass();
            TraceBase.append("incAndGet():" + jIncrementAndGet);
        }
        return jIncrementAndGet;
    }

    public final void setValue(long j2) {
        this.value = j2;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.getClass();
            TraceBase.append("set(" + j2 + ')');
        }
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
