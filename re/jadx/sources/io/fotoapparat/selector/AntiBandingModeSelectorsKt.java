package io.fotoapparat.selector;

import io.fotoapparat.parameter.AntiBandingMode;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AntiBandingModeSelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AntiBandingModeSelectorsKt {
    public static final Function1<Iterable<? extends AntiBandingMode>, AntiBandingMode> auto() {
        return SelectorsKt.single(AntiBandingMode.Auto.INSTANCE);
    }

    public static final Function1<Iterable<? extends AntiBandingMode>, AntiBandingMode> hz50() {
        return SelectorsKt.single(AntiBandingMode.HZ50.INSTANCE);
    }

    public static final Function1<Iterable<? extends AntiBandingMode>, AntiBandingMode> hz60() {
        return SelectorsKt.single(AntiBandingMode.HZ60.INSTANCE);
    }

    public static final Function1<Iterable<? extends AntiBandingMode>, AntiBandingMode> none() {
        return SelectorsKt.single(AntiBandingMode.None.INSTANCE);
    }
}
