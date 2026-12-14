package com.scandit.datacapture.core.common;

import com.scandit.datacapture.core.internal.sdk.common.NativeContextStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ContextStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5858b;

    public ContextStatus(NativeContextStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String message = status.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        this.f5857a = message;
        this.f5858b = status.getCode();
    }
}
