package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes14.dex */
public final class LazySet<T> implements Provider<Set<T>> {
    public volatile Set<T> actualSet;
    public volatile Set<Provider<T>> providers;

    public LazySet() {
        throw null;
    }

    public static LazySet<?> fromCollection(Collection<Provider<?>> collection) {
        LazySet<?> lazySet = new LazySet<>();
        lazySet.actualSet = null;
        lazySet.providers = Collections.newSetFromMap(new ConcurrentHashMap());
        lazySet.providers.addAll((Set) collection);
        return lazySet;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        if (this.actualSet == null) {
            synchronized (this) {
                try {
                    if (this.actualSet == null) {
                        this.actualSet = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator<Provider<T>> it = this.providers.iterator();
                                while (it.hasNext()) {
                                    this.actualSet.add(it.next().get());
                                }
                                this.providers = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.actualSet);
    }
}
