package com.amazon.rabbit.androidPokedexLibrary.extensions;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageViewExt.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setClipToCurvedTopCornersOutline", "", "Landroid/widget/ImageView;", "curveRadius", "", "AndroidPokedexLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageViewExtKt {
    public static final void setClipToCurvedTopCornersOutline(ImageView imageView, final float f2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.amazon.rabbit.androidPokedexLibrary.extensions.ImageViewExtKt.setClipToCurvedTopCornersOutline.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int width = view.getWidth();
                float height = view.getHeight();
                float f3 = f2;
                outline.setRoundRect(0, 0, width, (int) (height + f3), f3);
            }
        });
        imageView.setClipToOutline(true);
    }
}
