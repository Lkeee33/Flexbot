package com.scandit.datacapture.core.logger;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class UpdateTexImageCrashEvent extends Event {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f7340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GlRenderThreadState f7342d;

    public UpdateTexImageCrashEvent(Throwable throwable, long j2, GlRenderThreadState threadState) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(threadState, "threadState");
        this.f7340b = throwable;
        this.f7341c = j2;
        this.f7342d = threadState;
    }
}
