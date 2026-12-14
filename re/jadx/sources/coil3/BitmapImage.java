package coil3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import coil3.util.BitmapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BitmapImage implements Image {
    public final Bitmap bitmap;
    public final boolean shareable;

    public BitmapImage(Bitmap bitmap, boolean z2) {
        this.bitmap = bitmap;
        this.shareable = z2;
    }

    @Override // coil3.Image
    public final void draw(Canvas canvas) {
        canvas.drawBitmap(this.bitmap, 0.0f, 0.0f, (Paint) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapImage)) {
            return false;
        }
        BitmapImage bitmapImage = (BitmapImage) obj;
        return Intrinsics.areEqual(this.bitmap, bitmapImage.bitmap) && this.shareable == bitmapImage.shareable;
    }

    @Override // coil3.Image
    public final int getHeight() {
        return this.bitmap.getHeight();
    }

    @Override // coil3.Image
    public final boolean getShareable() {
        return this.shareable;
    }

    @Override // coil3.Image
    public final long getSize() {
        return BitmapsKt.getAllocationByteCountCompat(this.bitmap);
    }

    @Override // coil3.Image
    public final int getWidth() {
        return this.bitmap.getWidth();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shareable) + (this.bitmap.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapImage(bitmap=");
        sb.append(this.bitmap);
        sb.append(", shareable=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.shareable);
    }
}
