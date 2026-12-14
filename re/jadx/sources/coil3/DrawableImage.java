package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import coil3.util.Utils_androidKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DrawableImage implements Image {
    public final Drawable drawable;
    public final boolean shareable;

    /* JADX INFO: compiled from: Image.android.kt */
    public interface SizeProvider {
        long getSize();
    }

    public DrawableImage(Drawable drawable, boolean z2) {
        this.drawable = drawable;
        this.shareable = z2;
    }

    @Override // coil3.Image
    public final void draw(Canvas canvas) {
        this.drawable.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawableImage)) {
            return false;
        }
        DrawableImage drawableImage = (DrawableImage) obj;
        return Intrinsics.areEqual(this.drawable, drawableImage.drawable) && this.shareable == drawableImage.shareable;
    }

    @Override // coil3.Image
    public final int getHeight() {
        return Utils_androidKt.getHeight(this.drawable);
    }

    @Override // coil3.Image
    public final boolean getShareable() {
        return this.shareable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // coil3.Image
    public final long getSize() {
        Drawable drawable = this.drawable;
        return RangesKt___RangesKt.coerceAtLeast(drawable instanceof SizeProvider ? ((SizeProvider) drawable).getSize() : ((long) Utils_androidKt.getWidth(drawable)) * 4 * ((long) Utils_androidKt.getHeight(drawable)), 0L);
    }

    @Override // coil3.Image
    public final int getWidth() {
        return Utils_androidKt.getWidth(this.drawable);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shareable) + (this.drawable.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawableImage(drawable=");
        sb.append(this.drawable);
        sb.append(", shareable=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.shareable);
    }
}
