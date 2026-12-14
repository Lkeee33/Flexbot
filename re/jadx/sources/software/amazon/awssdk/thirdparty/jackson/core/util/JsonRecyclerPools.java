package software.amazon.awssdk.thirdparty.jackson.core.util;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes21.dex */
public final class JsonRecyclerPools {

    public static class BoundedPool extends RecyclerPool.BoundedPoolBase<Object> {
        protected static final BoundedPool GLOBAL = new BoundedPool(-1);
        private static final long serialVersionUID = 1;

        public static BoundedPool construct(int i2) {
            if (i2 > 0) {
                return new BoundedPool(i2);
            }
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "capacity must be > 0, was: "));
        }
    }

    public static class ConcurrentDequePool extends RecyclerPool.ConcurrentDequePoolBase<Object> {
        protected static final ConcurrentDequePool GLOBAL = new ConcurrentDequePool();
        private static final long serialVersionUID = 1;

        public ConcurrentDequePool() {
            new ConcurrentLinkedDeque();
        }

        public static ConcurrentDequePool construct() {
            return new ConcurrentDequePool();
        }
    }

    @Deprecated
    public static class LockFreePool extends RecyclerPool.LockFreePoolBase<Object> {
        protected static final LockFreePool GLOBAL = new LockFreePool();
        private static final long serialVersionUID = 1;

        public LockFreePool() {
            new AtomicReference();
        }

        public static LockFreePool construct() {
            return new LockFreePool();
        }
    }

    public static class NonRecyclingPool extends RecyclerPool.NonRecyclingPoolBase<Object> {
        protected static final NonRecyclingPool GLOBAL = new NonRecyclingPool();
        private static final long serialVersionUID = 1;
    }

    public static class ThreadLocalPool extends RecyclerPool.ThreadLocalPoolBase<Object> {
        protected static final ThreadLocalPool GLOBAL = new ThreadLocalPool();
        private static final long serialVersionUID = 1;

        private ThreadLocalPool() {
        }
    }

    public static RecyclerPool<Object> defaultPool() {
        return threadLocalPool();
    }

    public static RecyclerPool<Object> newBoundedPool(int i2) {
        return BoundedPool.construct(i2);
    }

    public static RecyclerPool<Object> newConcurrentDequePool() {
        return ConcurrentDequePool.construct();
    }

    @Deprecated
    public static RecyclerPool<Object> newLockFreePool() {
        return LockFreePool.construct();
    }

    public static RecyclerPool<Object> nonRecyclingPool() {
        return NonRecyclingPool.GLOBAL;
    }

    public static RecyclerPool<Object> sharedBoundedPool() {
        return BoundedPool.GLOBAL;
    }

    public static RecyclerPool<Object> sharedConcurrentDequePool() {
        return ConcurrentDequePool.GLOBAL;
    }

    @Deprecated
    public static RecyclerPool<Object> sharedLockFreePool() {
        return LockFreePool.GLOBAL;
    }

    public static RecyclerPool<Object> threadLocalPool() {
        return ThreadLocalPool.GLOBAL;
    }
}
