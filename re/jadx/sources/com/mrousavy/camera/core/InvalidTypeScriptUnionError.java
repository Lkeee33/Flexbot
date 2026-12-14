package com.mrousavy.camera.core;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class InvalidTypeScriptUnionError extends CameraError {
    public InvalidTypeScriptUnionError(String unionName, String str) {
        Intrinsics.checkNotNullParameter(unionName, "unionName");
        StringBuilder sb = new StringBuilder("The given value for ");
        sb.append(unionName);
        sb.append(" could not be parsed! (Received: ");
        super("parameter", "invalid-parameter", G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS), null);
    }
}
