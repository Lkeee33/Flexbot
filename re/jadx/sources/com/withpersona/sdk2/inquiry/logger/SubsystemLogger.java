package com.withpersona.sdk2.inquiry.logger;

import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SubsystemLogger {
    public final Logger logger;
    public final String subsystem;

    /* JADX INFO: compiled from: Logger.kt */
    @AssistedFactory
    public interface Factory {
        SubsystemLogger create(String str);
    }

    @AssistedInject
    public SubsystemLogger(Logger logger, @Assisted String subsystem) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(subsystem, "subsystem");
        this.logger = logger;
        this.subsystem = subsystem;
    }

    public static /* synthetic */ void error$default(SubsystemLogger subsystemLogger, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        subsystemLogger.error(str, str2);
    }

    public final void error(String message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel level = LogLevel.Error;
        Logger logger = this.logger;
        logger.getClass();
        String subsystem = this.subsystem;
        Intrinsics.checkNotNullParameter(subsystem, "subsystem");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt__Builders_commonKt.launch$default(logger.coroutineScope, null, null, new Logger$log$1(logger, message, level, subsystem, str, null), 3, null);
    }
}
