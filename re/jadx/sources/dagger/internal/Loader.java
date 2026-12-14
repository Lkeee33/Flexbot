package dagger.internal;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Loader {
    private final Memoizer<ClassLoader, Memoizer<String, Class<?>>> caches = new Memoizer<ClassLoader, Memoizer<String, Class<?>>>() { // from class: dagger.internal.Loader.1
        @Override // dagger.internal.Memoizer
        public Memoizer<String, Class<?>> create(final ClassLoader classLoader) {
            return new Memoizer<String, Class<?>>() { // from class: dagger.internal.Loader.1.1
                @Override // dagger.internal.Memoizer
                public Class<?> create(String str) {
                    try {
                        return classLoader.loadClass(str);
                    } catch (ClassNotFoundException unused) {
                        return Void.class;
                    }
                }
            };
        }
    };

    public abstract Binding<?> getAtInjectBinding(String str, String str2, ClassLoader classLoader, boolean z2);

    public abstract <T> ModuleAdapter<T> getModuleAdapter(Class<T> cls);

    public abstract StaticInjection getStaticInjection(Class<?> cls);

    public <T> T instantiate(String str, ClassLoader classLoader) {
        try {
            Class<?> clsLoadClass = loadClass(classLoader, str);
            if (clsLoadClass == Void.class) {
                return null;
            }
            return (T) clsLoadClass.newInstance();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to initialize ", str), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to initialize ", str), e3);
        }
    }

    public Class<?> loadClass(ClassLoader classLoader, String str) {
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return this.caches.get(classLoader).get(str);
    }
}
