package aws.smithy.kotlin.runtime.telemetry.context;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: compiled from: TelemetryContextElementJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TelemetryContextElement extends AbstractCoroutineContextElement implements ThreadContextElement<Scope> {
    public static final Key Key = new Key(0);
    public final Context context;

    /* JADX INFO: compiled from: TelemetryContextElementJVM.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/context/TelemetryContextElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Laws/smithy/kotlin/runtime/telemetry/context/TelemetryContextElement;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<TelemetryContextElement> {
        private Key() {
        }

        public /* synthetic */ Key(int i2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TelemetryContextElement(Context context) {
        super(Key);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final void restoreThreadContext(CoroutineContext context, Scope scope) throws IOException {
        Scope oldState = scope;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        oldState.close();
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final Scope updateThreadContext(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.context.makeCurrent();
    }
}
