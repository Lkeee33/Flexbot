package com.withpersona.sdk2.inquiry.shared.systemUiController;

import android.content.Context;
import com.squareup.workflow1.ui.ViewEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemUiControllerUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SystemUiControllerUtilsKt {
    public static final SystemUiController getSystemUiController(ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(viewEnvironment, "<this>");
        Object obj = viewEnvironment.map.get(SystemUiControllerKey.INSTANCE);
        if (obj instanceof SystemUiController) {
            return (SystemUiController) obj;
        }
        return null;
    }

    public static /* synthetic */ void getSystemUiController$annotations(ViewEnvironment viewEnvironment) {
    }

    public static final void updateSystemUiColor(ViewEnvironment viewEnvironment, Context context, int i2) {
        Intrinsics.checkNotNullParameter(viewEnvironment, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = viewEnvironment.map.get(SystemUiControllerKey.INSTANCE);
        SystemUiController systemUiController = obj instanceof SystemUiController ? (SystemUiController) obj : null;
        if (systemUiController != null) {
            systemUiController.updateSystemUiColor(context, i2);
        }
    }
}
