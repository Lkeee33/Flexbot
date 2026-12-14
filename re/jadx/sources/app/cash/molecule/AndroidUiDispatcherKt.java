package app.cash.molecule;

import android.os.Looper;

/* JADX INFO: compiled from: AndroidUiDispatcher.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidUiDispatcherKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
