package com.bugsnag.android.performance.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Loopers.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bugsnag/android/performance/internal/Loopers;", "", "<init>", "()V", "Landroid/os/Looper;", "main", "Landroid/os/Looper;", "getMain", "()Landroid/os/Looper;", "getMain$annotations", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class Loopers {
    public static final Loopers INSTANCE = new Loopers();
    private static final Looper main;
    private static final Handler mainHandler;

    static {
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
        main = mainLooper;
        mainHandler = new Handler(mainLooper);
    }

    private Loopers() {
    }

    public static final Looper getMain() {
        return main;
    }

    @JvmStatic
    public static /* synthetic */ void getMain$annotations() {
    }

    public static Handler getMainHandler() {
        return mainHandler;
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == main;
    }

    public static Handler newMainHandler(Handler.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new Handler(main, callback);
    }
}
