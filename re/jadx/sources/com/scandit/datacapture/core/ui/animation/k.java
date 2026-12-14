package com.scandit.datacapture.core.ui.animation;

import android.view.View;

/* JADX INFO: loaded from: classes19.dex */
public final class k extends DynamicAnimation.ViewProperty {
    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final float getValue(View view) {
        return view.getTranslationX();
    }

    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final void setValue(View view, float f2) {
        view.setTranslationX(f2);
    }
}
