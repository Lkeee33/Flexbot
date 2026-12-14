package com.scandit.datacapture.core.internal.module.source.api2;

import com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData;
import com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameDataPool;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3133s extends NativeCameraFrameDataPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f6609a;

    public C3133s(C3134u parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f6609a = new WeakReference(parent);
    }

    @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameDataPool
    public final void returnToPool(NativeCameraFrameData cameraFrameData) {
        Intrinsics.checkNotNullParameter(cameraFrameData, "frameData");
        C3134u c3134u = (C3134u) this.f6609a.get();
        if (c3134u != null) {
            com.scandit.datacapture.core.internal.module.source.K k2 = c3134u.f6618a;
            k2.getClass();
            Stack stack = k2.f6419b;
            Intrinsics.checkNotNullParameter(cameraFrameData, "cameraFrameData");
            if (stack.size() < k2.f6418a) {
                stack.push(cameraFrameData);
            }
        }
    }
}
