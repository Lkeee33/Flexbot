package io.fotoapparat.selector;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ExposureCompensationSelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExposureCompensationSelectorsKt {
    public static final Function1<IntRange, Integer> defaultExposure() {
        return SelectorsKt.single(0);
    }

    public static final Function1<IntRange, Integer> highestExposure() {
        return SelectorsKt.highest();
    }

    public static final Function1<IntRange, Integer> lowestExposure() {
        return SelectorsKt.lowest();
    }

    public static final Function1<IntRange, Integer> manualExposure(int i2) {
        return SelectorsKt.single(Integer.valueOf(i2));
    }
}
