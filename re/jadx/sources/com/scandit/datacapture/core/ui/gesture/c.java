package com.scandit.datacapture.core.ui.gesture;

import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c implements FocusGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7533a;

    public c(TapToFocus owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f7533a = new WeakReference(owner);
    }

    @Override // com.scandit.datacapture.core.ui.gesture.FocusGestureListener
    public final void onFocusGesture(FocusGesture focusGesture, PointWithUnit point) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(focusGesture, "focusGesture");
        Intrinsics.checkNotNullParameter(point, "point");
        TapToFocus tapToFocus = (TapToFocus) this.f7533a.get();
        if (tapToFocus == null || (copyOnWriteArraySet = tapToFocus.f7525b) == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((FocusGestureListener) it.next()).onFocusGesture(focusGesture, point);
        }
    }
}
