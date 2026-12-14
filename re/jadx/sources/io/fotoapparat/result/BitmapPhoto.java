package io.fotoapparat.result;

import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapPhoto.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BitmapPhoto {
    public final Bitmap bitmap;
    public final int rotationDegrees;

    public BitmapPhoto(Bitmap bitmap, int i2) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.rotationDegrees = i2;
    }

    public static BitmapPhoto copy$default(BitmapPhoto bitmapPhoto, Bitmap bitmap, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bitmap = bitmapPhoto.bitmap;
        }
        if ((i3 & 2) != 0) {
            i2 = bitmapPhoto.rotationDegrees;
        }
        bitmapPhoto.getClass();
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        return new BitmapPhoto(bitmap, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPhoto)) {
            return false;
        }
        BitmapPhoto bitmapPhoto = (BitmapPhoto) obj;
        return Intrinsics.areEqual(this.bitmap, bitmapPhoto.bitmap) && this.rotationDegrees == bitmapPhoto.rotationDegrees;
    }

    public final int hashCode() {
        Bitmap bitmap = this.bitmap;
        return ((bitmap != null ? bitmap.hashCode() : 0) * 31) + this.rotationDegrees;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPhoto(bitmap=");
        sb.append(this.bitmap);
        sb.append(", rotationDegrees=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.rotationDegrees, sb);
    }
}
