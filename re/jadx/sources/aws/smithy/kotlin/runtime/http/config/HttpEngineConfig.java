package aws.smithy.kotlin.runtime.http.config;

import a.x$$ExternalSyntheticLambda47;
import androidx.compose.material.SecureTextFieldKt$$ExternalSyntheticLambda1;
import aws.smithy.kotlin.runtime.http.engine.HttpClientEngine;
import aws.smithy.kotlin.runtime.http.engine.HttpClientEngineConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpEngineConfig {

    /* JADX INFO: compiled from: HttpClientConfig.kt */
    public interface Builder {
        static /* synthetic */ void httpClient$default(Builder builder, EngineFactory engineFactory, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: httpClient");
            }
            if ((i2 & 2) != 0) {
                function1 = new SecureTextFieldKt$$ExternalSyntheticLambda1(2);
            }
            builder.httpClient(engineFactory, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void httpClient$default(Builder builder, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: httpClient");
            }
            if ((i2 & 1) != 0) {
                function1 = new x$$ExternalSyntheticLambda47(4);
            }
            builder.httpClient(function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static Unit httpClient$lambda$0(HttpClientEngineConfig.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "<this>");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        static Unit httpClient$lambda$1(HttpClientEngineConfig.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "<this>");
            return Unit.INSTANCE;
        }

        <B extends HttpClientEngineConfig.Builder, E extends HttpClientEngine> void httpClient(EngineFactory<? extends B, E> engineFactory, Function1<? super B, Unit> function1);

        void httpClient(Function1<? super HttpClientEngineConfig.Builder, Unit> function1);

        void setHttpClient(HttpClientEngine httpClientEngine);
    }

    HttpClientEngine getHttpClient();
}
