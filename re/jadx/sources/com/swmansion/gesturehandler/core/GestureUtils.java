package com.swmansion.gesturehandler.core;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GestureUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/gesturehandler/core/GestureUtils;", "", "<init>", "()V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GestureUtils {
    public static final GestureUtils INSTANCE = new GestureUtils();

    private GestureUtils() {
    }

    public static float getLastPointerX(MotionEvent event, boolean z2) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!z2) {
            int pointerCount = event.getPointerCount();
            int i2 = pointerCount - 1;
            if (i2 == actionIndex) {
                i2 = pointerCount - 2;
            }
            return event.getX(i2);
        }
        int pointerCount2 = event.getPointerCount();
        float x2 = 0.0f;
        int i3 = 0;
        for (int i4 = 0; i4 < pointerCount2; i4++) {
            if (i4 != actionIndex) {
                i3++;
                x2 = event.getX(i4) + x2;
            }
        }
        return x2 / i3;
    }

    public static float getLastPointerY(MotionEvent event, boolean z2) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionIndex = event.getActionMasked() == 6 ? event.getActionIndex() : -1;
        if (!z2) {
            int pointerCount = event.getPointerCount();
            int i2 = pointerCount - 1;
            if (i2 == actionIndex) {
                i2 = pointerCount - 2;
            }
            return event.getY(i2);
        }
        int pointerCount2 = event.getPointerCount();
        float y2 = 0.0f;
        int i3 = 0;
        for (int i4 = 0; i4 < pointerCount2; i4++) {
            if (i4 != actionIndex) {
                i3++;
                y2 = event.getY(i4) + y2;
            }
        }
        return y2 / i3;
    }
}
