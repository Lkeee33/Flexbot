package aws.smithy.kotlin.runtime.telemetry;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: GlobalTelemetryProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/GlobalTelemetryProvider;", "", "<init>", "()V", "telemetry-defaults"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlobalTelemetryProvider {
    public static final GlobalTelemetryProvider INSTANCE = new GlobalTelemetryProvider();
    private static final /* synthetic */ AtomicReferenceFieldUpdater _instance$FU;
    private static final /* synthetic */ _instanceRefVolatile globalTelemetryProvider$_instanceRefVolatile;

    public final /* synthetic */ class _instanceRefVolatile {
        public volatile Object _instance;
    }

    static {
        DefaultTelemetryProvider defaultTelemetryProvider = DefaultTelemetryProvider.INSTANCE;
        _instanceRefVolatile _instancerefvolatile = new _instanceRefVolatile();
        _instancerefvolatile._instance = defaultTelemetryProvider;
        globalTelemetryProvider$_instanceRefVolatile = _instancerefvolatile;
        _instance$FU = AtomicReferenceFieldUpdater.newUpdater(_instanceRefVolatile.class, Object.class, "_instance");
    }

    private GlobalTelemetryProvider() {
    }

    public static TelemetryProvider getInstance() {
        return (TelemetryProvider) globalTelemetryProvider$_instanceRefVolatile._instance;
    }
}
