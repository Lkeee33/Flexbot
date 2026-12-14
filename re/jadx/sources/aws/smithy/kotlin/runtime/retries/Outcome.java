package aws.smithy.kotlin.runtime.retries;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Outcome.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/retries/Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Response", "Exception", "Laws/smithy/kotlin/runtime/retries/Outcome$Exception;", "Laws/smithy/kotlin/runtime/retries/Outcome$Response;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Outcome<T> {

    /* JADX INFO: compiled from: Outcome.kt */
    public static final class Exception extends Outcome {
        public final int attempts;
        public final Throwable exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Exception(int i2, Throwable exception) {
            super(0);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.attempts = i2;
            this.exception = exception;
        }

        public static Exception copy$default(Exception exception, int i2, Throwable exception2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = exception.attempts;
            }
            if ((i3 & 2) != 0) {
                exception2 = exception.exception;
            }
            exception.getClass();
            Intrinsics.checkNotNullParameter(exception2, "exception");
            return new Exception(i2, exception2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Exception)) {
                return false;
            }
            Exception exception = (Exception) obj;
            return this.attempts == exception.attempts && Intrinsics.areEqual(this.exception, exception.exception);
        }

        public final int hashCode() {
            return this.exception.hashCode() + (Integer.hashCode(this.attempts) * 31);
        }

        public final String toString() {
            return "Exception(attempts=" + this.attempts + ", exception=" + this.exception + ')';
        }
    }

    /* JADX INFO: compiled from: Outcome.kt */
    public static final class Response<T> extends Outcome<T> {
        public final int attempts;
        public final T response;

        public Response(int i2, T t2) {
            super(0);
            this.attempts = i2;
            this.response = t2;
        }

        public static Response copy$default(Response response, int i2, Object obj, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                i2 = response.attempts;
            }
            if ((i3 & 2) != 0) {
                obj = response.response;
            }
            response.getClass();
            return new Response(i2, obj);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Response)) {
                return false;
            }
            Response response = (Response) obj;
            return this.attempts == response.attempts && Intrinsics.areEqual(this.response, response.response);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.attempts) * 31;
            T t2 = this.response;
            return iHashCode + (t2 == null ? 0 : t2.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Response(attempts=");
            sb.append(this.attempts);
            sb.append(", response=");
            return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.response, ')');
        }
    }

    private Outcome() {
    }

    public /* synthetic */ Outcome(int i2) {
        this();
    }
}
