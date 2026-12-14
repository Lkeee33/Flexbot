package com.google.android.material.shape;

import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi(33)
public final class ShapeableDelegateV33 extends ShapeableDelegate {
    @Override // com.google.android.material.shape.ShapeableDelegate
    public final void invalidateClippingMethod(@NonNull FrameLayout frameLayout) {
        frameLayout.setClipToOutline(!this.forceCompatClippingEnabled);
        if (this.forceCompatClippingEnabled) {
            frameLayout.invalidate();
        } else {
            frameLayout.invalidateOutline();
        }
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    public final boolean shouldUseCompatClipping() {
        return this.forceCompatClippingEnabled;
    }
}
