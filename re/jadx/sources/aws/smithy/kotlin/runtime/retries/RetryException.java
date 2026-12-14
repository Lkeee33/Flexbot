package aws.smithy.kotlin.runtime.retries;

import aws.smithy.kotlin.runtime.ClientException;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
public abstract class RetryException extends ClientException {
    public final int attempts;
    public final Throwable lastException;
    public final Object lastResponse;

    public RetryException(String str, Throwable th, int i2, Object obj, Throwable th2) {
        super(str, th);
        this.attempts = i2;
        this.lastResponse = obj;
        this.lastException = th2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        sb.append("(message=");
        sb.append(getMessage());
        sb.append(",attempts=");
        sb.append(this.attempts);
        Throwable th = this.lastException;
        if (th != null) {
            sb.append(",lastException=");
            sb.append(th);
        } else {
            Object obj = this.lastResponse;
            if (obj != null) {
                sb.append(",lastResponse=");
                sb.append(obj);
            }
        }
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
