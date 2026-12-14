package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public interface ParentJob extends Job {
    CancellationException getChildJobCancellationCause();
}
