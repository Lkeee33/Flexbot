package kotlinx.coroutines;

import kotlin.Deprecated;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public interface ChildHandle extends DisposableHandle {
    boolean childCancelled(Throwable th);

    Job getParent();
}
