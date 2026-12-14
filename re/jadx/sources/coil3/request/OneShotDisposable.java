package coil3.request;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Disposable.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OneShotDisposable implements Disposable {
    public final Deferred<ImageResult> job;

    /* JADX WARN: Multi-variable type inference failed */
    public OneShotDisposable(Deferred<? extends ImageResult> deferred) {
        this.job = deferred;
    }

    @Override // coil3.request.Disposable
    public final void dispose() {
        Deferred<ImageResult> deferred = this.job;
        if (deferred.isActive()) {
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
    }
}
