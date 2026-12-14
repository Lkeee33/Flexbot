package com.swmansion.gesturehandler.core;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.gesturehandler.react.events.eventbuilders.GestureHandlerEventDataBuilder;
import com.swmansion.gesturehandler.react.events.eventbuilders.PinchGestureHandlerEventDataBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinchGestureHandler.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/swmansion/gesturehandler/core/PinchGestureHandler;", "Lcom/swmansion/gesturehandler/core/GestureHandler;", "<init>", "()V", "Factory", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PinchGestureHandler extends GestureHandler {
    public double scale;
    public ScaleGestureDetector scaleGestureDetector;
    public float spanSlop;
    public float startingSpan;
    public double velocity;
    public final boolean isContinuous = true;
    public float focalPointX = Float.NaN;
    public float focalPointY = Float.NaN;
    public final PinchGestureHandler$gestureListener$1 gestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.swmansion.gesturehandler.core.PinchGestureHandler$gestureListener$1
        @Override // com.swmansion.gesturehandler.core.ScaleGestureDetector.OnScaleGestureListener
        public final void onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            PinchGestureHandler pinchGestureHandler = this.this$0;
            double d2 = pinchGestureHandler.scale;
            float f2 = 1.0f;
            if (detector.inAnchoredScaleMode()) {
                boolean z2 = detector.mEventBeforeOrAboveStartingGestureEvent;
                boolean z3 = (z2 && detector.mCurrSpan < detector.mPrevSpan) || (!z2 && detector.mCurrSpan > detector.mPrevSpan);
                float fAbs = Math.abs(1.0f - (detector.mCurrSpan / detector.mPrevSpan)) * 0.5f;
                if (detector.mPrevSpan > detector.mSpanSlop) {
                    f2 = z3 ? 1.0f + fAbs : 1.0f - fAbs;
                }
            } else {
                float f3 = detector.mPrevSpan;
                if (f3 > 0.0f) {
                    f2 = detector.mCurrSpan / f3;
                }
            }
            pinchGestureHandler.scale = ((double) f2) * d2;
            double d3 = (detector.mCurrTime - detector.mPrevTime) / 1000.0d;
            if (d3 > 0.0d) {
                pinchGestureHandler.velocity = (pinchGestureHandler.scale - d2) / d3;
            }
            if (Math.abs(pinchGestureHandler.startingSpan - detector.mCurrSpan) < pinchGestureHandler.spanSlop || pinchGestureHandler.state != 2) {
                return;
            }
            pinchGestureHandler.activate(false);
        }

        @Override // com.swmansion.gesturehandler.core.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleBegin(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            this.this$0.startingSpan = detector.mCurrSpan;
        }

        @Override // com.swmansion.gesturehandler.core.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
        }
    };

    /* JADX INFO: compiled from: PinchGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/swmansion/gesturehandler/core/PinchGestureHandler$Factory;", "Lcom/swmansion/gesturehandler/core/GestureHandler$Factory;", "Lcom/swmansion/gesturehandler/core/PinchGestureHandler;", "<init>", "()V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory extends GestureHandler.Factory<PinchGestureHandler> {
        public final Class<PinchGestureHandler> type = PinchGestureHandler.class;
        public final String name = "PinchGestureHandler";

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final GestureHandler create(ReactApplicationContext reactApplicationContext) {
            return new PinchGestureHandler();
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final GestureHandlerEventDataBuilder createEventBuilder(GestureHandler gestureHandler) {
            PinchGestureHandler handler = (PinchGestureHandler) gestureHandler;
            Intrinsics.checkNotNullParameter(handler, "handler");
            return new PinchGestureHandlerEventDataBuilder(handler);
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final String getName() {
            return this.name;
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final Class<PinchGestureHandler> getType() {
            return this.type;
        }
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void activate(boolean z2) {
        if (this.state != 4) {
            resetProgress();
        }
        super.activate(z2);
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    /* JADX INFO: renamed from: isContinuous, reason: from getter */
    public final boolean getIsContinuous() {
        return this.isContinuous;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0196  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:141:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:84:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x016f  */
    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void onHandle(MotionEvent event, MotionEvent sourceEvent) {
        boolean z2;
        boolean z3;
        int actionIndex;
        int i2;
        int i3;
        float x2;
        float y2;
        float f2;
        float f3;
        int i4;
        float fAbs;
        float f4;
        float fHypot;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(sourceEvent, "sourceEvent");
        if (this.state == 0) {
            int actionMasked = sourceEvent.getActionMasked();
            if (actionMasked == 0) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(sourceEvent, "sourceEvent");
                View view = this.view;
                Intrinsics.checkNotNull(view);
                Context context = view.getContext();
                resetProgress();
                this.scaleGestureDetector = new ScaleGestureDetector(context, this.gestureListener);
                this.spanSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                this.focalPointX = event.getX();
                this.focalPointY = event.getY();
            } else if (actionMasked == 5) {
                begin();
            }
        }
        ScaleGestureDetector scaleGestureDetector = this.scaleGestureDetector;
        if (scaleGestureDetector != null) {
            int i5 = scaleGestureDetector.mSpanSlop;
            ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener = scaleGestureDetector.mListener;
            scaleGestureDetector.mCurrTime = sourceEvent.getEventTime();
            int actionMasked2 = sourceEvent.getActionMasked();
            if (scaleGestureDetector.mQuickScaleEnabled) {
                scaleGestureDetector.mGestureDetector.onTouchEvent(sourceEvent);
            }
            int pointerCount = sourceEvent.getPointerCount();
            boolean z4 = (sourceEvent.getButtonState() & 32) != 0;
            boolean z5 = scaleGestureDetector.mAnchoredScaleMode == 2 && !z4;
            boolean z6 = actionMasked2 == 1 || actionMasked2 == 3 || z5;
            float f5 = 0.0f;
            if (actionMasked2 == 0 || z6) {
                if (scaleGestureDetector.mInProgress) {
                    onScaleGestureListener.onScaleEnd(scaleGestureDetector);
                    scaleGestureDetector.mInProgress = false;
                    scaleGestureDetector.mInitialSpan = 0.0f;
                    scaleGestureDetector.mAnchoredScaleMode = 0;
                } else if (scaleGestureDetector.inAnchoredScaleMode() && z6) {
                    scaleGestureDetector.mInProgress = false;
                    scaleGestureDetector.mInitialSpan = 0.0f;
                    scaleGestureDetector.mAnchoredScaleMode = 0;
                }
                if (!z6) {
                    if (!scaleGestureDetector.mInProgress && scaleGestureDetector.mStylusScaleEnabled && !scaleGestureDetector.inAnchoredScaleMode() && !z6 && z4) {
                        scaleGestureDetector.mAnchoredScaleStartX = sourceEvent.getX();
                        scaleGestureDetector.mAnchoredScaleStartY = sourceEvent.getY();
                        scaleGestureDetector.mAnchoredScaleMode = 2;
                        scaleGestureDetector.mInitialSpan = 0.0f;
                    }
                    if (actionMasked2 != 0 || actionMasked2 == 6 || actionMasked2 == 5 || z5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        actionIndex = sourceEvent.getActionIndex();
                    } else {
                        actionIndex = -1;
                    }
                    if (z3) {
                        i2 = pointerCount - 1;
                    } else {
                        i2 = pointerCount;
                    }
                    if (scaleGestureDetector.inAnchoredScaleMode()) {
                        f3 = scaleGestureDetector.mAnchoredScaleStartX;
                        f2 = scaleGestureDetector.mAnchoredScaleStartY;
                        if (sourceEvent.getY() < f2) {
                            scaleGestureDetector.mEventBeforeOrAboveStartingGestureEvent = true;
                        } else {
                            scaleGestureDetector.mEventBeforeOrAboveStartingGestureEvent = false;
                        }
                    } else {
                        x2 = 0.0f;
                        y2 = 0.0f;
                        for (i3 = 0; i3 < pointerCount; i3++) {
                            if (actionIndex == i3) {
                                x2 = sourceEvent.getX(i3) + x2;
                                y2 = sourceEvent.getY(i3) + y2;
                            }
                        }
                        float f6 = i2;
                        float f7 = x2 / f6;
                        f2 = y2 / f6;
                        f3 = f7;
                    }
                    fAbs = 0.0f;
                    for (i4 = 0; i4 < pointerCount; i4++) {
                        if (actionIndex == i4) {
                            float fAbs2 = Math.abs(sourceEvent.getX(i4) - f3) + f5;
                            fAbs = Math.abs(sourceEvent.getY(i4) - f2) + fAbs;
                            f5 = fAbs2;
                        }
                    }
                    float f8 = i2;
                    f4 = (f5 / f8) * 2.0f;
                    fHypot = 2.0f * (fAbs / f8);
                    if (!scaleGestureDetector.inAnchoredScaleMode()) {
                        fHypot = (float) Math.hypot(f4, fHypot);
                    }
                    boolean z7 = scaleGestureDetector.mInProgress;
                    scaleGestureDetector.mFocusX = f3;
                    scaleGestureDetector.mFocusY = f2;
                    if (!scaleGestureDetector.inAnchoredScaleMode() && scaleGestureDetector.mInProgress && (fHypot < 0 || z2)) {
                        onScaleGestureListener.onScaleEnd(scaleGestureDetector);
                        scaleGestureDetector.mInProgress = false;
                        scaleGestureDetector.mInitialSpan = fHypot;
                    }
                    if (z2) {
                        scaleGestureDetector.mCurrSpan = fHypot;
                        scaleGestureDetector.mPrevSpan = fHypot;
                        scaleGestureDetector.mInitialSpan = fHypot;
                    }
                    int i6 = scaleGestureDetector.inAnchoredScaleMode() ? i5 : 0;
                    if (!scaleGestureDetector.mInProgress && fHypot >= i6 && (z7 || Math.abs(fHypot - scaleGestureDetector.mInitialSpan) > i5)) {
                        scaleGestureDetector.mCurrSpan = fHypot;
                        scaleGestureDetector.mPrevSpan = fHypot;
                        scaleGestureDetector.mPrevTime = scaleGestureDetector.mCurrTime;
                        onScaleGestureListener.onScaleBegin(scaleGestureDetector);
                        scaleGestureDetector.mInProgress = true;
                    }
                    if (actionMasked2 == 2) {
                        scaleGestureDetector.mCurrSpan = fHypot;
                        if (scaleGestureDetector.mInProgress) {
                            onScaleGestureListener.onScale(scaleGestureDetector);
                        }
                        scaleGestureDetector.mPrevSpan = scaleGestureDetector.mCurrSpan;
                        scaleGestureDetector.mPrevTime = scaleGestureDetector.mCurrTime;
                    }
                }
            } else {
                if (!scaleGestureDetector.mInProgress) {
                    scaleGestureDetector.mAnchoredScaleStartX = sourceEvent.getX();
                    scaleGestureDetector.mAnchoredScaleStartY = sourceEvent.getY();
                    scaleGestureDetector.mAnchoredScaleMode = 2;
                    scaleGestureDetector.mInitialSpan = 0.0f;
                }
                if (actionMasked2 != 0) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (actionMasked2 == 6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    actionIndex = sourceEvent.getActionIndex();
                } else {
                    actionIndex = -1;
                }
                if (z3) {
                    i2 = pointerCount - 1;
                } else {
                    i2 = pointerCount;
                }
                if (scaleGestureDetector.inAnchoredScaleMode()) {
                    f3 = scaleGestureDetector.mAnchoredScaleStartX;
                    f2 = scaleGestureDetector.mAnchoredScaleStartY;
                    if (sourceEvent.getY() < f2) {
                        scaleGestureDetector.mEventBeforeOrAboveStartingGestureEvent = true;
                    } else {
                        scaleGestureDetector.mEventBeforeOrAboveStartingGestureEvent = false;
                    }
                } else {
                    x2 = 0.0f;
                    y2 = 0.0f;
                    while (i3 < pointerCount) {
                        if (actionIndex == i3) {
                            x2 = sourceEvent.getX(i3) + x2;
                            y2 = sourceEvent.getY(i3) + y2;
                        }
                    }
                    float f9 = i2;
                    float f10 = x2 / f9;
                    f2 = y2 / f9;
                    f3 = f10;
                }
                fAbs = 0.0f;
                while (i4 < pointerCount) {
                    if (actionIndex == i4) {
                        float fAbs3 = Math.abs(sourceEvent.getX(i4) - f3) + f5;
                        fAbs = Math.abs(sourceEvent.getY(i4) - f2) + fAbs;
                        f5 = fAbs3;
                    }
                }
                float f11 = i2;
                f4 = (f5 / f11) * 2.0f;
                fHypot = 2.0f * (fAbs / f11);
                if (!scaleGestureDetector.inAnchoredScaleMode()) {
                    fHypot = (float) Math.hypot(f4, fHypot);
                }
                boolean z8 = scaleGestureDetector.mInProgress;
                scaleGestureDetector.mFocusX = f3;
                scaleGestureDetector.mFocusY = f2;
                if (!scaleGestureDetector.inAnchoredScaleMode()) {
                    onScaleGestureListener.onScaleEnd(scaleGestureDetector);
                    scaleGestureDetector.mInProgress = false;
                    scaleGestureDetector.mInitialSpan = fHypot;
                }
                if (z2) {
                    scaleGestureDetector.mCurrSpan = fHypot;
                    scaleGestureDetector.mPrevSpan = fHypot;
                    scaleGestureDetector.mInitialSpan = fHypot;
                }
                if (scaleGestureDetector.inAnchoredScaleMode()) {
                }
                if (!scaleGestureDetector.mInProgress) {
                    scaleGestureDetector.mCurrSpan = fHypot;
                    scaleGestureDetector.mPrevSpan = fHypot;
                    scaleGestureDetector.mPrevTime = scaleGestureDetector.mCurrTime;
                    onScaleGestureListener.onScaleBegin(scaleGestureDetector);
                    scaleGestureDetector.mInProgress = true;
                }
                if (actionMasked2 == 2) {
                    scaleGestureDetector.mCurrSpan = fHypot;
                    if (scaleGestureDetector.mInProgress) {
                        onScaleGestureListener.onScale(scaleGestureDetector);
                    }
                    scaleGestureDetector.mPrevSpan = scaleGestureDetector.mCurrSpan;
                    scaleGestureDetector.mPrevTime = scaleGestureDetector.mCurrTime;
                }
            }
        }
        ScaleGestureDetector scaleGestureDetector2 = this.scaleGestureDetector;
        if (scaleGestureDetector2 != null) {
            PointF point = new PointF(scaleGestureDetector2.mFocusX, scaleGestureDetector2.mFocusY);
            Intrinsics.checkNotNullParameter(point, "point");
            GestureHandlerOrchestrator gestureHandlerOrchestrator = this.orchestrator;
            if (gestureHandlerOrchestrator != null) {
                gestureHandlerOrchestrator.transformPointToViewCoords(getCoordinateView(), point);
            } else {
                point.x = Float.NaN;
                point.y = Float.NaN;
            }
            this.focalPointX = point.x;
            this.focalPointY = point.y;
        }
        if (sourceEvent.getActionMasked() == 1) {
            int i7 = this.state;
            if (i7 == 0) {
                cancel();
            } else if (i7 != 4) {
                fail();
            } else {
                end();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void onReset() {
        this.scaleGestureDetector = null;
        this.focalPointX = Float.NaN;
        this.focalPointY = Float.NaN;
        resetProgress();
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void resetProgress() {
        this.velocity = 0.0d;
        this.scale = 1.0d;
    }
}
