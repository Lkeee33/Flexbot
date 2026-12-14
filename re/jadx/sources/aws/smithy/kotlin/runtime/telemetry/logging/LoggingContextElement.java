package aws.smithy.kotlin.runtime.telemetry.logging;

import a.F$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutineContextLogExt.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LoggingContextElement extends AbstractCoroutineContextElement {
    public static final Key Key = new Key(0);
    public final Map<String, Object> kvPairs;

    /* JADX INFO: compiled from: CoroutineContextLogExt.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/logging/LoggingContextElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Laws/smithy/kotlin/runtime/telemetry/logging/LoggingContextElement;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<LoggingContextElement> {
        private Key() {
        }

        public /* synthetic */ Key(int i2) {
            this();
        }
    }

    public LoggingContextElement() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingContextElement(Map<String, ? extends Object> kvPairs) {
        super(Key);
        Intrinsics.checkNotNullParameter(kvPairs, "kvPairs");
        this.kvPairs = kvPairs;
    }

    public static LoggingContextElement copy$default(LoggingContextElement loggingContextElement, Map kvPairs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            kvPairs = loggingContextElement.kvPairs;
        }
        loggingContextElement.getClass();
        Intrinsics.checkNotNullParameter(kvPairs, "kvPairs");
        return new LoggingContextElement(kvPairs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LoggingContextElement) && Intrinsics.areEqual(this.kvPairs, ((LoggingContextElement) obj).kvPairs);
    }

    public final int hashCode() {
        return this.kvPairs.hashCode();
    }

    public final String toString() {
        return F$$ExternalSyntheticOutline0.m(new StringBuilder("LoggingContextElement("), (Map) this.kvPairs, ')');
    }
}
