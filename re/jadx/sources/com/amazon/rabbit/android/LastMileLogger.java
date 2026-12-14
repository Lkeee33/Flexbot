package com.amazon.rabbit.android;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: LastMileLogger.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/LastMileLogger;", "", "<init>", "()V", "initializeLogger", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LastMileLogger {
    public static final int $stable = 0;
    public static final LastMileLogger INSTANCE = new LastMileLogger();

    private LastMileLogger() {
    }

    @JvmStatic
    public static final void initializeLogger() {
        Logger.Companion.configure$default(Logger.INSTANCE, LogLevel.INFO, null, null, 6, null);
    }
}
