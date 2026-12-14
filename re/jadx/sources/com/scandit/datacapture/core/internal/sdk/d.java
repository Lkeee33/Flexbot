package com.scandit.datacapture.core.internal.sdk;

import android.os.HandlerThread;
import com.scandit.internal.sdk.bar.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable f7013a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name, Callable function, int i2) {
        super(name, i2);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(function, "function");
        this.f7013a = function;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        this.f7013a.run();
    }
}
