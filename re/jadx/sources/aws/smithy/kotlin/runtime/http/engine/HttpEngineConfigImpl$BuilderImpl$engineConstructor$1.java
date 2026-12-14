package aws.smithy.kotlin.runtime.http.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: HttpEngineConfigImpl.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class HttpEngineConfigImpl$BuilderImpl$engineConstructor$1 extends FunctionReferenceImpl implements Function1<Function1<? super HttpClientEngineConfig.Builder, ? extends Unit>, CloseableHttpClientEngine> {
    public static final HttpEngineConfigImpl$BuilderImpl$engineConstructor$1 INSTANCE = new HttpEngineConfigImpl$BuilderImpl$engineConstructor$1();

    public HttpEngineConfigImpl$BuilderImpl$engineConstructor$1() {
        super(1, DefaultHttpEngineKt.class, "DefaultHttpEngine", "DefaultHttpEngine(Lkotlin/jvm/functions/Function1;)Laws/smithy/kotlin/runtime/http/engine/CloseableHttpClientEngine;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CloseableHttpClientEngine invoke(Function1<? super HttpClientEngineConfig.Builder, ? extends Unit> function1) {
        return DefaultHttpEngineKt.DefaultHttpEngine(function1);
    }
}
