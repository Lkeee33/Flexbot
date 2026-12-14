package com.scandit.datacapture.core.internal.module.ui;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.scandit.datacapture.core.common.geometry.Point;
import java.util.EnumSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class o implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f6917a;

    public o(p pVar) {
        this.f6917a = pVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e2) {
        GestureListener gestureListener;
        Intrinsics.checkNotNullParameter(e2, "e");
        p pVar = this.f6917a;
        if (!pVar.f6921d.contains(NativeGestureType.DOUBLE_TAP) || (gestureListener = pVar.f6920c) == null) {
            return false;
        }
        Point point = p.a(pVar, e2);
        Intrinsics.checkNotNullParameter(point, "point");
        n nVar = gestureListener.f6765a;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(point, "point");
        return ((NativeGestureListener) nVar.f6916a).onDoubleTap(point);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
        GestureListener gestureListener;
        GestureListener gestureListener2;
        Intrinsics.checkNotNullParameter(e2, "e2");
        p pVar = this.f6917a;
        EnumSet enumSet = pVar.f6921d;
        NativeGestureType nativeGestureType = NativeGestureType.SWIPE_UP;
        if ((enumSet.contains(nativeGestureType) || pVar.f6921d.contains(NativeGestureType.SWIPE_DOWN) || pVar.f6921d.contains(NativeGestureType.SWIPE_LEFT) || pVar.f6921d.contains(NativeGestureType.SWIPE_RIGHT)) && motionEvent != null) {
            Point pointA = p.a(pVar, motionEvent);
            Point pointA2 = p.a(pVar, e2);
            float x2 = pointA2.getX() - pointA.getX();
            float y2 = pointA2.getY() - pointA.getY();
            float f4 = 2;
            if (Math.abs(y2) > Math.abs(x2 * f4)) {
                if (y2 > 0.0f && pVar.f6921d.contains(NativeGestureType.SWIPE_DOWN)) {
                    GestureListener gestureListener3 = pVar.f6920c;
                    if (gestureListener3 != null) {
                        return ((NativeGestureListener) gestureListener3.f6765a.f6916a).onSwipeDown();
                    }
                } else if (pVar.f6921d.contains(nativeGestureType) && (gestureListener2 = pVar.f6920c) != null) {
                    return ((NativeGestureListener) gestureListener2.f6765a.f6916a).onSwipeUp();
                }
                return false;
            }
            if (Math.abs(x2) > Math.abs(y2 * f4)) {
                if (x2 > 0.0f && pVar.f6921d.contains(NativeGestureType.SWIPE_RIGHT)) {
                    GestureListener gestureListener4 = pVar.f6920c;
                    if (gestureListener4 != null) {
                        return ((NativeGestureListener) gestureListener4.f6765a.f6916a).onSwipeRight();
                    }
                } else if (pVar.f6921d.contains(NativeGestureType.SWIPE_LEFT) && (gestureListener = pVar.f6920c) != null) {
                    return ((NativeGestureListener) gestureListener.f6765a.f6916a).onSwipeLeft();
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e2) {
        GestureListener gestureListener;
        Intrinsics.checkNotNullParameter(e2, "e");
        p pVar = this.f6917a;
        if (!pVar.f6921d.contains(NativeGestureType.TAP) || (gestureListener = pVar.f6920c) == null) {
            return false;
        }
        Point point = p.a(pVar, e2);
        Intrinsics.checkNotNullParameter(point, "point");
        n nVar = gestureListener.f6765a;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(point, "point");
        return ((NativeGestureListener) nVar.f6916a).onTap(point);
    }
}
