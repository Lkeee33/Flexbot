package aws.smithy.kotlin.runtime.retries.policy;

import java.lang.Throwable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: StandardRetryPolicy.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EvaluationStrategy<T extends Throwable> {
    public static final Companion Companion = new Companion(0);
    public final KClass<T> clazz;
    public final FunctionReferenceImpl evaluator;

    /* JADX INFO: compiled from: StandardRetryPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/retries/policy/EvaluationStrategy$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EvaluationStrategy(KClass<T> clazz, Function1<? super T, ? extends RetryDirective> evaluator) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        this.clazz = clazz;
        this.evaluator = (FunctionReferenceImpl) evaluator;
    }
}
