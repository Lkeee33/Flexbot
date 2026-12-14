package io.fotoapparat.selector;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: JpegQualitySelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JpegQualitySelectorsKt {
    public static final Function1<IntRange, Integer> highestQuality() {
        return SelectorsKt.highest();
    }

    public static final Function1<IntRange, Integer> lowestQuality() {
        return SelectorsKt.lowest();
    }

    public static final Function1<IntRange, Integer> manualJpegQuality(int i2) {
        return SelectorsKt.single(Integer.valueOf(i2));
    }
}
