package com.squareup.workflow1.ui;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TextControllerKt {
    public static final TextController TextController(String initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        return new TextControllerImpl(initialValue);
    }

    public static /* synthetic */ TextController TextController$default(String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return TextController(str);
    }
}
