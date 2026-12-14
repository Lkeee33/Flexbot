package dagger;

import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.FailoverLoader;
import dagger.internal.Keys;
import dagger.internal.Linker;
import dagger.internal.Loader;
import dagger.internal.ModuleAdapter;
import dagger.internal.Modules;
import dagger.internal.ProblemDetector;
import dagger.internal.SetBinding;
import dagger.internal.StaticInjection;
import dagger.internal.ThrowingErrorHandler;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ObjectGraph {

    public static class DaggerObjectGraph extends ObjectGraph {
        private final DaggerObjectGraph base;
        private final Map<String, Class<?>> injectableTypes;
        private final Linker linker;
        private final Loader plugin;
        private final List<SetBinding<?>> setBindings;
        private final Map<Class<?>, StaticInjection> staticInjections;

        public DaggerObjectGraph(DaggerObjectGraph daggerObjectGraph, Linker linker, Loader loader, Map<Class<?>, StaticInjection> map, Map<String, Class<?>> map2, List<SetBinding<?>> list) {
            this.base = daggerObjectGraph;
            this.linker = (Linker) checkNotNull(linker, "linker");
            this.plugin = (Loader) checkNotNull(loader, "plugin");
            this.staticInjections = (Map) checkNotNull(map, "staticInjections");
            this.injectableTypes = (Map) checkNotNull(map2, "injectableTypes");
            this.setBindings = (List) checkNotNull(list, "setBindings");
        }

        private static <T> T checkNotNull(T t2, String str) {
            if (t2 != null) {
                return t2;
            }
            throw new NullPointerException(str);
        }

        private Binding<?> getInjectableTypeBinding(ClassLoader classLoader, String str, String str2) {
            Binding<?> bindingRequestBinding;
            Class<?> cls = null;
            for (DaggerObjectGraph daggerObjectGraph = this; daggerObjectGraph != null; daggerObjectGraph = daggerObjectGraph.base) {
                cls = daggerObjectGraph.injectableTypes.get(str);
                if (cls != null) {
                    break;
                }
            }
            Class<?> cls2 = cls;
            if (cls2 == null) {
                throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("No inject registered for ", str, ". You must explicitly add it to the 'injects' option in one of your modules."));
            }
            synchronized (this.linker) {
                try {
                    bindingRequestBinding = this.linker.requestBinding(str2, cls2, classLoader, false, true);
                    if (bindingRequestBinding == null || !bindingRequestBinding.isLinked()) {
                        this.linker.linkRequested();
                        bindingRequestBinding = this.linker.requestBinding(str2, cls2, classLoader, false, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bindingRequestBinding;
        }

        private Map<String, Binding<?>> linkEverything() {
            Map<String, Binding<?>> mapFullyLinkedBindings = this.linker.fullyLinkedBindings();
            if (mapFullyLinkedBindings != null) {
                return mapFullyLinkedBindings;
            }
            synchronized (this.linker) {
                try {
                    Map<String, Binding<?>> mapFullyLinkedBindings2 = this.linker.fullyLinkedBindings();
                    if (mapFullyLinkedBindings2 != null) {
                        return mapFullyLinkedBindings2;
                    }
                    linkStaticInjections();
                    linkInjectableTypes();
                    return this.linker.linkAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void linkInjectableTypes() {
            for (Map.Entry<String, Class<?>> entry : this.injectableTypes.entrySet()) {
                this.linker.requestBinding(entry.getKey(), entry.getValue(), entry.getValue().getClassLoader(), false, true);
            }
        }

        private void linkStaticInjections() {
            for (Map.Entry<Class<?>, StaticInjection> entry : this.staticInjections.entrySet()) {
                StaticInjection value = entry.getValue();
                if (value == null) {
                    value = this.plugin.getStaticInjection(entry.getKey());
                    entry.setValue(value);
                }
                value.attach(this.linker);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ObjectGraph makeGraph(DaggerObjectGraph daggerObjectGraph, Loader loader, Object... objArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            StandardBindings standardBindings = daggerObjectGraph == null ? new StandardBindings() : new StandardBindings(daggerObjectGraph.setBindings);
            OverridesBindings overridesBindings = new OverridesBindings();
            Iterator<Map.Entry<ModuleAdapter<?>, Object>> it = Modules.loadModules(loader, objArr).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<ModuleAdapter<?>, Object> next = it.next();
                ModuleAdapter<?> key = next.getKey();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    String[] strArr = key.injectableTypes;
                    if (i3 >= strArr.length) {
                        break;
                    }
                    linkedHashMap.put(strArr[i3], key.moduleClass);
                    i3++;
                }
                while (true) {
                    Class<?>[] clsArr = key.staticInjections;
                    if (i2 >= clsArr.length) {
                        try {
                            break;
                        } catch (IllegalArgumentException e2) {
                            throw new IllegalArgumentException(key.moduleClass.getSimpleName() + ": " + e2.getMessage(), e2);
                        }
                    }
                    linkedHashMap2.put(clsArr[i2], null);
                    i2++;
                }
                key.getBindings(key.overrides ? overridesBindings : standardBindings, next.getValue());
            }
            Linker linker = new Linker(daggerObjectGraph != null ? daggerObjectGraph.linker : null, loader, new ThrowingErrorHandler());
            linker.installBindings(standardBindings);
            linker.installBindings(overridesBindings);
            return new DaggerObjectGraph(daggerObjectGraph, linker, loader, linkedHashMap2, linkedHashMap, standardBindings.setBindings);
        }

        @Override // dagger.ObjectGraph
        public <T> T get(Class<T> cls) {
            String str = Keys.get(cls);
            return (T) getInjectableTypeBinding(cls.getClassLoader(), cls.isInterface() ? str : Keys.getMembersKey(cls), str).get();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dagger.ObjectGraph
        public <T> T inject(T t2) {
            String membersKey = Keys.getMembersKey(t2.getClass());
            getInjectableTypeBinding(t2.getClass().getClassLoader(), membersKey, membersKey).injectMembers(t2);
            return t2;
        }

        @Override // dagger.ObjectGraph
        public void injectStatics() {
            synchronized (this.linker) {
                linkStaticInjections();
                this.linker.linkRequested();
                linkStaticInjections();
            }
            Iterator<Map.Entry<Class<?>, StaticInjection>> it = this.staticInjections.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().inject();
            }
        }

        @Override // dagger.ObjectGraph
        public ObjectGraph plus(Object... objArr) {
            linkEverything();
            return makeGraph(this, this.plugin, objArr);
        }

        @Override // dagger.ObjectGraph
        public void validate() {
            new ProblemDetector().detectProblems(linkEverything().values());
        }
    }

    public static final class OverridesBindings extends BindingsGroup {
        @Override // dagger.internal.BindingsGroup
        public Binding<?> contributeSetBinding(String str, SetBinding<?> setBinding) {
            throw new IllegalArgumentException("Module overrides cannot contribute set bindings.");
        }
    }

    public static final class StandardBindings extends BindingsGroup {
        private final List<SetBinding<?>> setBindings;

        public StandardBindings() {
            this.setBindings = new ArrayList();
        }

        public StandardBindings(List<SetBinding<?>> list) {
            this.setBindings = new ArrayList(list.size());
            Iterator<SetBinding<?>> it = list.iterator();
            while (it.hasNext()) {
                SetBinding<?> setBinding = new SetBinding<>(it.next());
                this.setBindings.add(setBinding);
                put(setBinding.provideKey, setBinding);
            }
        }

        @Override // dagger.internal.BindingsGroup
        public Binding<?> contributeSetBinding(String str, SetBinding<?> setBinding) {
            this.setBindings.add(setBinding);
            return super.put(str, setBinding);
        }
    }

    public static ObjectGraph create(Object... objArr) {
        return DaggerObjectGraph.makeGraph(null, new FailoverLoader(), objArr);
    }

    public static ObjectGraph createWith(Loader loader, Object... objArr) {
        return DaggerObjectGraph.makeGraph(null, loader, objArr);
    }

    public abstract <T> T get(Class<T> cls);

    public abstract <T> T inject(T t2);

    public abstract void injectStatics();

    public abstract ObjectGraph plus(Object... objArr);

    public abstract void validate();
}
