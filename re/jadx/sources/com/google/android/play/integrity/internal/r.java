package com.google.android.play.integrity.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TaskCompletionSource f3306a;

    public r() {
        this.f3306a = null;
    }

    public r(@Nullable TaskCompletionSource taskCompletionSource) {
        this.f3306a = taskCompletionSource;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f3306a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e2) {
            a(e2);
        }
    }
}
