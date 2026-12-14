package io.fotoapparat.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogcatLogger.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/fotoapparat/log/LogcatLogger;", "Lio/fotoapparat/log/Logger;", "<init>", "()V", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class LogcatLogger implements Logger {
    @Override // io.fotoapparat.log.Logger
    public final void log(String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
    }

    @Override // io.fotoapparat.log.Logger
    public final void recordMethod() {
        Logger.DefaultImpls.recordMethod(this);
    }
}
