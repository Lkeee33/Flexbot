package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes19.dex */
final class LazyBinding<T> extends Binding<Lazy<T>> {
    private static final Object NOT_PRESENT = new Object();
    private Binding<T> delegate;
    private final String lazyKey;
    private final ClassLoader loader;

    public LazyBinding(String str, Object obj, ClassLoader classLoader, String str2) {
        super(str, null, false, obj);
        this.loader = classLoader;
        this.lazyKey = str2;
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.delegate = (Binding<T>) linker.requestBinding(this.lazyKey, this.requiredBy, this.loader);
    }

    @Override // dagger.internal.Binding, javax.inject.Provider
    public Lazy<T> get() {
        return new Lazy<T>() { // from class: dagger.internal.LazyBinding.1
            private volatile Object cacheValue = LazyBinding.NOT_PRESENT;

            @Override // dagger.Lazy
            public T get() {
                if (this.cacheValue == LazyBinding.NOT_PRESENT) {
                    synchronized (this) {
                        try {
                            if (this.cacheValue == LazyBinding.NOT_PRESENT) {
                                this.cacheValue = LazyBinding.this.delegate.get();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return (T) this.cacheValue;
            }
        };
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(Lazy<T> lazy) {
        throw new UnsupportedOperationException();
    }
}
