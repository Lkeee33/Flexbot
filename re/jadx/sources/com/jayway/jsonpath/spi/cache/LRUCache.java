package com.jayway.jsonpath.spi.cache;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes16.dex */
public final class LRUCache implements Cache {
    public final ReentrantLock lock = new ReentrantLock();
    public final ConcurrentHashMap map = new ConcurrentHashMap();
    public final LinkedList queue = new LinkedList();
    public final int limit = 400;

    public final void removeThenAddKey(String str) {
        LinkedList linkedList = this.queue;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            linkedList.removeFirstOccurrence(str);
            linkedList.addFirst(str);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String toString() {
        return this.map.toString();
    }
}
