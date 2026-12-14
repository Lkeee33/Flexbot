package com.swmansion.gesturehandler.core;

import android.view.MotionEvent;

/* JADX INFO: compiled from: RotationGestureDetector.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RotationGestureDetector {
    public float anchorX;
    public float anchorY;
    public long currentTime;
    public final OnRotationGestureListener gestureListener;
    public boolean isInProgress;
    public boolean isPaused;
    public final int[] pointerIds = new int[2];
    public double previousAngle;
    public long previousTime;
    public double rotation;

    /* JADX INFO: compiled from: RotationGestureDetector.kt */
    public interface OnRotationGestureListener {
        void onRotation(RotationGestureDetector rotationGestureDetector);

        void onRotationBegin(RotationGestureDetector rotationGestureDetector);

        void onRotationEnd(RotationGestureDetector rotationGestureDetector);
    }

    public RotationGestureDetector(RotationGestureHandler$gestureListener$1 rotationGestureHandler$gestureListener$1) {
        this.gestureListener = rotationGestureHandler$gestureListener$1;
    }

    public final void updateCurrent(MotionEvent motionEvent) {
        this.previousTime = this.currentTime;
        this.currentTime = motionEvent.getEventTime();
        int[] iArr = this.pointerIds;
        int iFindPointerIndex = motionEvent.findPointerIndex(iArr[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(iArr[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        float x2 = motionEvent.getX(iFindPointerIndex);
        float y2 = motionEvent.getY(iFindPointerIndex);
        float x3 = motionEvent.getX(iFindPointerIndex2);
        float y3 = motionEvent.getY(iFindPointerIndex2);
        this.anchorX = (x2 + x3) * 0.5f;
        this.anchorY = (y2 + y3) * 0.5f;
        double d2 = -Math.atan2(y3 - y2, x3 - x2);
        if (this.isPaused) {
            this.previousAngle = d2;
            this.isPaused = false;
        }
        double d3 = Double.isNaN(this.previousAngle) ? 0.0d : this.previousAngle - d2;
        this.rotation = d3;
        this.previousAngle = d2;
        if (d3 > 3.141592653589793d) {
            this.rotation = d3 - 3.141592653589793d;
        } else if (d3 < -3.141592653589793d) {
            this.rotation = d3 + 3.141592653589793d;
        }
        double d4 = this.rotation;
        if (d4 > 1.5707963267948966d) {
            this.rotation = d4 - 3.141592653589793d;
        } else if (d4 < -1.5707963267948966d) {
            this.rotation = d4 + 3.141592653589793d;
        }
    }
}
