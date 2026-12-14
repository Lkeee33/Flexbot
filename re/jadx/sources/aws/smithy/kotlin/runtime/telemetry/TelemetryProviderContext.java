package aws.smithy.kotlin.runtime.telemetry;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelemetryProviderContext.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TelemetryProviderContext extends AbstractCoroutineContextElement {
    public static final Key Key = new Key(0);
    public final TelemetryProvider provider;

    /* JADX INFO: compiled from: TelemetryProviderContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/TelemetryProviderContext$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Laws/smithy/kotlin/runtime/telemetry/TelemetryProviderContext;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<TelemetryProviderContext> {
        private Key() {
        }

        public /* synthetic */ Key(int i2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TelemetryProviderContext(TelemetryProvider provider) {
        super(Key);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    public static TelemetryProviderContext copy$default(TelemetryProviderContext telemetryProviderContext, TelemetryProvider provider, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            provider = telemetryProviderContext.provider;
        }
        telemetryProviderContext.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new TelemetryProviderContext(provider);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TelemetryProviderContext) && Intrinsics.areEqual(this.provider, ((TelemetryProviderContext) obj).provider);
    }

    public final int hashCode() {
        return this.provider.hashCode();
    }

    public final String toString() {
        return "TelemetryContext(" + this.provider + ')';
    }
}
