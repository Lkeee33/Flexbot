package androidx.media3.common.util;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class Size {
    private final int height;
    private final int width;
    public static final Size UNKNOWN = new Size(-1, -1);
    public static final Size ZERO = new Size(0, 0);
    private static final String FIELD_WIDTH = Util.intToStringMaxRadix(0);
    private static final String FIELD_HEIGHT = Util.intToStringMaxRadix(1);

    public Size(int i2, int i3) {
        Preconditions.checkArgument((i2 == -1 || i2 >= 0) && (i3 == -1 || i3 >= 0));
        this.width = i2;
        this.height = i3;
    }

    @UnstableApi
    public static Size fromBundle(Bundle bundle) {
        return new Size(bundle.getInt(FIELD_WIDTH, -1), bundle.getInt(FIELD_HEIGHT, -1));
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.width == size.width && this.height == size.height) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i2 = this.height;
        int i3 = this.width;
        return ((i3 >>> 16) | (i3 << 16)) ^ i2;
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_WIDTH, this.width);
        bundle.putInt(FIELD_HEIGHT, this.height);
        return bundle;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
