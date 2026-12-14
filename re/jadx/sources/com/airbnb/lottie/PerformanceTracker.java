package com.airbnb.lottie;

import androidx.collection.ArraySet;
import java.util.HashMap;

/* JADX INFO: loaded from: classes22.dex */
public class PerformanceTracker {
    public boolean enabled = false;
    public final ArraySet frameListeners = new ArraySet();
    public final HashMap layerRenderTimes = new HashMap();

    public interface FrameListener {
        void onFrameRendered();
    }
}
