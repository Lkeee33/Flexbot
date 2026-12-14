package io.ktor.utils.io.pool;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: DefaultPool.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class DefaultPool<T> implements ObjectPool<T> {
    public static final Companion Companion = new Companion(0);
    private static final AtomicLongFieldUpdater<DefaultPool<?>> Top;
    public final AtomicReferenceArray<T> instances;
    public final int maxIndex;
    public final int[] next;
    public final int shift;
    private volatile long top;

    /* JADX INFO: compiled from: DefaultPool.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool$Companion;", "", "()V", "Top", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "Lio/ktor/utils/io/pool/DefaultPool;", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        AtomicLongFieldUpdater<DefaultPool<?>> atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, new MutablePropertyReference1Impl() { // from class: io.ktor.utils.io.pool.DefaultPool$Companion$Top$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return Long.valueOf(((DefaultPool) obj).top);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public final void set(Object obj, Object obj2) {
                ((DefaultPool) obj).top = ((Number) obj2).longValue();
            }
        }.getName());
        Intrinsics.checkNotNullExpressionValue(atomicLongFieldUpdaterNewUpdater, "newUpdater(Owner::class.java, p.name)");
        Top = atomicLongFieldUpdaterNewUpdater;
    }

    public DefaultPool(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "capacity should be positive but it is ").toString());
        }
        if (i2 > 536870911) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "capacity should be less or equal to 536870911 but it is ").toString());
        }
        int iHighestOneBit = Integer.highestOneBit((i2 * 4) - 1) * 2;
        this.maxIndex = iHighestOneBit;
        this.shift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i3 = iHighestOneBit + 1;
        this.instances = new AtomicReferenceArray<>(i3);
        this.next = new int[i3];
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final T borrow() {
        T tClearInstance;
        T tTryPop = tryPop();
        return (tTryPop == null || (tClearInstance = clearInstance(tTryPop)) == null) ? produceInstance() : tClearInstance;
    }

    public T clearInstance(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return instance;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ObjectPool.DefaultImpls.close(this);
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void dispose() {
        while (true) {
            T tTryPop = tryPop();
            if (tTryPop == null) {
                return;
            } else {
                disposeInstance(tTryPop);
            }
        }
    }

    public void disposeInstance(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    public abstract T produceInstance();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void recycle(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        validateInstance(instance);
        int iIdentityHashCode = ((System.identityHashCode(instance) * (-1640531527)) >>> this.shift) + 1;
        int i2 = 0;
        while (i2 < 8) {
            if (!this.instances.compareAndSet(iIdentityHashCode, null, instance)) {
                DefaultPool<T> defaultPool = this;
                iIdentityHashCode--;
                if (iIdentityHashCode == 0) {
                    iIdentityHashCode = defaultPool.maxIndex;
                }
                i2++;
                this = defaultPool;
            } else {
                if (iIdentityHashCode <= 0) {
                    throw new IllegalArgumentException("index should be positive");
                }
                while (true) {
                    long j2 = this.top;
                    long j3 = iIdentityHashCode;
                    this.next[iIdentityHashCode] = (int) (4294967295L & j2);
                    DefaultPool<T> defaultPool2 = this;
                    if (Top.compareAndSet(defaultPool2, j2, j3 | ((((j2 >> 32) & 4294967295L) + 1) << 32))) {
                        return;
                    } else {
                        this = defaultPool2;
                    }
                }
            }
        }
        this.disposeInstance(instance);
    }

    public final T tryPop() {
        int i2;
        DefaultPool<T> defaultPool;
        while (true) {
            long j2 = this.top;
            if (j2 != 0) {
                long j3 = ((j2 >> 32) & 4294967295L) + 1;
                i2 = (int) (4294967295L & j2);
                if (i2 != 0) {
                    defaultPool = this;
                    if (Top.compareAndSet(defaultPool, j2, (j3 << 32) | ((long) this.next[i2]))) {
                        break;
                    }
                    this = defaultPool;
                }
            }
            i2 = 0;
            defaultPool = this;
            break;
        }
        if (i2 == 0) {
            return null;
        }
        return defaultPool.instances.getAndSet(i2, null);
    }

    public void validateInstance(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }
}
