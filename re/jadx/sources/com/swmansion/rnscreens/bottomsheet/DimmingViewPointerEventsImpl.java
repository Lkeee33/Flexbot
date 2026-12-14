package com.swmansion.rnscreens.bottomsheet;

import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DimmingViewPointerEvents.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DimmingViewPointerEventsImpl implements ReactPointerEventsView {
    public final DimmingView dimmingView;

    public DimmingViewPointerEventsImpl(DimmingView dimmingView) {
        Intrinsics.checkNotNullParameter(dimmingView, "dimmingView");
        this.dimmingView = dimmingView;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public final PointerEvents getPointerEvents() {
        return this.dimmingView.getBlockGestures$react_native_screens_release() ? PointerEvents.AUTO : PointerEvents.NONE;
    }
}
