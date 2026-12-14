package aws.smithy.kotlin.runtime.http.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DefaultHttpEngine.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DefaultHttpEngineKt {
    public static final CloseableHttpClientEngine DefaultHttpEngine(Function1<? super HttpClientEngineConfig.Builder, Unit> function1) {
        return DefaultHttpEngineJVMKt.newDefaultHttpEngine(function1);
    }

    public static /* synthetic */ CloseableHttpClientEngine DefaultHttpEngine$default(Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = null;
        }
        return DefaultHttpEngine(function1);
    }
}
