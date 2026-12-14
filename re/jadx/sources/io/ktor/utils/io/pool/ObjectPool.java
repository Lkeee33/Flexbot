package io.ktor.utils.io.pool;

import java.io.Closeable;

/* JADX INFO: compiled from: Pool.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ObjectPool<T> extends Closeable {

    /* JADX INFO: compiled from: Pool.kt */
    public static final class DefaultImpls {
        public static <T> void close(ObjectPool<T> objectPool) {
            objectPool.dispose();
        }
    }

    T borrow();

    void dispose();

    void recycle(T t2);
}
