package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.collections.ValuesMap;
import com.facebook.common.util.UriUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: DeferredHeaders.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface DeferredHeaders extends ValuesMap<Deferred<? extends String>> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: DeferredHeaders.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/http/DeferredHeaders$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/http/DeferredHeaders;", "Empty", "Laws/smithy/kotlin/runtime/http/DeferredHeaders;", "getEmpty", "()Laws/smithy/kotlin/runtime/http/DeferredHeaders;", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final DeferredHeaders Empty = EmptyDeferredHeaders.INSTANCE;

        private Companion() {
        }

        public static DeferredHeaders getEmpty() {
            return Empty;
        }
    }

    static boolean access$contains$jd(DeferredHeaders deferredHeaders, String name, Deferred deferred) {
        deferredHeaders.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        List<Deferred<? extends String>> all = deferredHeaders.getAll(name);
        if (all != null) {
            return all.contains(deferred);
        }
        return false;
    }

    static /* synthetic */ Deferred access$get$jd(DeferredHeaders deferredHeaders, String str) {
        return (Deferred) super.get(str);
    }
}
