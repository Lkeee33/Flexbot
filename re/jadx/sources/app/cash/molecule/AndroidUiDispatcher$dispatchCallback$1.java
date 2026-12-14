package app.cash.molecule;

import android.view.Choreographer;
import kotlin.Unit;

/* JADX INFO: compiled from: AndroidUiDispatcher.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidUiDispatcher$dispatchCallback$1 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ AndroidUiDispatcher this$0;

    public AndroidUiDispatcher$dispatchCallback$1(AndroidUiDispatcher androidUiDispatcher) {
        this.this$0 = androidUiDispatcher;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        AndroidUiDispatcher androidUiDispatcher = this.this$0;
        androidUiDispatcher.handler.removeCallbacks(this);
        AndroidUiDispatcher.access$performTrampolineDispatch(androidUiDispatcher);
        AndroidUiDispatcher.access$performFrameDispatch(androidUiDispatcher, j2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidUiDispatcher.access$performTrampolineDispatch(this.this$0);
        Object obj = this.this$0.lock;
        AndroidUiDispatcher androidUiDispatcher = this.this$0;
        synchronized (obj) {
            try {
                if (androidUiDispatcher.toRunOnFrame.isEmpty()) {
                    androidUiDispatcher.choreographer.removeFrameCallback(this);
                    androidUiDispatcher.scheduledFrameDispatch = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
