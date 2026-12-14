package com.swmansion.gesturehandler.core;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.gesturehandler.react.events.eventbuilders.GestureHandlerEventDataBuilder;
import com.swmansion.gesturehandler.react.events.eventbuilders.RotationGestureHandlerEventDataBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RotationGestureHandler.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/swmansion/gesturehandler/core/RotationGestureHandler;", "Lcom/swmansion/gesturehandler/core/GestureHandler;", "<init>", "()V", "Companion", "Factory", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RotationGestureHandler extends GestureHandler {
    private static final double ROTATION_RECOGNITION_THRESHOLD = 0.08726646259971647d;
    public double rotation;
    public RotationGestureDetector rotationGestureDetector;
    public double velocity;
    public final boolean isContinuous = true;
    public float anchorX = Float.NaN;
    public float anchorY = Float.NaN;
    public final RotationGestureHandler$gestureListener$1 gestureListener = new RotationGestureDetector.OnRotationGestureListener() { // from class: com.swmansion.gesturehandler.core.RotationGestureHandler$gestureListener$1
        @Override // com.swmansion.gesturehandler.core.RotationGestureDetector.OnRotationGestureListener
        public final void onRotation(RotationGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            RotationGestureHandler rotationGestureHandler = this.this$0;
            double d2 = rotationGestureHandler.rotation;
            rotationGestureHandler.rotation = detector.rotation + d2;
            long j2 = detector.currentTime - detector.previousTime;
            if (j2 > 0) {
                rotationGestureHandler.velocity = (rotationGestureHandler.rotation - d2) / j2;
            }
            if (Math.abs(rotationGestureHandler.rotation) < 0.08726646259971647d || rotationGestureHandler.state != 2) {
                return;
            }
            rotationGestureHandler.activate(false);
        }

        @Override // com.swmansion.gesturehandler.core.RotationGestureDetector.OnRotationGestureListener
        public final void onRotationBegin(RotationGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
        }

        @Override // com.swmansion.gesturehandler.core.RotationGestureDetector.OnRotationGestureListener
        public final void onRotationEnd(RotationGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            RotationGestureHandler rotationGestureHandler = this.this$0;
            if (rotationGestureHandler.state == 4) {
                rotationGestureHandler.end();
            } else {
                rotationGestureHandler.fail();
            }
        }
    };

    /* JADX INFO: compiled from: RotationGestureHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/swmansion/gesturehandler/core/RotationGestureHandler$Factory;", "Lcom/swmansion/gesturehandler/core/GestureHandler$Factory;", "Lcom/swmansion/gesturehandler/core/RotationGestureHandler;", "<init>", "()V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory extends GestureHandler.Factory<RotationGestureHandler> {
        public final Class<RotationGestureHandler> type = RotationGestureHandler.class;
        public final String name = "RotationGestureHandler";

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final GestureHandler create(ReactApplicationContext reactApplicationContext) {
            return new RotationGestureHandler();
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final GestureHandlerEventDataBuilder createEventBuilder(GestureHandler gestureHandler) {
            RotationGestureHandler handler = (RotationGestureHandler) gestureHandler;
            Intrinsics.checkNotNullParameter(handler, "handler");
            return new RotationGestureHandlerEventDataBuilder(handler);
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final String getName() {
            return this.name;
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler.Factory
        public final Class<RotationGestureHandler> getType() {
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

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void onHandle(MotionEvent event, MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(event2, "sourceEvent");
        if (this.state == 0) {
            int actionMasked = event2.getActionMasked();
            if (actionMasked == 0) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(event2, "sourceEvent");
                resetProgress();
                this.rotationGestureDetector = new RotationGestureDetector(this.gestureListener);
                this.anchorX = event.getX();
                this.anchorY = event.getY();
            } else if (actionMasked == 5) {
                begin();
            }
        }
        RotationGestureDetector rotationGestureDetector = this.rotationGestureDetector;
        if (rotationGestureDetector != null) {
            RotationGestureDetector.OnRotationGestureListener onRotationGestureListener = rotationGestureDetector.gestureListener;
            int[] iArr = rotationGestureDetector.pointerIds;
            Intrinsics.checkNotNullParameter(event2, "event");
            int actionMasked2 = event2.getActionMasked();
            if (actionMasked2 == 0) {
                rotationGestureDetector.isInProgress = false;
                iArr[0] = event2.getPointerId(event2.getActionIndex());
                iArr[1] = -1;
            } else if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 == 5) {
                        if (!rotationGestureDetector.isInProgress || rotationGestureDetector.isPaused) {
                            iArr[1] = event2.getPointerId(event2.getActionIndex());
                            rotationGestureDetector.updateCurrent(event2);
                        }
                        if (!rotationGestureDetector.isInProgress) {
                            rotationGestureDetector.isInProgress = true;
                            rotationGestureDetector.previousTime = event2.getEventTime();
                            rotationGestureDetector.previousAngle = Double.NaN;
                            if (onRotationGestureListener != null) {
                                onRotationGestureListener.onRotationBegin(rotationGestureDetector);
                            }
                        }
                    } else if (actionMasked2 == 6 && rotationGestureDetector.isInProgress) {
                        int pointerId = event2.getPointerId(event2.getActionIndex());
                        if (pointerId == iArr[0]) {
                            iArr[0] = iArr[1];
                            iArr[1] = -1;
                            if (!rotationGestureDetector.isPaused) {
                                rotationGestureDetector.isPaused = true;
                            }
                        } else if (pointerId == iArr[1]) {
                            iArr[1] = -1;
                            if (!rotationGestureDetector.isPaused) {
                                rotationGestureDetector.isPaused = true;
                            }
                        }
                    }
                } else if (rotationGestureDetector.isInProgress) {
                    rotationGestureDetector.updateCurrent(event2);
                    if (!rotationGestureDetector.isPaused && onRotationGestureListener != null) {
                        onRotationGestureListener.onRotation(rotationGestureDetector);
                    }
                }
            } else if (rotationGestureDetector.isInProgress) {
                rotationGestureDetector.isPaused = false;
                rotationGestureDetector.isInProgress = false;
                if (onRotationGestureListener != null) {
                    onRotationGestureListener.onRotationEnd(rotationGestureDetector);
                }
            }
        }
        RotationGestureDetector rotationGestureDetector2 = this.rotationGestureDetector;
        if (rotationGestureDetector2 != null) {
            PointF point = new PointF(rotationGestureDetector2.anchorX, rotationGestureDetector2.anchorY);
            Intrinsics.checkNotNullParameter(point, "point");
            GestureHandlerOrchestrator gestureHandlerOrchestrator = this.orchestrator;
            if (gestureHandlerOrchestrator != null) {
                gestureHandlerOrchestrator.transformPointToViewCoords(getCoordinateView(), point);
            } else {
                point.x = Float.NaN;
                point.y = Float.NaN;
            }
            this.anchorX = point.x;
            this.anchorY = point.y;
        }
        if (event2.getActionMasked() == 1) {
            int i2 = this.state;
            if (i2 == 0) {
                cancel();
            } else {
                if (i2 != 2) {
                    return;
                }
                fail();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void onReset() {
        this.rotationGestureDetector = null;
        this.anchorX = Float.NaN;
        this.anchorY = Float.NaN;
        resetProgress();
    }

    @Override // com.swmansion.gesturehandler.core.GestureHandler
    public final void resetProgress() {
        this.velocity = 0.0d;
        this.rotation = 0.0d;
    }
}
