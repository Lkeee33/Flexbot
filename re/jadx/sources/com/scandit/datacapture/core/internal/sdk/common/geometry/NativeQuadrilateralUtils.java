package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeQuadrilateralUtils {

    @DjinniGenerated
    public static final class CppProxy extends NativeQuadrilateralUtils {
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);
    }

    public static native boolean quadContains(Quadrilateral quadrilateral, Point point);

    public static native float quadDistance(Quadrilateral quadrilateral, Point point);

    public static native Point quadGetCenter(Quadrilateral quadrilateral);

    public static native float quadGetHeight(Quadrilateral quadrilateral);

    public static native float quadGetWidth(Quadrilateral quadrilateral);

    public static native Quadrilateral quadOrderVerticesByPosition(Quadrilateral quadrilateral);
}
