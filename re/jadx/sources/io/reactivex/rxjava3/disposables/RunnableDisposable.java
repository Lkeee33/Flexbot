package io.reactivex.rxjava3.disposables;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: classes26.dex */
final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // io.reactivex.rxjava3.disposables.ReferenceDisposable
    public void onDisposed(@NonNull Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
