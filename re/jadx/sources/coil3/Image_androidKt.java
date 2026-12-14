package coil3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Image_androidKt {
    public static /* synthetic */ void Bitmap$annotations() {
    }

    public static final Drawable asDrawable(Image image, Resources resources) {
        if (image instanceof DrawableImage) {
            return ((DrawableImage) image).drawable;
        }
        return image instanceof BitmapImage ? new BitmapDrawable(resources, ((BitmapImage) image).bitmap) : new ImageDrawable(image);
    }

    public static final BitmapImage asImage(Bitmap bitmap) {
        return asImage$default(bitmap, false, 1, null);
    }

    public static final BitmapImage asImage(Bitmap bitmap, boolean z2) {
        return new BitmapImage(bitmap, z2);
    }

    public static final Image asImage(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? asImage$default(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new DrawableImage(drawable, false);
    }

    public static final Image asImage(Drawable drawable, boolean z2) {
        return drawable instanceof BitmapDrawable ? asImage(((BitmapDrawable) drawable).getBitmap(), z2) : new DrawableImage(drawable, z2);
    }

    public static /* synthetic */ BitmapImage asImage$default(Bitmap bitmap, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        return asImage(bitmap, z2);
    }

    public static final Bitmap toBitmap(Image image) {
        return toBitmap$default(image, 0, 0, 3, null);
    }

    public static final Bitmap toBitmap(Image image, int i2) {
        return toBitmap$default(image, i2, 0, 2, null);
    }

    public static final Bitmap toBitmap(Image image, int i2, int i3) {
        Bitmap.Config config = image instanceof BitmapImage ? ((BitmapImage) image).bitmap.getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return toBitmap(image, i2, i3, config);
    }

    public static final Bitmap toBitmap(Image image, int i2, int i3, Bitmap.Config config) {
        if (image instanceof BitmapImage) {
            Bitmap bitmap = ((BitmapImage) image).bitmap;
            if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3 && bitmap.getConfig() == config) {
                return bitmap;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, config);
        image.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap toBitmap$default(Image image, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = image.getWidth();
        }
        if ((i4 & 2) != 0) {
            i3 = image.getHeight();
        }
        return toBitmap(image, i2, i3);
    }
}
