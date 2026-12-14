package io.fotoapparat.exception.camera;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraException.kt */
/* JADX INFO: loaded from: classes19.dex */
public class CameraException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraException(String message, RuntimeException runtimeException) {
        super(message, runtimeException);
        Intrinsics.checkParameterIsNotNull(message, "message");
    }
}
