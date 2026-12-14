package coil3.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageViewTarget.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImageViewTarget extends GenericViewTarget<ImageView> {
    public final ImageView view;

    public ImageViewTarget(ImageView imageView) {
        this.view = imageView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageViewTarget) && Intrinsics.areEqual(this.view, ((ImageViewTarget) obj).view);
    }

    @Override // coil3.target.GenericViewTarget
    public final Drawable getDrawable() {
        return this.view.getDrawable();
    }

    @Override // coil3.target.GenericViewTarget
    public final View getView() {
        return this.view;
    }

    public final int hashCode() {
        return this.view.hashCode();
    }

    @Override // coil3.target.GenericViewTarget
    public final void setDrawable(Drawable drawable) {
        this.view.setImageDrawable(drawable);
    }

    public final String toString() {
        return "ImageViewTarget(view=" + this.view + ')';
    }
}
