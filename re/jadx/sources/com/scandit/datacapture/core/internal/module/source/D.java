package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.source.CameraPosition;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes19.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6406a = new LinkedHashMap();

    public static B a(CameraPosition cameraPosition) {
        int i2 = C.f6405a[cameraPosition.ordinal()];
        if (i2 == 1) {
            return C3157z.f6755a;
        }
        if (i2 == 2) {
            return A.f6404a;
        }
        throw new IllegalStateException(("Unsupported camera position " + cameraPosition).toString());
    }
}
