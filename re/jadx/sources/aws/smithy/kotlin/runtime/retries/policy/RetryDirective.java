package aws.smithy.kotlin.runtime.retries.policy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetryDirective.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Laws/smithy/kotlin/runtime/retries/policy/RetryDirective;", "", "<init>", "()V", "TerminateAndSucceed", "TerminateAndFail", "RetryError", "Laws/smithy/kotlin/runtime/retries/policy/RetryDirective$RetryError;", "Laws/smithy/kotlin/runtime/retries/policy/RetryDirective$TerminateAndFail;", "Laws/smithy/kotlin/runtime/retries/policy/RetryDirective$TerminateAndSucceed;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RetryDirective {

    /* JADX INFO: compiled from: RetryDirective.kt */
    public static final class RetryError extends RetryDirective {
        public final RetryErrorType reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RetryError(RetryErrorType reason) {
            super(0);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static RetryError copy$default(RetryError retryError, RetryErrorType reason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reason = retryError.reason;
            }
            retryError.getClass();
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new RetryError(reason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RetryError) && this.reason == ((RetryError) obj).reason;
        }

        public final int hashCode() {
            return this.reason.hashCode();
        }

        public final String toString() {
            return "RetryError(reason=" + this.reason + ')';
        }
    }

    /* JADX INFO: compiled from: RetryDirective.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/retries/policy/RetryDirective$TerminateAndFail;", "Laws/smithy/kotlin/runtime/retries/policy/RetryDirective;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TerminateAndFail extends RetryDirective {
        public static final TerminateAndFail INSTANCE = new TerminateAndFail();

        private TerminateAndFail() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: RetryDirective.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/retries/policy/RetryDirective$TerminateAndSucceed;", "Laws/smithy/kotlin/runtime/retries/policy/RetryDirective;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TerminateAndSucceed extends RetryDirective {
        public static final TerminateAndSucceed INSTANCE = new TerminateAndSucceed();

        private TerminateAndSucceed() {
            super(0);
        }
    }

    private RetryDirective() {
    }

    public /* synthetic */ RetryDirective(int i2) {
        this();
    }
}
