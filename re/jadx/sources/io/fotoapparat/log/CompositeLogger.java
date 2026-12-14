package io.fotoapparat.log;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeLogger.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CompositeLogger implements Logger {
    public final List<Logger> loggers;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeLogger(List<? extends Logger> loggers) {
        Intrinsics.checkParameterIsNotNull(loggers, "loggers");
        this.loggers = loggers;
    }

    @Override // io.fotoapparat.log.Logger
    public final void log(String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Iterator<T> it = this.loggers.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).log(message);
        }
    }

    @Override // io.fotoapparat.log.Logger
    public final void recordMethod() {
        Logger.DefaultImpls.recordMethod(this);
    }
}
