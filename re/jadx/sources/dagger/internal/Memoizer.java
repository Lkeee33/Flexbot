package dagger.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes19.dex */
abstract class Memoizer<K, V> {
    private final Map<K, V> map = new LinkedHashMap();
    private final Lock readLock;
    private final Lock writeLock;

    public Memoizer() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
    }

    public abstract V create(K k2);

    public final V get(K k2) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        this.readLock.lock();
        try {
            V v2 = this.map.get(k2);
            if (v2 != null) {
                this.readLock.unlock();
                return v2;
            }
            this.readLock.unlock();
            V vCreate = create(k2);
            if (vCreate == null) {
                throw new NullPointerException("create returned null");
            }
            this.writeLock.lock();
            try {
                this.map.put(k2, vCreate);
                return vCreate;
            } finally {
                this.writeLock.unlock();
            }
        } catch (Throwable th) {
            this.readLock.unlock();
            throw th;
        }
    }

    public final String toString() {
        this.readLock.lock();
        try {
            return this.map.toString();
        } finally {
            this.readLock.unlock();
        }
    }
}
