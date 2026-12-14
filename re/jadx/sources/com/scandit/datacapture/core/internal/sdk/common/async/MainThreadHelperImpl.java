package com.scandit.datacapture.core.internal.sdk.common.async;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.RenderSynchronizer$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/common/async/MainThreadHelperImpl;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class MainThreadHelperImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f6992a = new Handler(Looper.getMainLooper());

    private static final void a(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final void runOnMainThread(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            this.f6992a.post(new RenderSynchronizer$$ExternalSyntheticLambda0(block));
        }
    }
}
