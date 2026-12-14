package io.fotoapparat.view;

import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.ScaleType;

/* JADX INFO: compiled from: CameraRenderer.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface CameraRenderer {
    Preview.Texture getPreview();

    void setPreviewResolution(Resolution resolution);

    void setScaleType(ScaleType scaleType);
}
