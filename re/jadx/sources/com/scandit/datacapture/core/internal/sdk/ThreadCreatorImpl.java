package com.scandit.datacapture.core.internal.sdk;

import com.scandit.internal.sdk.bar.Callable;
import com.scandit.internal.sdk.bar.HandlerThread;
import com.scandit.internal.sdk.bar.HandlerThreadCreator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ThreadCreatorImpl extends HandlerThreadCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6953a;

    public ThreadCreatorImpl(int i2) {
        this.f6953a = i2;
    }

    @Override // com.scandit.internal.sdk.bar.HandlerThreadCreator
    public final HandlerThread create(String name, Callable function) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(function, "function");
        return new e(name, function, this.f6953a);
    }
}
