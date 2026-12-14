package dagger.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public abstract class BindingsGroup {
    private final Map<String, Binding<?>> bindings = new LinkedHashMap();

    public Binding<?> contributeProvidesBinding(String str, ProvidesBinding<?> providesBinding) {
        return put(str, providesBinding);
    }

    public abstract Binding<?> contributeSetBinding(String str, SetBinding<?> setBinding);

    public final Set<Map.Entry<String, Binding<?>>> entrySet() {
        return this.bindings.entrySet();
    }

    public Binding<?> get(String str) {
        return this.bindings.get(str);
    }

    public Binding<?> put(String str, Binding<?> binding) {
        Binding<?> bindingPut = this.bindings.put(str, binding);
        if (bindingPut == null) {
            return null;
        }
        this.bindings.put(str, bindingPut);
        throw new IllegalArgumentException("Duplicate:\n    " + bindingPut + "\n    " + binding);
    }

    public String toString() {
        return getClass().getSimpleName() + this.bindings.toString();
    }
}
