package aws.smithy.kotlin.runtime.http.engine;

import aws.smithy.kotlin.runtime.net.HostResolver;
import aws.smithy.kotlin.runtime.telemetry.TelemetryProvider;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: HttpClientEngineConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpClientEngineConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HttpClientEngineConfig.kt */
    public interface Builder {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: HttpClientEngineConfig.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineConfig$Builder$Companion;", "", "<init>", "()V", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }
        }

        TelemetryProvider getTelemetryProvider();

        /* JADX INFO: renamed from: setConnectTimeout-LRDsOJo, reason: not valid java name */
        void mo10470setConnectTimeoutLRDsOJo(long j2);

        /* JADX INFO: renamed from: setConnectionAcquireTimeout-LRDsOJo, reason: not valid java name */
        void mo10471setConnectionAcquireTimeoutLRDsOJo(long j2);

        /* JADX INFO: renamed from: setConnectionIdleTimeout-LRDsOJo, reason: not valid java name */
        void mo10472setConnectionIdleTimeoutLRDsOJo(long j2);

        void setHostResolver(HostResolver hostResolver);

        /* JADX INFO: renamed from: setMaxConcurrency-WZ4Q5Ns, reason: not valid java name */
        void mo10473setMaxConcurrencyWZ4Q5Ns(int i2);

        void setProxySelector(ProxySelector proxySelector);

        /* JADX INFO: renamed from: setSocketReadTimeout-LRDsOJo, reason: not valid java name */
        void mo10474setSocketReadTimeoutLRDsOJo(long j2);

        /* JADX INFO: renamed from: setSocketWriteTimeout-LRDsOJo, reason: not valid java name */
        void mo10475setSocketWriteTimeoutLRDsOJo(long j2);

        void setTelemetryProvider(TelemetryProvider telemetryProvider);

        void setTlsContext(TlsContext tlsContext);
    }

    /* JADX INFO: compiled from: HttpClientEngineConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineConfig$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineConfig;", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineConfig;", "getDefault", "()Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineConfig;", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final HttpClientEngineConfig Default;

        static {
            Builder.Companion.getClass();
            Default = new HttpClientEngineConfigImpl(new HttpClientEngineConfigImpl.BuilderImpl());
        }

        private Companion() {
        }
    }

    Function1<Builder, Unit> toBuilderApplicator();
}
