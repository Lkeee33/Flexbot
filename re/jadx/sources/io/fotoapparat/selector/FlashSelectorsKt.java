package io.fotoapparat.selector;

import io.fotoapparat.parameter.Flash;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FlashSelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FlashSelectorsKt {
    public static final Function1<Iterable<? extends Flash>, Flash> autoFlash() {
        return SelectorsKt.single(Flash.Auto.INSTANCE);
    }

    public static final Function1<Iterable<? extends Flash>, Flash> autoRedEye() {
        return SelectorsKt.single(Flash.AutoRedEye.INSTANCE);
    }

    public static final Function1<Iterable<? extends Flash>, Flash> off() {
        return SelectorsKt.single(Flash.Off.INSTANCE);
    }

    public static final Function1<Iterable<? extends Flash>, Flash> on() {
        return SelectorsKt.single(Flash.On.INSTANCE);
    }

    public static final Function1<Iterable<? extends Flash>, Flash> torch() {
        return SelectorsKt.single(Flash.Torch.INSTANCE);
    }
}
