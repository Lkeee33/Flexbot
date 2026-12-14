package aws.smithy.kotlin.runtime.telemetry.context;

import kotlin.Metadata;

/* JADX INFO: compiled from: AbstractContextManager.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/context/AbstractContextManager;", "Laws/smithy/kotlin/runtime/telemetry/context/ContextManager;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractContextManager implements ContextManager {
    @Override // aws.smithy.kotlin.runtime.telemetry.context.ContextManager
    public final Context current() {
        Context.Companion.getClass();
        return Context.Companion.getNone();
    }
}
