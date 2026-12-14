package com.withpersona.sdk2.inquiry.steps.ui.view;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: AssociatedHideableView.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface AssociatedHideableView {
    static /* synthetic */ void applyHiddenState$default(AssociatedHideableView associatedHideableView, Map map, boolean z2, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyHiddenState");
        }
        if ((i2 & 4) != 0) {
            map2 = MapsKt__MapsKt.emptyMap();
        }
        associatedHideableView.applyHiddenState(map, map2, z2);
    }

    void applyHiddenState(Map map, Map map2, boolean z2);
}
