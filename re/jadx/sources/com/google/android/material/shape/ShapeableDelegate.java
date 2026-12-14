package com.google.android.material.shape;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ShapeableDelegate {

    @Nullable
    public ShapeAppearanceModel shapeAppearanceModel;
    public boolean forceCompatClippingEnabled = false;
    public RectF maskBounds = new RectF();
    public final Path shapePath = new Path();

    @NonNull
    public static ShapeableDelegate create(@NonNull View view) {
        final ShapeableDelegateV33 shapeableDelegateV33 = new ShapeableDelegateV33();
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.shape.ShapeableDelegateV33.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                ShapeableDelegateV33 shapeableDelegateV34 = ShapeableDelegateV33.this;
                if (shapeableDelegateV34.shapePath.isEmpty()) {
                    return;
                }
                outline.setPath(shapeableDelegateV34.shapePath);
            }
        });
        return shapeableDelegateV33;
    }

    public abstract void invalidateClippingMethod(@NonNull FrameLayout frameLayout);

    public abstract boolean shouldUseCompatClipping();

    public final void updateShapePath() {
        RectF rectF = this.maskBounds;
        if (rectF.left > rectF.right || rectF.top > rectF.bottom || this.shapeAppearanceModel == null) {
            return;
        }
        ShapeAppearancePathProvider.getInstance().calculatePath(this.shapeAppearanceModel, null, 1.0f, this.maskBounds, null, this.shapePath);
    }
}
