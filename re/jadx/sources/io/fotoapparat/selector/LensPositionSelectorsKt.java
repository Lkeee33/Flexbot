package io.fotoapparat.selector;

import io.fotoapparat.characteristic.LensPosition;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LensPositionSelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LensPositionSelectorsKt {
    public static final Function1<Iterable<? extends LensPosition>, LensPosition> back() {
        return SelectorsKt.single(LensPosition.Back.INSTANCE);
    }

    public static final Function1<Iterable<? extends LensPosition>, LensPosition> external() {
        return SelectorsKt.single(LensPosition.External.INSTANCE);
    }

    public static final Function1<Iterable<? extends LensPosition>, LensPosition> front() {
        return SelectorsKt.single(LensPosition.Front.INSTANCE);
    }
}
