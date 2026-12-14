package org.maplibre.android.gestures;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.util.Set;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public abstract class BaseGesture<L> {
    public final Context context;
    public MotionEvent currentEvent;
    public long gestureDuration;
    public final AndroidGesturesManager gesturesManager;
    public boolean isEnabled = true;
    public L listener;
    public MotionEvent previousEvent;
    public final WindowManager windowManager;

    public BaseGesture(Context context, AndroidGesturesManager androidGesturesManager) {
        this.context = context;
        if (context instanceof Activity) {
            this.windowManager = (WindowManager) context.getSystemService("window");
        } else {
            this.windowManager = null;
        }
        this.gesturesManager = androidGesturesManager;
    }

    public abstract boolean analyzeEvent(@NonNull MotionEvent motionEvent);

    public boolean canExecute(int i2) {
        if (this.listener == null || !this.isEnabled) {
            return false;
        }
        AndroidGesturesManager androidGesturesManager = this.gesturesManager;
        for (Set<Integer> set : androidGesturesManager.mutuallyExclusiveGestures) {
            if (set.contains(Integer.valueOf(i2))) {
                for (Integer num : set) {
                    num.getClass();
                    for (BaseGesture baseGesture : androidGesturesManager.detectors) {
                        if (baseGesture instanceof ProgressiveGesture) {
                            ProgressiveGesture progressiveGesture = (ProgressiveGesture) baseGesture;
                            if (progressiveGesture.handledTypes.contains(num) && progressiveGesture.isInProgress) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
