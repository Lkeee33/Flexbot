package kotlinx.coroutines.rx3;

import io.reactivex.rxjava3.functions.Cancellable;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: RxCancellable.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RxCancellable implements Cancellable {
    public final Job job;

    public RxCancellable(Job job) {
        this.job = job;
    }

    @Override // io.reactivex.rxjava3.functions.Cancellable
    public final void cancel() {
        Job.DefaultImpls.cancel$default(this.job, (CancellationException) null, 1, (Object) null);
    }
}
