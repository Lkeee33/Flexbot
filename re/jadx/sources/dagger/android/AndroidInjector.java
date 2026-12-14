package dagger.android;

import dagger.BindsInstance;

/* JADX INFO: loaded from: classes19.dex */
public interface AndroidInjector<T> {

    @Deprecated
    public static abstract class Builder<T> implements Factory<T> {
        public abstract AndroidInjector<T> build();

        @Override // dagger.android.AndroidInjector.Factory
        public final AndroidInjector<T> create(T t2) {
            seedInstance(t2);
            return build();
        }

        @BindsInstance
        public abstract void seedInstance(T t2);
    }

    public interface Factory<T> {
        AndroidInjector<T> create(@BindsInstance T t2);
    }

    void inject(T t2);
}
