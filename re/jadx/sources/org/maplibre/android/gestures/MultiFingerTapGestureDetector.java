package org.maplibre.android.gestures;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public final class MultiFingerTapGestureDetector extends MultiFingerGesture<OnMultiFingerTapGestureListener> {
    public boolean invalidMovement;
    public int lastPointersDownCount;
    public float multiFingerTapMovementThreshold;
    public long multiFingerTapTimeThreshold;
    public boolean pointerLifted;

    public interface OnMultiFingerTapGestureListener {
        boolean onMultiFingerTap(@NonNull MultiFingerTapGestureDetector multiFingerTapGestureDetector, int i2);
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture, org.maplibre.android.gestures.BaseGesture
    public final boolean analyzeEvent(@NonNull MotionEvent motionEvent) {
        super.analyzeEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (actionMasked == 1) {
            boolean zOnMultiFingerTap = canExecute(4) ? ((OnMultiFingerTapGestureListener) this.listener).onMultiFingerTap(this, this.lastPointersDownCount) : false;
            reset();
            return zOnMultiFingerTap;
        }
        if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (this.pointerLifted) {
                    this.invalidMovement = true;
                }
                this.lastPointersDownCount = this.pointerIdList.size();
                return false;
            }
            if (actionMasked == 6) {
                this.pointerLifted = true;
                return false;
            }
        } else if (!this.invalidMovement) {
            for (MultiFingerDistancesObject multiFingerDistancesObject : this.pointersDistanceMap.values()) {
                float fAbs = Math.abs(multiFingerDistancesObject.currFingersDiffX - multiFingerDistancesObject.prevFingersDiffX);
                float fAbs2 = Math.abs(multiFingerDistancesObject.currFingersDiffY - multiFingerDistancesObject.prevFingersDiffY);
                float f2 = this.multiFingerTapMovementThreshold;
                boolean z3 = fAbs > f2 || fAbs2 > f2;
                this.invalidMovement = z3;
                if (z3) {
                    this.invalidMovement = z2;
                    return false;
                }
            }
            z2 = false;
            this.invalidMovement = z2;
            return false;
        }
        return false;
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture, org.maplibre.android.gestures.BaseGesture
    public final boolean canExecute(int i2) {
        return this.lastPointersDownCount > 1 && !this.invalidMovement && this.gestureDuration < this.multiFingerTapTimeThreshold && super.canExecute(4);
    }

    @Override // org.maplibre.android.gestures.MultiFingerGesture
    public final void reset() {
        this.lastPointersDownCount = 0;
        this.invalidMovement = false;
        this.pointerLifted = false;
    }
}
