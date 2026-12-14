package androidx.camera.extensions.internal.sessionprocessor;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageReaderOutputConfig implements Camera2OutputConfig {
    public static ImageReaderOutputConfig create(int i2, int i3, @Nullable String str, @NonNull List<Camera2OutputConfig> list, @NonNull Size size, int i4, int i5) {
        return new AutoValue_ImageReaderOutputConfig(i2, i3, str, list, size, i4, i5);
    }

    public static ImageReaderOutputConfig create(int i2, @NonNull Size size, int i3, int i4) {
        return new AutoValue_ImageReaderOutputConfig(i2, -1, null, Collections.EMPTY_LIST, size, i3, i4);
    }

    public abstract int getImageFormat();

    public abstract int getMaxImages();

    @NonNull
    public abstract Size getSize();
}
