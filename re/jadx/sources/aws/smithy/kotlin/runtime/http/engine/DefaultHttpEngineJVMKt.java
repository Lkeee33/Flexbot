package aws.smithy.kotlin.runtime.http.engine;

import aws.smithy.kotlin.runtime.http.engine.okhttp.OkHttpEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DefaultHttpEngineJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DefaultHttpEngineJVMKt {
    public static final CloseableHttpClientEngine newDefaultHttpEngine(Function1<? super HttpClientEngineConfig.Builder, Unit> function1) {
        if (function1 == null) {
            return new OkHttpEngine();
        }
        OkHttpEngine.INSTANCE.getClass();
        return OkHttpEngine.Companion.invoke(function1);
    }
}
