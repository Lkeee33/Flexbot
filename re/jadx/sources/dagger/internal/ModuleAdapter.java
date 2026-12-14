package dagger.internal;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ModuleAdapter<T> {
    public final boolean complete;
    public final Class<?>[] includes;
    public final String[] injectableTypes;
    public final boolean library;
    public final Class<T> moduleClass;
    public final boolean overrides;
    public final Class<?>[] staticInjections;

    public ModuleAdapter(Class<T> cls, String[] strArr, Class<?>[] clsArr, boolean z2, Class<?>[] clsArr2, boolean z3, boolean z4) {
        this.moduleClass = cls;
        this.injectableTypes = strArr;
        this.staticInjections = clsArr;
        this.overrides = z2;
        this.includes = clsArr2;
        this.complete = z3;
        this.library = z4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ModuleAdapter) {
            return this.moduleClass.equals(((ModuleAdapter) obj).moduleClass);
        }
        return false;
    }

    public void getBindings(BindingsGroup bindingsGroup, T t2) {
    }

    public final int hashCode() {
        return this.moduleClass.hashCode();
    }

    public T newModule() {
        throw new UnsupportedOperationException("No no-args constructor on ".concat(getClass().getName()));
    }
}
