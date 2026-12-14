package io.fotoapparat.parameter.camera.convert;

import android.hardware.Camera;
import io.fotoapparat.parameter.Resolution;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolutionConverter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ResolutionConverterKt {
    public static final Resolution toResolution(Camera.Size receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return new Resolution(receiver$0.width, receiver$0.height);
    }
}
