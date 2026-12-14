package io.fotoapparat.hardware.display;

import android.content.Context;
import android.view.WindowManager;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: Display.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DisplayKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final android.view.Display getDisplay(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            return ((WindowManager) systemService).getDefaultDisplay();
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
