package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.FpsRange;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FpsRangeConverter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FpsRangeConverterKt {
    public static final FpsRange toFpsRange(int[] receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return new FpsRange(receiver$0[0], receiver$0[1]);
    }
}
