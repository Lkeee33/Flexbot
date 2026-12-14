package com.scandit.datacapture.core.internal.module.source;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class HandlerC3152q extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f6739a;

    public HandlerC3152q(C3153s pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.f6739a = new WeakReference(pool);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C3153s c3153s = (C3153s) this.f6739a.get();
        if (c3153s == null) {
            return;
        }
        Object obj = msg.obj;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        c3153s.a((byte[]) obj);
    }
}
