package dagger.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public final class SetBinding<T> extends Binding<Set<T>> {
    private final List<Binding<?>> contributors;
    private final SetBinding<T> parent;

    public SetBinding(SetBinding<T> setBinding) {
        super(setBinding.provideKey, null, false, setBinding.requiredBy);
        this.parent = setBinding;
        setLibrary(setBinding.library());
        setDependedOn(setBinding.dependedOn());
        this.contributors = new ArrayList();
    }

    public SetBinding(String str, Object obj) {
        super(str, null, false, obj);
        this.parent = null;
        this.contributors = new ArrayList();
    }

    public static <T> void add(BindingsGroup bindingsGroup, String str, Binding<?> binding) {
        prepareSetBinding(bindingsGroup, str, binding).contributors.add(Linker.scope(binding));
    }

    private static <T> SetBinding<T> prepareSetBinding(BindingsGroup bindingsGroup, String str, Binding<?> binding) {
        Binding<?> binding2 = bindingsGroup.get(str);
        if (binding2 instanceof SetBinding) {
            SetBinding<T> setBinding = (SetBinding) binding2;
            setBinding.setLibrary(setBinding.library() && binding.library());
            return setBinding;
        }
        if (binding2 == null) {
            SetBinding<?> setBinding2 = new SetBinding<>(str, binding.requiredBy);
            setBinding2.setLibrary(binding.library());
            bindingsGroup.contributeSetBinding(str, setBinding2);
            return (SetBinding) bindingsGroup.get(str);
        }
        throw new IllegalArgumentException("Duplicate:\n    " + binding2 + "\n    " + binding);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        Iterator<Binding<?>> it = this.contributors.iterator();
        while (it.hasNext()) {
            it.next().attach(linker);
        }
    }

    @Override // dagger.internal.Binding, javax.inject.Provider
    public Set<T> get() {
        ArrayList arrayList = new ArrayList();
        for (SetBinding<T> setBinding = this; setBinding != null; setBinding = setBinding.parent) {
            int size = setBinding.contributors.size();
            for (int i2 = 0; i2 < size; i2++) {
                Binding<?> binding = setBinding.contributors.get(i2);
                Object obj = binding.get();
                if (binding.provideKey.equals(this.provideKey)) {
                    arrayList.addAll((Set) obj);
                } else {
                    arrayList.add(obj);
                }
            }
        }
        return Collections.unmodifiableSet(new LinkedHashSet(arrayList));
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        while (this != null) {
            set.addAll(this.contributors);
            this = this.parent;
        }
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(Set<T> set) {
        throw new UnsupportedOperationException("Cannot inject members on a contributed Set<T>.");
    }

    public int size() {
        int size = 0;
        while (this != null) {
            size += this.contributors.size();
            this = this.parent;
        }
        return size;
    }

    @Override // dagger.internal.Binding
    public String toString() {
        StringBuilder sb = new StringBuilder("SetBinding[");
        boolean z2 = true;
        while (this != null) {
            int size = this.contributors.size();
            int i2 = 0;
            while (i2 < size) {
                if (!z2) {
                    sb.append(",");
                }
                sb.append(this.contributors.get(i2));
                i2++;
                z2 = false;
            }
            this = this.parent;
        }
        sb.append("]");
        return sb.toString();
    }
}
