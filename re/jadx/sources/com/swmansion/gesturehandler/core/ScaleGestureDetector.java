package com.swmansion.gesturehandler.core;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes19.dex */
public final class ScaleGestureDetector {
    private static final int ANCHORED_SCALE_MODE_DOUBLE_TAP = 1;
    private static final int ANCHORED_SCALE_MODE_NONE = 0;
    private static final int ANCHORED_SCALE_MODE_STYLUS = 2;
    private static final float SCALE_FACTOR = 0.5f;
    private static final String TAG = "ScaleGestureDetector";
    private static final long TOUCH_STABILIZE_TIME = 128;
    public int mAnchoredScaleMode = 0;
    public float mAnchoredScaleStartX;
    public float mAnchoredScaleStartY;
    public float mCurrSpan;
    public long mCurrTime;
    public boolean mEventBeforeOrAboveStartingGestureEvent;
    public float mFocusX;
    public float mFocusY;
    public final GestureDetector mGestureDetector;
    public boolean mInProgress;
    public float mInitialSpan;
    public final OnScaleGestureListener mListener;
    public float mPrevSpan;
    public long mPrevTime;
    public final boolean mQuickScaleEnabled;
    public final int mSpanSlop;
    public final boolean mStylusScaleEnabled;

    public interface OnScaleGestureListener {
        void onScale(ScaleGestureDetector scaleGestureDetector);

        void onScaleBegin(ScaleGestureDetector scaleGestureDetector);

        void onScaleEnd(ScaleGestureDetector scaleGestureDetector);
    }

    public ScaleGestureDetector(Context context, PinchGestureHandler$gestureListener$1 pinchGestureHandler$gestureListener$1) {
        this.mListener = pinchGestureHandler$gestureListener$1;
        this.mSpanSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i2 = context.getApplicationInfo().targetSdkVersion;
        if (i2 > 18) {
            this.mQuickScaleEnabled = true;
            if (this.mGestureDetector == null) {
                this.mGestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.swmansion.gesturehandler.core.ScaleGestureDetector.1
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTap(MotionEvent motionEvent) {
                        float x2 = motionEvent.getX();
                        ScaleGestureDetector scaleGestureDetector = ScaleGestureDetector.this;
                        scaleGestureDetector.mAnchoredScaleStartX = x2;
                        scaleGestureDetector.mAnchoredScaleStartY = motionEvent.getY();
                        scaleGestureDetector.mAnchoredScaleMode = 1;
                        return true;
                    }
                }, null);
            }
        }
        if (i2 > 22) {
            this.mStylusScaleEnabled = true;
        }
    }

    public final boolean inAnchoredScaleMode() {
        return this.mAnchoredScaleMode != 0;
    }
}
