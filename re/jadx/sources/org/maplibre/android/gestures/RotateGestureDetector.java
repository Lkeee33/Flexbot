package org.maplibre.android.gestures;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public final class RotateGestureDetector extends ProgressiveGesture<OnRotateGestureListener> {
    private static final Set<Integer> handledTypes;
    public float angleThreshold;
    public float deltaSinceLast;
    public float deltaSinceStart;

    public interface OnRotateGestureListener {
        void onRotate(@NonNull RotateGestureDetector rotateGestureDetector, float f2);

        boolean onRotateBegin(@NonNull RotateGestureDetector rotateGestureDetector);

        void onRotateEnd(@NonNull RotateGestureDetector rotateGestureDetector, float f2, float f3, float f4);
    }

    public static class SimpleOnRotateGestureListener implements OnRotateGestureListener {
        @Override // org.maplibre.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public void onRotate(@NonNull RotateGestureDetector rotateGestureDetector, float f2) {
        }

        @Override // org.maplibre.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public boolean onRotateBegin(@NonNull RotateGestureDetector rotateGestureDetector) {
            return true;
        }

        @Override // org.maplibre.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public void onRotateEnd(@NonNull RotateGestureDetector rotateGestureDetector, float f2, float f3, float f4) {
        }
    }

    static {
        HashSet hashSet = new HashSet();
        handledTypes = hashSet;
        hashSet.add(2);
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture
    public final boolean analyzeMovement() {
        ArrayList arrayList = this.pointerIdList;
        MultiFingerDistancesObject multiFingerDistancesObject = this.pointersDistanceMap.get(new PointerDistancePair((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
        float degrees = (float) Math.toDegrees(Math.atan2(multiFingerDistancesObject.prevFingersDiffY, multiFingerDistancesObject.prevFingersDiffX) - Math.atan2(multiFingerDistancesObject.currFingersDiffY, multiFingerDistancesObject.currFingersDiffX));
        this.deltaSinceLast = degrees;
        this.deltaSinceStart += degrees;
        if (this.isInProgress && degrees != 0.0f) {
            ((OnRotateGestureListener) this.listener).onRotate(this, degrees);
            return true;
        }
        if (!canExecute(2) || !((OnRotateGestureListener) this.listener).onRotateBegin(this)) {
            return false;
        }
        gestureStarted();
        return true;
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture, org.maplibre.android.gestures.BaseGesture
    public final boolean canExecute(int i2) {
        return Math.abs(this.deltaSinceStart) >= this.angleThreshold && super.canExecute(2);
    }

    @Override // org.maplibre.android.gestures.ProgressiveGesture
    public final void gestureStopped() {
        super.gestureStopped();
        if (this.deltaSinceLast == 0.0f) {
            this.velocityX = 0.0f;
            this.velocityY = 0.0f;
        }
        float f2 = this.velocityX;
        float f3 = this.velocityY;
        PointF pointF = this.focalPoint;
        float f4 = pointF.x;
        float fAbs = Math.abs((float) (((double) ((pointF.y * f2) + (f3 * f4))) / (Math.pow(this.focalPoint.y, 2.0d) + Math.pow(f4, 2.0d))));
        if (this.deltaSinceLast < 0.0f) {
            fAbs = -fAbs;
        }
        ((OnRotateGestureListener) this.listener).onRotateEnd(this, this.velocityX, this.velocityY, fAbs);
    }

    @Override // org.maplibre.android.gestures.ProgressiveGesture
    @NonNull
    public final Set<Integer> provideHandledTypes() {
        return handledTypes;
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture
    public final void reset() {
        this.deltaSinceStart = 0.0f;
    }
}
