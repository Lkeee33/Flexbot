package androidx.camera.extensions.internal.sessionprocessor;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class SurfaceOutputConfig implements Camera2OutputConfig {
    public static SurfaceOutputConfig create(int i2, int i3, @Nullable String str, @NonNull List<Camera2OutputConfig> list, @NonNull Surface surface) {
        return new AutoValue_SurfaceOutputConfig(i2, i3, str, list, surface);
    }

    public static SurfaceOutputConfig create(int i2, @NonNull Surface surface) {
        return create(i2, -1, null, Collections.EMPTY_LIST, surface);
    }

    @NonNull
    public abstract Surface getSurface();
}
