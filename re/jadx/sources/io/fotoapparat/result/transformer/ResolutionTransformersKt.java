package io.fotoapparat.result.transformer;

import io.fotoapparat.parameter.Resolution;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolutionTransformers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ResolutionTransformersKt {
    public static final Function1<Resolution, Resolution> originalResolution() {
        return new Function1<Resolution, Resolution>() { // from class: io.fotoapparat.result.transformer.ResolutionTransformersKt.originalResolution.1
            @Override // kotlin.jvm.functions.Function1
            public final Resolution invoke(Resolution resolution) {
                Resolution it = resolution;
                Intrinsics.checkParameterIsNotNull(it, "it");
                return it;
            }
        };
    }

    public static final Function1<Resolution, Resolution> scaled(final float f2) {
        return new Function1<Resolution, Resolution>() { // from class: io.fotoapparat.result.transformer.ResolutionTransformersKt.scaled.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Resolution invoke(Resolution resolution) {
                Resolution input = resolution;
                Intrinsics.checkParameterIsNotNull(input, "input");
                float f3 = input.width;
                float f4 = f2;
                return new Resolution((int) (f3 * f4), (int) (input.height * f4));
            }
        };
    }
}
