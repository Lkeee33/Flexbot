package com.scandit.datacapture.core.internal.module.gl;

import android.graphics.SurfaceTexture;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class h implements SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f6280a;

    public h(l parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f6280a = parent;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        l lVar = this.f6280a;
        l.a(lVar, surfaceTexture);
        Function0 function0 = lVar.f6309u;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
