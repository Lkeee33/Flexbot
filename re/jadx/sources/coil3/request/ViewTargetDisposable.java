package coil3.request;

import android.view.View;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: ViewTargetDisposable.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ViewTargetDisposable implements Disposable {
    public volatile Deferred<? extends ImageResult> job;
    public final View view;

    public ViewTargetDisposable(View view, Deferred<? extends ImageResult> deferred) {
        this.view = view;
        this.job = deferred;
    }

    @Override // coil3.request.Disposable
    public final void dispose() {
        boolean z2;
        ViewTargetRequestManager requestManager = ViewTargetRequestManagerKt.getRequestManager(this.view);
        synchronized (requestManager) {
            z2 = this != requestManager.currentDisposable;
        }
        if (z2) {
            return;
        }
        ViewTargetRequestManagerKt.getRequestManager(this.view).dispose();
    }
}
