package com.scandit.datacapture.core.ui.gesture;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements ZoomGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7532a;

    public b(SwipeToZoom owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f7532a = new WeakReference(owner);
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGestureListener
    public final void onZoomInGesture(ZoomGesture zoomGesture) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(zoomGesture, "zoomGesture");
        SwipeToZoom swipeToZoom = (SwipeToZoom) this.f7532a.get();
        if (swipeToZoom == null || (copyOnWriteArraySet = swipeToZoom.f7521b) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ZoomGestureListener) it.next()).onZoomInGesture(zoomGesture);
        }
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGestureListener
    public final void onZoomOutGesture(ZoomGesture zoomGesture) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(zoomGesture, "zoomGesture");
        SwipeToZoom swipeToZoom = (SwipeToZoom) this.f7532a.get();
        if (swipeToZoom == null || (copyOnWriteArraySet = swipeToZoom.f7521b) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ZoomGestureListener) it.next()).onZoomOutGesture(zoomGesture);
        }
    }
}
