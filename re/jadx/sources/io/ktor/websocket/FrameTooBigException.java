package io.ktor.websocket;

import io.ktor.util.internal.ExceptionUtilsJvmKt;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: compiled from: FrameTooBigException.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FrameTooBigException extends Exception implements CopyableThrowable<FrameTooBigException> {
    public final long frameSize;

    public FrameTooBigException(long j2) {
        this.frameSize = j2;
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    public final Throwable createCopy() {
        FrameTooBigException frameTooBigException = new FrameTooBigException(this.frameSize);
        ExceptionUtilsJvmKt.initCauseBridge(frameTooBigException, this);
        return frameTooBigException;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Frame is too big: " + this.frameSize;
    }
}
