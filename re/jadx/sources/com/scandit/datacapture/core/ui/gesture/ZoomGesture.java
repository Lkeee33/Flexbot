package com.scandit.datacapture.core.ui.gesture;

import com.scandit.datacapture.core.internal.module.ui.NativeZoomGesture;

/* JADX INFO: loaded from: classes19.dex */
public interface ZoomGesture {
    NativeZoomGesture _zoomGestureImpl();

    void addListener(ZoomGestureListener zoomGestureListener);

    void removeListener(ZoomGestureListener zoomGestureListener);

    void triggerZoomOut();
}
