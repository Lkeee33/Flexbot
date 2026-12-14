package org.maplibre.android.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public abstract class MultiFingerGesture<L> extends BaseGesture<L> {
    private static final int DEFAULT_REQUIRED_FINGERS_COUNT = 2;
    private static final float PRESSURE_THRESHOLD = 0.67f;
    public DisplayMetrics displayMetrics;
    public final float edgeSlop;
    public PointF focalPoint;
    public final PermittedActionsGuard permittedActionsGuard;
    public final ArrayList pointerIdList;
    public final HashMap<PointerDistancePair, MultiFingerDistancesObject> pointersDistanceMap;
    public float spanThreshold;

    public MultiFingerGesture(Context context, AndroidGesturesManager androidGesturesManager) {
        super(context, androidGesturesManager);
        this.permittedActionsGuard = new PermittedActionsGuard();
        this.pointerIdList = new ArrayList();
        this.pointersDistanceMap = new HashMap<>();
        this.focalPoint = new PointF();
        this.edgeSlop = ViewConfiguration.get(context).getScaledEdgeSlop();
        queryDisplayMetrics();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:82:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:3: B:28:0x005d->B:84:?, LOOP_END, SYNTHETIC] */
    @Override // org.maplibre.android.gestures.BaseGesture
    public boolean analyzeEvent(@NonNull MotionEvent motionEvent) {
        long j2;
        boolean z2;
        Iterator it;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            queryDisplayMetrics();
        }
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = this.pointerIdList;
        int size = arrayList.size();
        this.permittedActionsGuard.getClass();
        if (size == 0) {
            j2 = 0;
        } else if (Math.abs(pointerCount - size) > 1) {
            j2 = 255;
        } else if (pointerCount > size) {
            j2 = 5;
        } else if (pointerCount < size) {
            j2 = 255;
        } else {
            j2 = ((pointerCount == 1 ? 1L : 6L) << 8) + 2;
        }
        long j3 = actionMasked;
        if (j3 == j2) {
            if (actionMasked == 2) {
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (motionEvent.findPointerIndex(((Integer) it.next()).intValue()) == -1) {
                            z2 = true;
                        }
                    }
                }
            }
            z2 = false;
        } else {
            while (true) {
                if (j2 != 0) {
                    if (j3 == (j2 & 255)) {
                        if (actionMasked == 2) {
                            it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (motionEvent.findPointerIndex(((Integer) it.next()).intValue()) == -1) {
                                    }
                                }
                            }
                        }
                        z2 = false;
                    } else {
                        j2 >>= 8;
                    }
                }
                z2 = true;
            }
        }
        HashMap<PointerDistancePair, MultiFingerDistancesObject> map = this.pointersDistanceMap;
        if (z2) {
            if (this instanceof ProgressiveGesture) {
                ProgressiveGesture progressiveGesture = (ProgressiveGesture) this;
                if (progressiveGesture.isInProgress) {
                    progressiveGesture.gestureStopped();
                }
            }
            arrayList.clear();
            map.clear();
        }
        if (!z2 || actionMasked == 0) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0 || actionMasked2 == 5) {
                arrayList.add(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            } else if (actionMasked2 == 1 || actionMasked2 == 6) {
                arrayList.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            }
        }
        this.focalPoint = Utils.determineFocalPoint(motionEvent);
        if (z2) {
            Log.w("MultiFingerGesture", "Some MotionEvents were not passed to the library or events from different view trees are merged.");
            return false;
        }
        if (actionMasked == 2 && arrayList.size() >= getRequiredPointersCount() && this.currentEvent.getPressure() / this.previousEvent.getPressure() > 0.67f) {
            map.clear();
            int i2 = 0;
            while (i2 < arrayList.size() - 1) {
                int i3 = i2 + 1;
                for (int i4 = i3; i4 < arrayList.size(); i4++) {
                    Integer num = (Integer) arrayList.get(i2);
                    int iIntValue = num.intValue();
                    Integer num2 = (Integer) arrayList.get(i4);
                    int iIntValue2 = num2.intValue();
                    MotionEvent motionEvent2 = this.previousEvent;
                    float x2 = motionEvent2.getX(motionEvent2.findPointerIndex(iIntValue));
                    MotionEvent motionEvent3 = this.previousEvent;
                    float y2 = motionEvent3.getY(motionEvent3.findPointerIndex(iIntValue));
                    MotionEvent motionEvent4 = this.previousEvent;
                    float x3 = motionEvent4.getX(motionEvent4.findPointerIndex(iIntValue2));
                    MotionEvent motionEvent5 = this.previousEvent;
                    float f2 = x3 - x2;
                    float y3 = motionEvent5.getY(motionEvent5.findPointerIndex(iIntValue2)) - y2;
                    MotionEvent motionEvent6 = this.currentEvent;
                    float x4 = motionEvent6.getX(motionEvent6.findPointerIndex(iIntValue));
                    MotionEvent motionEvent7 = this.currentEvent;
                    float y4 = motionEvent7.getY(motionEvent7.findPointerIndex(iIntValue));
                    MotionEvent motionEvent8 = this.currentEvent;
                    float x5 = motionEvent8.getX(motionEvent8.findPointerIndex(iIntValue2));
                    MotionEvent motionEvent9 = this.currentEvent;
                    map.put(new PointerDistancePair(num, num2), new MultiFingerDistancesObject(f2, y3, x5 - x4, motionEvent9.getY(motionEvent9.findPointerIndex(iIntValue2)) - y4));
                }
                i2 = i3;
            }
            if (!isSloppyGesture()) {
                return analyzeMovement();
            }
        }
        return false;
    }

    public boolean analyzeMovement() {
        return false;
    }

    @Override // org.maplibre.android.gestures.BaseGesture
    public boolean canExecute(int i2) {
        return super.canExecute(i2) && !isSloppyGesture();
    }

    public int getRequiredPointersCount() {
        return 2;
    }

    public boolean isSloppyGesture() {
        DisplayMetrics displayMetrics = this.displayMetrics;
        float f2 = displayMetrics.widthPixels;
        float f3 = this.edgeSlop;
        float f4 = f2 - f3;
        float f5 = displayMetrics.heightPixels - f3;
        Iterator it = this.pointerIdList.iterator();
        while (it.hasNext()) {
            int iFindPointerIndex = this.currentEvent.findPointerIndex(((Integer) it.next()).intValue());
            float rawX = Utils.getRawX(this.currentEvent, iFindPointerIndex);
            float rawY = Utils.getRawY(this.currentEvent, iFindPointerIndex);
            if (rawX < f3 || rawY < f3 || rawX > f4 || rawY > f5) {
                return true;
            }
        }
        Iterator<MultiFingerDistancesObject> it2 = this.pointersDistanceMap.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().currFingersDiffXY < this.spanThreshold) {
                return true;
            }
        }
        return false;
    }

    public final void queryDisplayMetrics() {
        WindowManager windowManager = this.windowManager;
        if (windowManager == null) {
            this.displayMetrics = this.context.getResources().getDisplayMetrics();
        } else {
            this.displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(this.displayMetrics);
        }
    }

    public abstract void reset();
}
