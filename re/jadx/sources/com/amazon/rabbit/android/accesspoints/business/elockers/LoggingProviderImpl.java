package com.amazon.rabbit.android.accesspoints.business.elockers;

import com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingProviderImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/LoggingProviderImpl;", "Lcom/amazon/accesspointdxcore/interfaces/providers/LoggingProvider;", "<init>", "()V", "log", "", "logLevel", "Lcom/amazon/accesspointdxcore/interfaces/providers/LoggingProvider$LogLevel;", "message", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoggingProviderImpl implements LoggingProvider {

    /* JADX INFO: compiled from: LoggingProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoggingProvider.LogLevel.values().length];
            try {
                iArr[LoggingProvider.LogLevel.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoggingProvider.LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoggingProvider.LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoggingProvider.LogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoggingProvider.LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LoggingProviderImpl() {
    }

    @Override // com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider
    public void log(LoggingProvider.LogLevel logLevel, String message) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(message, "message");
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return;
        }
        if (i2 == 3) {
            RLog.i("LoggingProviderImpl", message, (Throwable) null);
        } else if (i2 == 4) {
            RLog.w("LoggingProviderImpl", message, (Throwable) null);
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            RLog.e("LoggingProviderImpl", message, (Throwable) null);
        }
    }
}
