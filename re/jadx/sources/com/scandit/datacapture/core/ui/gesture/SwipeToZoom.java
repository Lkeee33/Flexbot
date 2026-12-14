package com.scandit.datacapture.core.ui.gesture;

import com.scandit.datacapture.core.internal.module.ui.NativeSwipeToZoom;
import com.scandit.datacapture.core.internal.module.ui.NativeZoomGesture;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/scandit/datacapture/core/ui/gesture/SwipeToZoom;", "Lcom/scandit/datacapture/core/ui/gesture/ZoomGesture;", "", "<init>", "()V", "com/scandit/datacapture/core/ui/gesture/b", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class SwipeToZoom implements ZoomGesture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeToZoomProxyAdapter f7520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f7521b;

    public SwipeToZoom() {
        NativeSwipeToZoom impl = NativeSwipeToZoom.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        SwipeToZoomProxyAdapter swipeToZoomProxyAdapter = new SwipeToZoomProxyAdapter(impl);
        this.f7520a = swipeToZoomProxyAdapter;
        this.f7521b = new CopyOnWriteArraySet();
        swipeToZoomProxyAdapter.f7522a.addListener(new ZoomGestureListenerReversedAdapter(new b(this), this));
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGesture
    public final NativeZoomGesture _zoomGestureImpl() {
        return this.f7520a.f7523c;
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGesture
    public final void addListener(ZoomGestureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f7521b.add(listener);
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGesture
    public final void removeListener(ZoomGestureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f7521b.remove(listener);
    }

    @Override // com.scandit.datacapture.core.ui.gesture.ZoomGesture
    public final void triggerZoomOut() {
        this.f7520a.f7522a.triggerZoomOut();
    }
}
