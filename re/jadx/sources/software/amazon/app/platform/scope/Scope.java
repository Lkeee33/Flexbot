package software.amazon.app.platform.scope;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface Scope {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Scope.kt */
    public static final class Builder {
        public final Scope parent;
        public final LinkedHashSet scopedInstances;
        public final LinkedHashMap services;

        public Builder(String name, ScopeImpl scopeImpl) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.parent = scopeImpl;
            this.services = new LinkedHashMap();
            this.scopedInstances = new LinkedHashSet();
        }
    }

    /* JADX INFO: compiled from: Scope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsoftware/amazon/app/platform/scope/Scope$Companion;", "", "<init>", "()V", "scope-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static Scope buildRootScope$default(Companion companion, String name, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = "root";
            }
            if ((i2 & 2) != 0) {
                function1 = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Builder builder = new Builder(name, null);
            if (function1 != null) {
                function1.invoke(builder);
            }
            ScopeImpl scopeImpl = new ScopeImpl(name, null, builder.services);
            ScopeKt.register(scopeImpl, builder.scopedInstances);
            return scopeImpl;
        }
    }

    static /* synthetic */ Scope buildChild$default(Scope scope, String str, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildChild");
        }
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        return scope.buildChild(str, function1);
    }

    ScopeImpl buildChild(String str, Function1 function1);

    Set<Scope> children();

    void destroy();

    String getName();

    Scope getParent();

    <T> T getService(String str);

    void register(Scoped scoped);
}
