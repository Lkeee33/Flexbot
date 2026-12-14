package dagger.internal;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import dagger.MembersInjector;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Binding<T> implements javax.inject.Provider<T>, MembersInjector<T> {
    private static final int CYCLE_FREE = 8;
    private static final int DEPENDED_ON = 16;
    protected static final boolean IS_SINGLETON = true;
    private static final int LIBRARY = 32;
    private static final int LINKED = 2;
    protected static final boolean NOT_SINGLETON = false;
    private static final int SINGLETON = 1;
    public static final Binding<Object> UNRESOLVED;
    private static final int VISITING = 4;
    private int bits;
    public final String membersKey;
    public final String provideKey;
    public final Object requiredBy;

    public static class InvalidBindingException extends RuntimeException {
        public final String type;

        public InvalidBindingException(String str, String str2) {
            super(str2);
            this.type = str;
        }

        public InvalidBindingException(String str, String str2, Throwable th) {
            super(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Binding for ", str, " was invalid: ", str2), th);
            this.type = str;
        }
    }

    static {
        String str = null;
        UNRESOLVED = new Binding<Object>(str, str, false, str) { // from class: dagger.internal.Binding.1
            @Override // dagger.internal.Binding, javax.inject.Provider
            public Object get() {
                throw new AssertionError("Unresolved binding should never be called to inject.");
            }

            @Override // dagger.internal.Binding, dagger.MembersInjector
            public void injectMembers(Object obj) {
                throw new AssertionError("Unresolved binding should never be called to inject.");
            }
        };
    }

    public Binding(String str, String str2, boolean z2, Object obj) {
        if (z2 && str == null) {
            throw new InvalidBindingException(Keys.getClassName(str2), "is exclusively members injected and therefore cannot be scoped");
        }
        this.provideKey = str;
        this.membersKey = str2;
        this.requiredBy = obj;
        this.bits = z2 ? 1 : 0;
    }

    public void attach(Linker linker) {
    }

    public boolean dependedOn() {
        return (this.bits & 16) != 0;
    }

    @Override // javax.inject.Provider
    public T get() {
        throw new UnsupportedOperationException("No injectable constructor on ".concat(getClass().getName()));
    }

    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
    }

    public void injectMembers(T t2) {
    }

    public boolean isCycleFree() {
        return (this.bits & 8) != 0;
    }

    public boolean isLinked() {
        return (this.bits & 2) != 0;
    }

    public boolean isSingleton() {
        return (this.bits & 1) != 0;
    }

    public boolean isVisiting() {
        return (this.bits & 4) != 0;
    }

    public boolean library() {
        return (this.bits & 32) != 0;
    }

    public void setCycleFree(boolean z2) {
        this.bits = z2 ? this.bits | 8 : this.bits & (-9);
    }

    public void setDependedOn(boolean z2) {
        this.bits = z2 ? this.bits | 16 : this.bits & (-17);
    }

    public void setLibrary(boolean z2) {
        this.bits = z2 ? this.bits | 32 : this.bits & (-33);
    }

    public void setLinked() {
        this.bits |= 2;
    }

    public void setVisiting(boolean z2) {
        this.bits = z2 ? this.bits | 4 : this.bits & (-5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[provideKey=\"");
        sb.append(this.provideKey);
        sb.append("\", memberskey=\"");
        return G$$ExternalSyntheticOutline0.m(sb, this.membersKey, "\"]");
    }
}
