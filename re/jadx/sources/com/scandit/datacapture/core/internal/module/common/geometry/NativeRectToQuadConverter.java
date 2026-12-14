package com.scandit.datacapture.core.internal.module.common.geometry;

import com.scandit.datacapture.core.common.Direction;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.common.geometry.Rect;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRectToQuadConverter {

    @DjinniGenerated
    public static final class CppProxy extends NativeRectToQuadConverter {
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

    public static native Quadrilateral computeQuadrilateralFromRectAndDirection(Rect rect, Direction direction, NativeAxis nativeAxis);

    public static native Rect computeRectFromQuadrilateral(Quadrilateral quadrilateral);
}
