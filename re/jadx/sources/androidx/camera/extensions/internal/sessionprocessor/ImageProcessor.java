package androidx.camera.extensions.internal.sessionprocessor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface ImageProcessor {
    void onNextImageAvailable(int i2, long j2, @NonNull ImageReference imageReference, @Nullable String str);
}
