package dagger.android;

import dagger.internal.DaggerCollections;
import dagger.internal.Preconditions;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes19.dex */
public final class DispatchingAndroidInjector<T> implements AndroidInjector<T> {
    private static final String NO_SUPERTYPES_BOUND_FORMAT = "No injector factory bound for Class<%s>";
    private static final String SUPERTYPES_BOUND_FORMAT = "No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?";
    private final Map<String, Provider<AndroidInjector.Factory<?>>> injectorFactories;

    public static final class InvalidInjectorBindingException extends RuntimeException {
        public InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    @Inject
    public DispatchingAndroidInjector(Map<Class<?>, Provider<AndroidInjector.Factory<?>>> map, Map<String, Provider<AndroidInjector.Factory<?>>> map2) {
        this.injectorFactories = merge(map, map2);
    }

    private String errorMessageSuggestions(T t2) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t2.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.injectorFactories.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("No injector factory bound for Class<", t2.getClass().getCanonicalName(), ">") : String.format(SUPERTYPES_BOUND_FORMAT, t2.getClass().getCanonicalName(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C, V> Map<String, Provider<AndroidInjector.Factory<?>>> merge(Map<Class<? extends C>, V> map, Map<String, V> map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(map2.size() + map.size());
        linkedHashMapNewLinkedHashMapWithExpectedSize.putAll(map2);
        for (Map.Entry<Class<? extends C>, V> entry : map.entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }

    @Override // dagger.android.AndroidInjector
    public void inject(T t2) {
        if (!maybeInject(t2)) {
            throw new IllegalArgumentException(errorMessageSuggestions(t2));
        }
    }

    public boolean maybeInject(T t2) {
        Provider<AndroidInjector.Factory<?>> provider = this.injectorFactories.get(t2.getClass().getName());
        if (provider == null) {
            return false;
        }
        AndroidInjector.Factory<?> factory = provider.get();
        try {
            ((AndroidInjector) Preconditions.checkNotNull(factory.create(t2), "%s.create(I) should not return null.", factory.getClass())).inject(t2);
            return true;
        } catch (ClassCastException e2) {
            throw new InvalidInjectorBindingException(StringUtils$$ExternalSyntheticLambda0.m(factory.getClass().getCanonicalName(), " does not implement AndroidInjector.Factory<", t2.getClass().getCanonicalName(), ">"), e2);
        }
    }
}
