package com.scandit.datacapture.core.ui.animation;

import android.view.View;

/* JADX INFO: loaded from: classes19.dex */
public final class i extends DynamicAnimation.ViewProperty {
    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final float getValue(View view) {
        return view.getScrollY();
    }

    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final void setValue(View view, float f2) {
        view.setScrollY((int) f2);
    }
}
