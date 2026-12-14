package com.scandit.datacapture.core.internal.module.source.api2;

import android.os.Handler;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class A implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f6452a;

    public A(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f6452a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (runnable != null) {
            this.f6452a.post(runnable);
        }
    }
}
