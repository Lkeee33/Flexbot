package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes20.dex */
public class StandaloneCoroutine extends AbstractCoroutine<Unit> {
    @Override // kotlinx.coroutines.JobSupport
    public final boolean handleJobException(Throwable th) {
        CoroutineExceptionHandlerKt.handleCoroutineException(this.context, th);
        return true;
    }
}
