package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Deprecated;

/* JADX INFO: compiled from: Future.kt */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class JobKt__FutureKt {
    @Deprecated
    public static final void cancelFutureOnCancellation(CancellableContinuation<?> cancellableContinuation, Future<?> future) {
        CancellableContinuationKt.invokeOnCancellation(cancellableContinuation, new PublicCancelFutureOnCancel(future));
    }
}
