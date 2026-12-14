package aws.smithy.kotlin.runtime.http.operation;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: Timeouts.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface TimeoutScope {

    /* JADX INFO: compiled from: Timeouts.kt */
    public static final class Attempt implements TimeoutScope {
        public final int attempt;
        public final String description;

        public Attempt(int i2) {
            this.attempt = i2;
            this.description = j$a$$ExternalSyntheticOutline1.m(i2, "Attempt #");
        }

        public static Attempt copy$default(Attempt attempt, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = attempt.attempt;
            }
            attempt.getClass();
            return new Attempt(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Attempt) && this.attempt == ((Attempt) obj).attempt;
        }

        @Override // aws.smithy.kotlin.runtime.http.operation.TimeoutScope
        public final String getDescription() {
            return this.description;
        }

        public final int hashCode() {
            return Integer.hashCode(this.attempt);
        }

        public final String toString() {
            return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("Attempt(attempt="), this.attempt, ')');
        }
    }

    /* JADX INFO: compiled from: Timeouts.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/http/operation/TimeoutScope$Call;", "Laws/smithy/kotlin/runtime/http/operation/TimeoutScope;", "<init>", "()V", "", MetricsConstants.DESCRIPTION, "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Call implements TimeoutScope {
        public static final Call INSTANCE = new Call();
        private static final String description = "Call";

        private Call() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Call);
        }

        @Override // aws.smithy.kotlin.runtime.http.operation.TimeoutScope
        public final String getDescription() {
            return description;
        }

        public final int hashCode() {
            return 1468093288;
        }

        public final String toString() {
            return "Call";
        }
    }

    String getDescription();
}
