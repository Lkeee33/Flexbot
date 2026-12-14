package io.fotoapparat.hardware.display;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Display.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Display {
    public final android.view.Display display;

    public Display(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.display = DisplayKt.getDisplay(context);
    }
}
