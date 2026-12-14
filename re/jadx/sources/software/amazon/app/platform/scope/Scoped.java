package software.amazon.app.platform.scope;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scoped.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface Scoped {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Scoped.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lsoftware/amazon/app/platform/scope/Scoped$Companion;", "", "<init>", "()V", "NO_OP", "Lsoftware/amazon/app/platform/scope/Scoped;", "getNO_OP", "()Lsoftware/amazon/app/platform/scope/Scoped;", "scope-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Scoped NO_OP = new Scoped() { // from class: software.amazon.app.platform.scope.Scoped$Companion$NO_OP$1
        };

        private Companion() {
        }

        public static Scoped getNO_OP() {
            return NO_OP;
        }
    }

    default void onEnterScope(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    default void onExitScope() {
    }
}
