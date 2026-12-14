package org.maplibre.android.annotations;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class Icon {
    public Bitmap mBitmap;
    public final String mId;

    public Icon(String str, Bitmap bitmap) {
        this.mId = str;
        this.mBitmap = bitmap;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Icon.class == obj.getClass()) {
            Icon icon = (Icon) obj;
            if (this.mBitmap.equals(icon.mBitmap) && this.mId.equals(icon.mId)) {
                return true;
            }
        }
        return false;
    }

    public final Bitmap getBitmap() {
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                this.mBitmap = this.mBitmap.copy(config2, false);
            }
        }
        return this.mBitmap;
    }

    public final int hashCode() {
        Bitmap bitmap = this.mBitmap;
        int iHashCode = bitmap != null ? bitmap.hashCode() : 0;
        String str = this.mId;
        if (str != null) {
            return str.hashCode() + (iHashCode * 31);
        }
        return iHashCode;
    }
}
