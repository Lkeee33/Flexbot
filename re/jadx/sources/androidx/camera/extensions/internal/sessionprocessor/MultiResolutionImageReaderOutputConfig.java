package androidx.camera.extensions.internal.sessionprocessor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class MultiResolutionImageReaderOutputConfig implements Camera2OutputConfig {
    public static MultiResolutionImageReaderOutputConfig create(int i2, int i3, @Nullable String str, @NonNull List<Camera2OutputConfig> list, int i4, int i5) {
        return new AutoValue_MultiResolutionImageReaderOutputConfig(i2, i3, str, list, i4, i5);
    }

    public abstract int getImageFormat();

    public abstract int getMaxImages();
}
