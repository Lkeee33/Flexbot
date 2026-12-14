package aws.smithy.kotlin.runtime.http.operation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Timeouts.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final /* synthetic */ class TimeoutsKt$scopedTimeout$exceptionType$2 extends FunctionReferenceImpl implements Function2<String, Throwable, CallTimeoutException> {
    public static final TimeoutsKt$scopedTimeout$exceptionType$2 INSTANCE = new TimeoutsKt$scopedTimeout$exceptionType$2();

    public TimeoutsKt$scopedTimeout$exceptionType$2() {
        super(2, CallTimeoutException.class, "<init>", "<init>(Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final CallTimeoutException invoke(String str, Throwable th) {
        String message = str;
        Throwable cause = th;
        Intrinsics.checkNotNullParameter(message, "p0");
        Intrinsics.checkNotNullParameter(cause, "p1");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
        return new CallTimeoutException(message, cause, false);
    }
}
