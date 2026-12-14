package kotlinx.coroutines;

import kotlinx.coroutines.internal.ScopeCoroutine;

/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SupervisorCoroutine<T> extends ScopeCoroutine<T> {
    @Override // kotlinx.coroutines.JobSupport
    public final boolean childCancelled(Throwable th) {
        return false;
    }
}
