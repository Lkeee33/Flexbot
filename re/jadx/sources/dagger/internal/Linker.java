package dagger.internal;

import a.G$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public final class Linker {
    private static final Object UNINITIALIZED = new Object();
    private final Linker base;
    private final ErrorHandler errorHandler;
    private final Loader plugin;
    private final Queue<Binding<?>> toLink = new ArrayQueue();
    private boolean attachSuccess = true;
    private final List<String> errors = new ArrayList();
    private final Map<String, Binding<?>> bindings = new HashMap();
    private volatile Map<String, Binding<?>> linkedBindings = null;

    public static class DeferredBinding extends Binding<Object> {
        final ClassLoader classLoader;
        final String deferredKey;
        final boolean mustHaveInjections;

        private DeferredBinding(String str, ClassLoader classLoader, Object obj, boolean z2) {
            super(null, null, false, obj);
            this.deferredKey = str;
            this.classLoader = classLoader;
            this.mustHaveInjections = z2;
        }

        @Override // dagger.internal.Binding
        public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
            throw new UnsupportedOperationException("Deferred bindings must resolve first.");
        }

        @Override // dagger.internal.Binding, dagger.MembersInjector
        public void injectMembers(Object obj) {
            throw new UnsupportedOperationException("Deferred bindings must resolve first.");
        }

        @Override // dagger.internal.Binding
        public String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("DeferredBinding[deferredKey="), this.deferredKey, "]");
        }
    }

    public interface ErrorHandler {
        public static final ErrorHandler NULL = new ErrorHandler() { // from class: dagger.internal.Linker.ErrorHandler.1
            @Override // dagger.internal.Linker.ErrorHandler
            public void handleErrors(List<String> list) {
            }
        };

        void handleErrors(List<String> list);
    }

    public static class SingletonBinding<T> extends Binding<T> {
        private final Binding<T> binding;
        private volatile Object onlyInstance;

        private SingletonBinding(Binding<T> binding) {
            super(binding.provideKey, binding.membersKey, true, binding.requiredBy);
            this.onlyInstance = Linker.UNINITIALIZED;
            this.binding = binding;
        }

        @Override // dagger.internal.Binding
        public void attach(Linker linker) {
            this.binding.attach(linker);
        }

        @Override // dagger.internal.Binding
        public boolean dependedOn() {
            return this.binding.dependedOn();
        }

        @Override // dagger.internal.Binding, javax.inject.Provider
        public T get() {
            if (this.onlyInstance == Linker.UNINITIALIZED) {
                synchronized (this) {
                    try {
                        if (this.onlyInstance == Linker.UNINITIALIZED) {
                            this.onlyInstance = this.binding.get();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) this.onlyInstance;
        }

        @Override // dagger.internal.Binding
        public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
            this.binding.getDependencies(set, set2);
        }

        @Override // dagger.internal.Binding, dagger.MembersInjector
        public void injectMembers(T t2) {
            this.binding.injectMembers(t2);
        }

        @Override // dagger.internal.Binding
        public boolean isCycleFree() {
            return this.binding.isCycleFree();
        }

        @Override // dagger.internal.Binding
        public boolean isLinked() {
            return this.binding.isLinked();
        }

        @Override // dagger.internal.Binding
        public boolean isSingleton() {
            return true;
        }

        @Override // dagger.internal.Binding
        public boolean isVisiting() {
            return this.binding.isVisiting();
        }

        @Override // dagger.internal.Binding
        public boolean library() {
            return this.binding.library();
        }

        @Override // dagger.internal.Binding
        public void setCycleFree(boolean z2) {
            this.binding.setCycleFree(z2);
        }

        @Override // dagger.internal.Binding
        public void setDependedOn(boolean z2) {
            this.binding.setDependedOn(z2);
        }

        @Override // dagger.internal.Binding
        public void setLibrary(boolean z2) {
            this.binding.setLibrary(true);
        }

        @Override // dagger.internal.Binding
        public void setLinked() {
            this.binding.setLinked();
        }

        @Override // dagger.internal.Binding
        public void setVisiting(boolean z2) {
            this.binding.setVisiting(z2);
        }

        @Override // dagger.internal.Binding
        public String toString() {
            return "@Singleton/" + this.binding.toString();
        }
    }

    public Linker(Linker linker, Loader loader, ErrorHandler errorHandler) {
        if (loader == null) {
            throw new NullPointerException("plugin");
        }
        if (errorHandler == null) {
            throw new NullPointerException("errorHandler");
        }
        this.base = linker;
        this.plugin = loader;
        this.errorHandler = errorHandler;
    }

    private void addError(String str) {
        this.errors.add(str);
    }

    private void assertLockHeld() {
        if (!Thread.holdsLock(this)) {
            throw new AssertionError();
        }
    }

    private Binding<?> createBinding(String str, Object obj, ClassLoader classLoader, boolean z2) {
        String builtInBindingsKey = Keys.getBuiltInBindingsKey(str);
        if (builtInBindingsKey != null) {
            return new BuiltInBinding(str, obj, classLoader, builtInBindingsKey);
        }
        String lazyKey = Keys.getLazyKey(str);
        if (lazyKey != null) {
            return new LazyBinding(str, obj, classLoader, lazyKey);
        }
        String className = Keys.getClassName(str);
        if (className == null || Keys.isAnnotated(str)) {
            throw new IllegalArgumentException(str);
        }
        Binding<?> atInjectBinding = this.plugin.getAtInjectBinding(str, className, classLoader, z2);
        if (atInjectBinding != null) {
            return atInjectBinding;
        }
        throw new Binding.InvalidBindingException(className, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("could not be bound with key ", str));
    }

    private <T> void putBinding(Binding<T> binding) {
        String str = binding.provideKey;
        if (str != null) {
            putIfAbsent(this.bindings, str, binding);
        }
        String str2 = binding.membersKey;
        if (str2 != null) {
            putIfAbsent(this.bindings, str2, binding);
        }
    }

    private <K, V> void putIfAbsent(Map<K, V> map, K k2, V v2) {
        V vPut = map.put(k2, v2);
        if (vPut != null) {
            map.put(k2, vPut);
        }
    }

    public static <T> Binding<T> scope(Binding<T> binding) {
        return (!binding.isSingleton() || (binding instanceof SingletonBinding)) ? binding : new SingletonBinding(binding);
    }

    public Map<String, Binding<?>> fullyLinkedBindings() {
        return this.linkedBindings;
    }

    public void installBindings(BindingsGroup bindingsGroup) {
        if (this.linkedBindings != null) {
            throw new IllegalStateException("Cannot install further bindings after calling linkAll().");
        }
        for (Map.Entry<String, Binding<?>> entry : bindingsGroup.entrySet()) {
            this.bindings.put(entry.getKey(), scope(entry.getValue()));
        }
    }

    public Map<String, Binding<?>> linkAll() {
        assertLockHeld();
        if (this.linkedBindings != null) {
            return this.linkedBindings;
        }
        for (Binding<?> binding : this.bindings.values()) {
            if (!binding.isLinked()) {
                this.toLink.add(binding);
            }
        }
        linkRequested();
        this.linkedBindings = Collections.unmodifiableMap(this.bindings);
        return this.linkedBindings;
    }

    public void linkRequested() {
        assertLockHeld();
        while (true) {
            Binding<?> bindingPoll = this.toLink.poll();
            if (bindingPoll == null) {
                try {
                    this.errorHandler.handleErrors(this.errors);
                    return;
                } finally {
                    this.errors.clear();
                }
            }
            if (bindingPoll instanceof DeferredBinding) {
                DeferredBinding deferredBinding = (DeferredBinding) bindingPoll;
                String str = deferredBinding.deferredKey;
                boolean z2 = deferredBinding.mustHaveInjections;
                if (this.bindings.containsKey(str)) {
                    continue;
                } else {
                    try {
                        Binding<?> bindingCreateBinding = createBinding(str, bindingPoll.requiredBy, deferredBinding.classLoader, z2);
                        bindingCreateBinding.setLibrary(bindingPoll.library());
                        bindingCreateBinding.setDependedOn(bindingPoll.dependedOn());
                        if (!str.equals(bindingCreateBinding.provideKey) && !str.equals(bindingCreateBinding.membersKey)) {
                            throw new IllegalStateException("Unable to create binding for " + str);
                        }
                        Binding<?> bindingScope = scope(bindingCreateBinding);
                        this.toLink.add(bindingScope);
                        putBinding(bindingScope);
                    } catch (Binding.InvalidBindingException e2) {
                        addError(e2.type + " " + e2.getMessage() + " required by " + bindingPoll.requiredBy);
                        this.bindings.put(str, Binding.UNRESOLVED);
                    } catch (IllegalArgumentException e3) {
                        addError(e3.getMessage() + " required by " + bindingPoll.requiredBy);
                        this.bindings.put(str, Binding.UNRESOLVED);
                    } catch (UnsupportedOperationException e4) {
                        addError("Unsupported: " + e4.getMessage() + " required by " + bindingPoll.requiredBy);
                        this.bindings.put(str, Binding.UNRESOLVED);
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception e6) {
                        throw new RuntimeException(e6);
                    }
                }
            } else {
                this.attachSuccess = true;
                bindingPoll.attach(this);
                if (this.attachSuccess) {
                    bindingPoll.setLinked();
                } else {
                    this.toLink.add(bindingPoll);
                }
            }
        }
    }

    @Deprecated
    public Binding<?> requestBinding(String str, Object obj) {
        return requestBinding(str, obj, Linker.class.getClassLoader(), true, true);
    }

    public Binding<?> requestBinding(String str, Object obj, ClassLoader classLoader) {
        return requestBinding(str, obj, classLoader, true, true);
    }

    public Binding<?> requestBinding(String str, Object obj, ClassLoader classLoader, boolean z2, boolean z3) {
        assertLockHeld();
        Binding<?> binding = null;
        for (Linker linker = this; linker != null; linker = linker.base) {
            binding = linker.bindings.get(str);
            if (binding != null) {
                if (linker != this && !binding.isLinked()) {
                    throw new AssertionError();
                }
                break;
                break;
            }
        }
        if (binding != null) {
            if (!binding.isLinked()) {
                this.toLink.add(binding);
            }
            binding.setLibrary(z3);
            binding.setDependedOn(true);
            return binding;
        }
        DeferredBinding deferredBinding = new DeferredBinding(str, classLoader, obj, z2);
        deferredBinding.setLibrary(z3);
        deferredBinding.setDependedOn(true);
        this.toLink.add(deferredBinding);
        this.attachSuccess = false;
        return null;
    }

    @Deprecated
    public Binding<?> requestBinding(String str, Object obj, boolean z2, boolean z3) {
        return requestBinding(str, obj, Linker.class.getClassLoader(), z2, z3);
    }
}
