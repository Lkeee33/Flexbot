package com.bugsnag.android.internal.dag;

import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Provider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/internal/dag/RunnableProvider;", "E", "Lcom/bugsnag/android/internal/dag/Provider;", "Ljava/lang/Runnable;", "<init>", "()V", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class RunnableProvider<E> implements Provider<E>, Runnable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final int TASK_STATE_COMPLETE = 2;
    private static final int TASK_STATE_FAILED = 999;
    private static final int TASK_STATE_PENDING = 0;
    private static final int TASK_STATE_RUNNING = 1;
    private static Thread _mainThread;
    public final AtomicInteger state = new AtomicInteger(0);
    public volatile Object value;

    /* JADX INFO: compiled from: Provider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0081\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048@@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/internal/dag/RunnableProvider$Companion;", "", "<init>", "()V", "Ljava/lang/Thread;", "_mainThread", "Ljava/lang/Thread;", "get_mainThread$bugsnag_android_core_release", "()Ljava/lang/Thread;", "set_mainThread$bugsnag_android_core_release", "(Ljava/lang/Thread;)V", "get_mainThread$bugsnag_android_core_release$annotations", "", "TASK_STATE_COMPLETE", "I", "TASK_STATE_FAILED", "TASK_STATE_PENDING", "TASK_STATE_RUNNING", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @VisibleForTesting
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void get_mainThread$bugsnag_android_core_release$annotations() {
        }
    }

    public static boolean isMainThread() {
        Thread threadCurrentThread = Thread.currentThread();
        INSTANCE.getClass();
        if (_mainThread == null) {
            _mainThread = Looper.getMainLooper().getThread();
        }
        Thread thread = _mainThread;
        Intrinsics.checkNotNull(thread);
        return threadCurrentThread == thread;
    }

    public final void awaitResult() {
        synchronized (this) {
            while (!isComplete()) {
                try {
                    Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                    wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public final E get() {
        while (true) {
            int i2 = this.state.get();
            if (i2 != 0) {
                if (i2 == 1) {
                    awaitResult();
                } else {
                    if (i2 == 2) {
                        return (E) this.value;
                    }
                    if (i2 == 999) {
                        Object obj = this.value;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Throwable");
                        throw ((Throwable) obj);
                    }
                }
            } else if (isMainThread()) {
                awaitResult();
            } else {
                run();
            }
        }
    }

    @Override // com.bugsnag.android.internal.dag.Provider
    public final E getOrNull() {
        while (true) {
            int i2 = this.state.get();
            if (i2 != 0) {
                if (i2 == 1) {
                    awaitResult();
                } else {
                    if (i2 == 2) {
                        return (E) this.value;
                    }
                    if (i2 == 999) {
                        return null;
                    }
                }
            } else if (isMainThread()) {
                awaitResult();
            } else {
                run();
            }
        }
    }

    public abstract E invoke();

    @Override // com.bugsnag.android.internal.dag.Provider
    public final boolean isComplete() {
        int i2 = this.state.get();
        return (i2 == 0 || i2 == 1) ? false : true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.state.compareAndSet(0, 1)) {
            try {
                this.value = invoke();
                this.state.set(2);
                synchronized (this) {
                    Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                try {
                    this.value = th;
                    this.state.set(999);
                } finally {
                    synchronized (this) {
                        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }
    }
}
