package aws.smithy.kotlin.runtime.net;

import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: HostResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HostResolver {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HostResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/net/HostResolver$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/net/HostResolver;", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "Laws/smithy/kotlin/runtime/net/HostResolver;", "getDefault", "()Laws/smithy/kotlin/runtime/net/HostResolver;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final HostResolver Default = DefaultHostResolver.INSTANCE;

        private Companion() {
        }

        public static HostResolver getDefault() {
            return Default;
        }
    }

    static /* synthetic */ void purgeCache$default(HostResolver hostResolver, HostAddress hostAddress, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: purgeCache");
        }
        hostResolver.getClass();
    }

    void reportFailure(HostAddress hostAddress);

    Object resolve(String str, ContinuationImpl continuationImpl);
}
