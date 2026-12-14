package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CompletionStateKt {
    public static final <T> Object recoverResult(Object obj, Continuation<? super T> continuation) {
        if (!(obj instanceof CompletedExceptionally)) {
            return Result.m21538constructorimpl(obj);
        }
        Result.Companion companion = Result.Companion;
        return Result.m21538constructorimpl(ResultKt.createFailure(((CompletedExceptionally) obj).cause));
    }

    public static final <T> Object toState(Object obj) {
        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(obj);
        return thM21541exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM21541exceptionOrNullimpl, false);
    }

    public static final <T> Object toState(Object obj, CancellableContinuation<?> cancellableContinuation) {
        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(obj);
        return thM21541exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM21541exceptionOrNullimpl, false);
    }
}
